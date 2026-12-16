package java.util.concurrent.locks;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import jdk.internal.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class StampedLock implements Serializable {
    private static final long ABITS = 255;
    static final int CANCELLED = Integer.MIN_VALUE;
    private static final long INTERRUPTED = 1;
    private static final int LG_READERS = 7;
    private static final long ORIGIN = 256;
    private static final long RBITS = 127;
    private static final long RFULL = 126;
    private static final long RSAFE = -193;
    private static final long RUNIT = 1;
    private static final long SBITS = -128;
    static final int WAITING = 1;
    private static final long WBIT = 128;
    private static final long serialVersionUID = -6001602636862214147L;
    private volatile transient Node head;
    transient ReadLockView readLockView;
    transient ReadWriteLockView readWriteLockView;
    private transient int readerOverflow;
    private volatile transient long state = ORIGIN;
    private volatile transient Node tail;
    transient WriteLockView writeLockView;
    private static final Unsafe U = Unsafe.getUnsafe();
    private static final long STATE = U.objectFieldOffset(StampedLock.class, "state");
    private static final long HEAD = U.objectFieldOffset(StampedLock.class, "head");
    private static final long TAIL = U.objectFieldOffset(StampedLock.class, "tail");

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class Node {
        volatile Node next;
        volatile Node prev;
        volatile int status;
        Thread waiter;
        private static final long STATUS = StampedLock.U.objectFieldOffset(Node.class, "status");
        private static final long NEXT = StampedLock.U.objectFieldOffset(Node.class, "next");
        private static final long PREV = StampedLock.U.objectFieldOffset(Node.class, "prev");

        Node() {
        }

        final boolean casPrev(Node c, Node v) {
            return StampedLock.U.weakCompareAndSetReference(this, PREV, c, v);
        }

        final boolean casNext(Node c, Node v) {
            return StampedLock.U.weakCompareAndSetReference(this, NEXT, c, v);
        }

        final int getAndUnsetStatus(int v) {
            return StampedLock.U.getAndBitwiseAndInt(this, STATUS, ~v);
        }

        final void setPrevRelaxed(Node p) {
            StampedLock.U.putReference(this, PREV, p);
        }

        final void setStatusRelaxed(int s) {
            StampedLock.U.putInt(this, STATUS, s);
        }

        final void clearStatus() {
            StampedLock.U.putIntOpaque(this, STATUS, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class WriterNode extends Node {
        WriterNode() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class ReaderNode extends Node {
        private static final long COWAITERS = StampedLock.U.objectFieldOffset(ReaderNode.class, "cowaiters");
        volatile ReaderNode cowaiters;

        ReaderNode() {
        }

        final boolean casCowaiters(ReaderNode c, ReaderNode v) {
            return StampedLock.U.weakCompareAndSetReference(this, COWAITERS, c, v);
        }

        final void setCowaitersRelaxed(ReaderNode p) {
            StampedLock.U.putReference(this, COWAITERS, p);
        }
    }

    private boolean casState(long expect, long update) {
        return U.compareAndSetLong(this, STATE, expect, update);
    }

    private long tryAcquireWrite() {
        long s = this.state;
        if ((s & ABITS) == 0) {
            long nextState = WBIT | s;
            if (casState(s, nextState)) {
                U.storeStoreFence();
                return nextState;
            }
        }
        return 0L;
    }

    private long tryAcquireRead() {
        while (true) {
            long s = this.state;
            long m = s & ABITS;
            if (m < RFULL) {
                long nextState = 1 + s;
                if (casState(s, nextState)) {
                    return nextState;
                }
            } else {
                if (m == WBIT) {
                    return 0L;
                }
                long nextState2 = tryIncReaderOverflow(s);
                if (nextState2 != 0) {
                    return nextState2;
                }
            }
        }
    }

    private static long unlockWriteState(long s) {
        long s2 = WBIT + s;
        return s2 == 0 ? ORIGIN : s2;
    }

    private long releaseWrite(long s) {
        long nextState = unlockWriteState(s);
        this.state = nextState;
        signalNext(this.head);
        return nextState;
    }

    public long writeLock() {
        long s = U.getLongOpaque(this, STATE) & (-256);
        long nextState = WBIT | s;
        if (casState(s, nextState)) {
            U.storeStoreFence();
            return nextState;
        }
        return acquireWrite(false, false, 0L);
    }

    public long tryWriteLock() {
        return tryAcquireWrite();
    }

    public long tryWriteLock(long time, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(time);
        if (!Thread.interrupted()) {
            long nextState = tryAcquireWrite();
            if (nextState != 0) {
                return nextState;
            }
            if (nanos <= 0) {
                return 0L;
            }
            long nextState2 = acquireWrite(true, true, System.nanoTime() + nanos);
            if (nextState2 != 1) {
                return nextState2;
            }
        }
        throw new InterruptedException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (r0 != 1) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long writeLockInterruptibly() throws java.lang.InterruptedException {
        /*
            r6 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L1f
            long r0 = r6.tryAcquireWrite()
            r2 = r0
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L1e
            r0 = 1
            r1 = 0
            long r0 = r6.acquireWrite(r0, r1, r4)
            r2 = r0
            r4 = 1
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L1f
        L1e:
            return r2
        L1f:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.locks.StampedLock.writeLockInterruptibly():long");
    }

    public long readLock() {
        long s = U.getLongOpaque(this, STATE) & RSAFE;
        long nextState = 1 + s;
        return casState(s, nextState) ? nextState : acquireRead(false, false, 0L);
    }

    public long tryReadLock() {
        return tryAcquireRead();
    }

    public long tryReadLock(long time, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(time);
        if (!Thread.interrupted()) {
            if (this.tail == this.head) {
                long nextState = tryAcquireRead();
                if (nextState != 0) {
                    return nextState;
                }
            }
            if (nanos <= 0) {
                return 0L;
            }
            long nextState2 = acquireRead(true, true, System.nanoTime() + nanos);
            if (nextState2 != 1) {
                return nextState2;
            }
        }
        throw new InterruptedException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x001c, code lost:
    
        if (r0 != 1) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long readLockInterruptibly() throws java.lang.InterruptedException {
        /*
            r6 = this;
            boolean r0 = java.lang.Thread.interrupted()
            if (r0 != 0) goto L1f
            long r0 = r6.tryAcquireRead()
            r2 = r0
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L1e
            r0 = 1
            r1 = 0
            long r0 = r6.acquireRead(r0, r1, r4)
            r2 = r0
            r4 = 1
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L1f
        L1e:
            return r2
        L1f:
            java.lang.InterruptedException r0 = new java.lang.InterruptedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.locks.StampedLock.readLockInterruptibly():long");
    }

    public long tryOptimisticRead() {
        long s = this.state;
        if ((s & WBIT) == 0) {
            return s & SBITS;
        }
        return 0L;
    }

    public boolean validate(long stamp) {
        U.loadFence();
        return (stamp & SBITS) == (SBITS & this.state);
    }

    public void unlockWrite(long stamp) {
        if (this.state != stamp || (WBIT & stamp) == 0) {
            throw new IllegalMonitorStateException();
        }
        releaseWrite(stamp);
    }

    public void unlockRead(long stamp) {
        if ((stamp & RBITS) != 0) {
            while (true) {
                long s = this.state;
                if ((s & SBITS) != (SBITS & stamp)) {
                    break;
                }
                long m = s & RBITS;
                if (m == 0) {
                    break;
                }
                if (m < RFULL) {
                    if (casState(s, s - 1)) {
                        if (m == 1) {
                            signalNext(this.head);
                            return;
                        }
                        return;
                    }
                } else if (tryDecReaderOverflow(s) != 0) {
                    return;
                }
            }
        }
        throw new IllegalMonitorStateException();
    }

    public void unlock(long stamp) {
        if ((WBIT & stamp) != 0) {
            unlockWrite(stamp);
        } else {
            unlockRead(stamp);
        }
    }

    public long tryConvertToWriteLock(long stamp) {
        long a = stamp & ABITS;
        while (true) {
            long s = this.state;
            if ((s & SBITS) != (stamp & SBITS)) {
                break;
            }
            long m = s & ABITS;
            if (m != 0) {
                if (m != WBIT) {
                    if (m != 1 || a == 0) {
                        break;
                    }
                    long nextState = (s - 1) + WBIT;
                    if (casState(s, nextState)) {
                        return nextState;
                    }
                } else {
                    if (a != m) {
                        break;
                    }
                    return stamp;
                }
            } else {
                if (a != 0) {
                    break;
                }
                long nextState2 = s | WBIT;
                if (casState(s, nextState2)) {
                    U.storeStoreFence();
                    return nextState2;
                }
            }
        }
        return 0L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
    
        return 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long tryConvertToReadLock(long r13) {
        /*
            r12 = this;
        L1:
            long r0 = r12.state
            r2 = r0
            r4 = -128(0xffffffffffffff80, double:NaN)
            long r0 = r0 & r4
            long r4 = r4 & r13
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            r4 = 0
            if (r0 != 0) goto L52
            r0 = 255(0xff, double:1.26E-321)
            long r6 = r13 & r0
            r8 = r6
            r10 = 128(0x80, double:6.32E-322)
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            r10 = 1
            if (r6 < 0) goto L2d
            int r0 = (r2 > r13 ? 1 : (r2 == r13 ? 0 : -1))
            if (r0 == 0) goto L20
            goto L52
        L20:
            long r0 = unlockWriteState(r2)
            long r0 = r0 + r10
            r12.state = r0
            java.util.concurrent.locks.StampedLock$Node r4 = r12.head
            signalNext(r4)
            return r0
        L2d:
            int r6 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r6 != 0) goto L4b
            long r0 = r0 & r2
            r6 = 126(0x7e, double:6.23E-322)
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 >= 0) goto L41
            long r10 = r10 + r2
            r0 = r10
            boolean r4 = r12.casState(r2, r10)
            if (r4 == 0) goto L1
            return r0
        L41:
            long r0 = r12.tryIncReaderOverflow(r2)
            r6 = r0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 == 0) goto L1
            return r6
        L4b:
            long r0 = r0 & r2
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L51
            goto L52
        L51:
            return r13
        L52:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.locks.StampedLock.tryConvertToReadLock(long):long");
    }

    public long tryConvertToOptimisticRead(long stamp) {
        U.loadFence();
        while (true) {
            long s = this.state;
            if ((s & SBITS) != (stamp & SBITS)) {
                break;
            }
            long a = stamp & ABITS;
            if (a >= WBIT) {
                if (s == stamp) {
                    return releaseWrite(s);
                }
            } else {
                if (a == 0) {
                    return stamp;
                }
                long m = ABITS & s;
                if (m == 0) {
                    break;
                }
                if (m < RFULL) {
                    long nextState = s - 1;
                    if (casState(s, nextState)) {
                        if (m == 1) {
                            signalNext(this.head);
                        }
                        return nextState & SBITS;
                    }
                } else {
                    long nextState2 = tryDecReaderOverflow(s);
                    if (nextState2 != 0) {
                        return nextState2 & SBITS;
                    }
                }
            }
        }
        return 0L;
    }

    public boolean tryUnlockWrite() {
        long s = this.state;
        if ((s & WBIT) != 0) {
            releaseWrite(s);
            return true;
        }
        return false;
    }

    public boolean tryUnlockRead() {
        while (true) {
            long s = this.state;
            long m = s & ABITS;
            if (m == 0 || m >= WBIT) {
                return false;
            }
            if (m < RFULL) {
                if (casState(s, s - 1)) {
                    if (m == 1) {
                        signalNext(this.head);
                    }
                    return true;
                }
            } else if (tryDecReaderOverflow(s) != 0) {
                return true;
            }
        }
    }

    private int getReadLockCount(long s) {
        long j = RBITS & s;
        long readers = j;
        if (j >= RFULL) {
            readers = this.readerOverflow + RFULL;
        }
        return (int) readers;
    }

    public boolean isWriteLocked() {
        return (this.state & WBIT) != 0;
    }

    public boolean isReadLocked() {
        return (this.state & RBITS) != 0;
    }

    public static boolean isWriteLockStamp(long stamp) {
        return (ABITS & stamp) == WBIT;
    }

    public static boolean isReadLockStamp(long stamp) {
        return (RBITS & stamp) != 0;
    }

    public static boolean isLockStamp(long stamp) {
        return (ABITS & stamp) != 0;
    }

    public static boolean isOptimisticReadStamp(long stamp) {
        return (ABITS & stamp) == 0 && stamp != 0;
    }

    public int getReadLockCount() {
        return getReadLockCount(this.state);
    }

    public String toString() {
        String str;
        long s = this.state;
        StringBuilder append = new StringBuilder().append(super.toString());
        if ((ABITS & s) == 0) {
            str = "[Unlocked]";
        } else {
            str = (WBIT & s) != 0 ? "[Write-locked]" : "[Read-locks:" + getReadLockCount(s) + "]";
        }
        return append.append(str).toString();
    }

    public Lock asReadLock() {
        ReadLockView v = this.readLockView;
        if (v != null) {
            return v;
        }
        ReadLockView readLockView = new ReadLockView();
        this.readLockView = readLockView;
        return readLockView;
    }

    public Lock asWriteLock() {
        WriteLockView v = this.writeLockView;
        if (v != null) {
            return v;
        }
        WriteLockView writeLockView = new WriteLockView();
        this.writeLockView = writeLockView;
        return writeLockView;
    }

    public ReadWriteLock asReadWriteLock() {
        ReadWriteLockView v = this.readWriteLockView;
        if (v != null) {
            return v;
        }
        ReadWriteLockView readWriteLockView = new ReadWriteLockView();
        this.readWriteLockView = readWriteLockView;
        return readWriteLockView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class ReadLockView implements Lock {
        ReadLockView() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
            StampedLock.this.readLock();
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            StampedLock.this.readLockInterruptibly();
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return StampedLock.this.tryReadLock() != 0;
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long time, TimeUnit unit) throws InterruptedException {
            return StampedLock.this.tryReadLock(time, unit) != 0;
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
            StampedLock.this.unstampedUnlockRead();
        }

        @Override // java.util.concurrent.locks.Lock
        public Condition newCondition() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class WriteLockView implements Lock {
        WriteLockView() {
        }

        @Override // java.util.concurrent.locks.Lock
        public void lock() {
            StampedLock.this.writeLock();
        }

        @Override // java.util.concurrent.locks.Lock
        public void lockInterruptibly() throws InterruptedException {
            StampedLock.this.writeLockInterruptibly();
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock() {
            return StampedLock.this.tryWriteLock() != 0;
        }

        @Override // java.util.concurrent.locks.Lock
        public boolean tryLock(long time, TimeUnit unit) throws InterruptedException {
            return StampedLock.this.tryWriteLock(time, unit) != 0;
        }

        @Override // java.util.concurrent.locks.Lock
        public void unlock() {
            StampedLock.this.unstampedUnlockWrite();
        }

        @Override // java.util.concurrent.locks.Lock
        public Condition newCondition() {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class ReadWriteLockView implements ReadWriteLock {
        ReadWriteLockView() {
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock readLock() {
            return StampedLock.this.asReadLock();
        }

        @Override // java.util.concurrent.locks.ReadWriteLock
        public Lock writeLock() {
            return StampedLock.this.asWriteLock();
        }
    }

    final void unstampedUnlockWrite() {
        long s = this.state;
        if ((s & WBIT) == 0) {
            throw new IllegalMonitorStateException();
        }
        releaseWrite(s);
    }

    final void unstampedUnlockRead() {
        while (true) {
            long s = this.state;
            long m = s & RBITS;
            if (m <= 0) {
                throw new IllegalMonitorStateException();
            }
            if (m < RFULL) {
                if (casState(s, s - 1)) {
                    if (m == 1) {
                        signalNext(this.head);
                        return;
                    }
                    return;
                }
            } else if (tryDecReaderOverflow(s) != 0) {
                return;
            }
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.state = ORIGIN;
    }

    private long tryIncReaderOverflow(long s) {
        if ((ABITS & s) != RFULL) {
            Thread.onSpinWait();
            return 0L;
        }
        if (casState(s, RBITS | s)) {
            this.readerOverflow++;
            this.state = s;
            return s;
        }
        return 0L;
    }

    private long tryDecReaderOverflow(long s) {
        long nextState;
        if ((ABITS & s) != RFULL) {
            Thread.onSpinWait();
            return 0L;
        }
        if (casState(s, RBITS | s)) {
            int r = this.readerOverflow;
            if (r > 0) {
                this.readerOverflow = r - 1;
                nextState = s;
            } else {
                nextState = s - 1;
            }
            this.state = nextState;
            return nextState;
        }
        return 0L;
    }

    static final void signalNext(Node h) {
        Node s;
        if (h != null && (s = h.next) != null && s.status > 0) {
            s.getAndUnsetStatus(1);
            LockSupport.unpark(s.waiter);
        }
    }

    private static void signalCowaiters(ReaderNode node) {
        if (node == null) {
            return;
        }
        while (true) {
            ReaderNode c = node.cowaiters;
            if (c != null) {
                if (node.casCowaiters(c, c.cowaiters)) {
                    LockSupport.unpark(c.waiter);
                }
            } else {
                return;
            }
        }
    }

    private boolean casTail(Node c, Node v) {
        return U.compareAndSetReference(this, TAIL, c, v);
    }

    private void tryInitializeHead() {
        Node h = new WriterNode();
        if (U.compareAndSetReference(this, HEAD, null, h)) {
            this.tail = h;
        }
    }

    private long acquireWrite(boolean interruptible, boolean timed, long time) {
        byte spins = 0;
        byte postSpins = 0;
        boolean interrupted = false;
        boolean first = false;
        WriterNode node = null;
        Node pred = null;
        while (true) {
            if (!first) {
                Node node2 = node == null ? null : node.prev;
                pred = node2;
                if (node2 != null) {
                    boolean z = this.head == pred;
                    first = z;
                    if (!z) {
                        if (pred.status < 0) {
                            cleanQueue();
                        } else if (pred.prev == null) {
                            Thread.onSpinWait();
                        }
                    }
                }
            }
            if (first || pred == null) {
                long s = this.state;
                if ((s & ABITS) == 0) {
                    long nextState = WBIT | s;
                    if (casState(s, nextState)) {
                        U.storeStoreFence();
                        if (first) {
                            node.prev = null;
                            this.head = node;
                            pred.next = null;
                            node.waiter = null;
                            if (interrupted) {
                                Thread.currentThread().interrupt();
                            }
                        }
                        return nextState;
                    }
                }
            }
            if (node == null) {
                node = new WriterNode();
            } else if (pred == null) {
                Node t = this.tail;
                node.setPrevRelaxed(t);
                if (t == null) {
                    tryInitializeHead();
                } else if (!casTail(t, node)) {
                    node.setPrevRelaxed(null);
                } else {
                    t.next = node;
                }
            } else if (first && spins != 0) {
                spins = (byte) (spins - 1);
                Thread.onSpinWait();
            } else if (node.status != 0) {
                byte b = (byte) (1 | (postSpins << 1));
                postSpins = b;
                spins = b;
                if (!timed) {
                    LockSupport.park(this);
                } else {
                    long nanos = time - System.nanoTime();
                    if (nanos <= 0) {
                        break;
                    }
                    LockSupport.parkNanos(this, nanos);
                }
                node.clearStatus();
                boolean interrupted2 = Thread.interrupted() | interrupted;
                interrupted = interrupted2;
                if (interrupted2 && interruptible) {
                    break;
                }
            } else {
                if (node.waiter == null) {
                    node.waiter = Thread.currentThread();
                }
                node.status = 1;
            }
        }
        return cancelAcquire(node, interrupted);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0151, code lost:
    
        return cancelAcquire(r2, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
    
        if (r7 == null) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private long acquireRead(boolean r16, boolean r17, long r18) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.locks.StampedLock.acquireRead(boolean, boolean, long):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0001 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void cleanQueue() {
        /*
            r5 = this;
        L1:
            java.util.concurrent.locks.StampedLock$Node r0 = r5.tail
            r1 = 0
        L4:
            if (r0 == 0) goto L5d
            java.util.concurrent.locks.StampedLock$Node r2 = r0.prev
            r3 = r2
            if (r2 != 0) goto Lc
            goto L5d
        Lc:
            if (r1 != 0) goto L13
            java.util.concurrent.locks.StampedLock$Node r2 = r5.tail
            if (r2 == r0) goto L1c
            goto L5c
        L13:
            java.util.concurrent.locks.StampedLock$Node r2 = r1.prev
            if (r2 != r0) goto L5c
            int r2 = r1.status
            if (r2 >= 0) goto L1c
            goto L5c
        L1c:
            int r2 = r0.status
            if (r2 >= 0) goto L3e
            if (r1 != 0) goto L29
            boolean r2 = r5.casTail(r0, r3)
            if (r2 == 0) goto L5c
            goto L2f
        L29:
            boolean r2 = r1.casPrev(r0, r3)
            if (r2 == 0) goto L5c
        L2f:
            java.util.concurrent.locks.StampedLock$Node r2 = r0.prev
            if (r2 != r3) goto L5c
            r3.casNext(r0, r1)
            java.util.concurrent.locks.StampedLock$Node r2 = r3.prev
            if (r2 != 0) goto L5c
            signalNext(r3)
            goto L5c
        L3e:
            java.util.concurrent.locks.StampedLock$Node r2 = r3.next
            r4 = r2
            if (r2 == r0) goto L58
            if (r4 == 0) goto L5c
            java.util.concurrent.locks.StampedLock$Node r2 = r0.prev
            if (r2 != r3) goto L5c
            int r2 = r0.status
            if (r2 < 0) goto L5c
            r3.casNext(r4, r0)
            java.util.concurrent.locks.StampedLock$Node r2 = r3.prev
            if (r2 != 0) goto L5c
            signalNext(r3)
            goto L5c
        L58:
            r1 = r0
            java.util.concurrent.locks.StampedLock$Node r0 = r0.prev
            goto L4
        L5c:
            goto L1
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.locks.StampedLock.cleanQueue():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0013, code lost:
    
        r0.casCowaiters(r1, r1.cowaiters);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void unlinkCowaiter(java.util.concurrent.locks.StampedLock.ReaderNode r4, java.util.concurrent.locks.StampedLock.ReaderNode r5) {
        /*
            r3 = this;
            if (r5 == 0) goto L1c
        L2:
            java.util.concurrent.locks.StampedLock$Node r0 = r5.prev
            if (r0 == 0) goto L1c
            int r0 = r5.status
            if (r0 < 0) goto L1c
            r0 = r5
        Lb:
            java.util.concurrent.locks.StampedLock$ReaderNode r1 = r0.cowaiters
            r2 = r1
            if (r1 != 0) goto L11
            return
        L11:
            if (r2 != r4) goto L1a
            java.util.concurrent.locks.StampedLock$ReaderNode r1 = r2.cowaiters
            r0.casCowaiters(r2, r1)
            goto L2
        L1a:
            r0 = r2
            goto Lb
        L1c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.locks.StampedLock.unlinkCowaiter(java.util.concurrent.locks.StampedLock$ReaderNode, java.util.concurrent.locks.StampedLock$ReaderNode):void");
    }

    private long cancelAcquire(Node node, boolean interrupted) {
        if (node != null) {
            node.waiter = null;
            node.status = Integer.MIN_VALUE;
            cleanQueue();
            if (node instanceof ReaderNode) {
                signalCowaiters((ReaderNode) node);
            }
        }
        return (interrupted || Thread.interrupted()) ? 1L : 0L;
    }

    private long cancelCowaiter(ReaderNode node, ReaderNode leader, boolean interrupted) {
        if (node != null) {
            node.waiter = null;
            node.status = Integer.MIN_VALUE;
            unlinkCowaiter(node, leader);
        }
        return (interrupted || Thread.interrupted()) ? 1L : 0L;
    }
}
