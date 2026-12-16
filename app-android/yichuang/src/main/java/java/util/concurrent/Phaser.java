package java.util.concurrent;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Phaser {
    private static final long COUNTS_MASK = 4294967295L;
    private static final int EMPTY = 1;
    private static final int MAX_PARTIES = 65535;
    private static final int MAX_PHASE = Integer.MAX_VALUE;
    private static final int NCPU = Runtime.getRuntime().availableProcessors();
    private static final int ONE_ARRIVAL = 1;
    private static final int ONE_DEREGISTER = 65537;
    private static final int ONE_PARTY = 65536;
    private static final long PARTIES_MASK = 4294901760L;
    private static final int PARTIES_SHIFT = 16;
    private static final int PHASE_SHIFT = 32;
    static final int SPINS_PER_ARRIVAL;
    private static final VarHandle STATE;
    private static final long TERMINATION_BIT = Long.MIN_VALUE;
    private static final int UNARRIVED_MASK = 65535;
    private final AtomicReference<QNode> evenQ;
    private final AtomicReference<QNode> oddQ;
    private final Phaser parent;
    private final Phaser root;
    private volatile long state;

    private static int unarrivedOf(long s) {
        int counts = (int) s;
        if (counts == 1) {
            return 0;
        }
        return 65535 & counts;
    }

    private static int partiesOf(long s) {
        return ((int) s) >>> 16;
    }

    private static int phaseOf(long s) {
        return (int) (s >>> 32);
    }

    private static int arrivedOf(long s) {
        int counts = (int) s;
        if (counts == 1) {
            return 0;
        }
        return (counts >>> 16) - (65535 & counts);
    }

    private String badArrive(long s) {
        return "Attempted arrival of unregistered party for " + stateToString(s);
    }

    private String badRegister(long s) {
        return "Attempt to register more than 65535 parties for " + stateToString(s);
    }

    private int doArrive(int adjust) {
        long s;
        int phase;
        int unarrived;
        long s2;
        long n;
        Phaser root = this.root;
        do {
            s = root == this ? this.state : reconcileState();
            phase = (int) (s >>> 32);
            if (phase < 0) {
                return phase;
            }
            int counts = (int) s;
            unarrived = counts == 1 ? 0 : 65535 & counts;
            if (unarrived <= 0) {
                throw new IllegalStateException(badArrive(s));
            }
            s2 = s - adjust;
        } while (!(boolean) STATE.compareAndSet(this, s, s2));
        if (unarrived == 1) {
            long n2 = s2 & PARTIES_MASK;
            int nextUnarrived = ((int) n2) >>> 16;
            if (root == this) {
                if (onAdvance(phase, nextUnarrived)) {
                    n = Long.MIN_VALUE | n2;
                } else if (nextUnarrived == 0) {
                    n = 1 | n2;
                } else {
                    n = nextUnarrived | n2;
                }
                int nextPhase = (phase + 1) & Integer.MAX_VALUE;
                (boolean) STATE.compareAndSet(this, s2, n | (nextPhase << 32));
                releaseWaiters(phase);
                return phase;
            }
            if (nextUnarrived != 0) {
                return this.parent.doArrive(1);
            }
            int phase2 = this.parent.doArrive(ONE_DEREGISTER);
            (boolean) STATE.compareAndSet(this, s2, s2 | 1);
            return phase2;
        }
        return phase;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007a, code lost:
    
        r1 = r11.doRegister(1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007f, code lost:
    
        if (r1 >= 0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0083, code lost:
    
        r8 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0092, code lost:
    
        if ((boolean) java.util.concurrent.Phaser.STATE.weakCompareAndSet(r19, r12, (r8 << 32) | r9) != false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0094, code lost:
    
        r12 = r19.state;
        r8 = (int) (r19.root.state >>> 32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a0, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int doRegister(int r20) {
        /*
            Method dump skipped, instructions count: 182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.Phaser.doRegister(int):int");
    }

    private long reconcileState() {
        long j;
        Phaser root = this.root;
        long s = this.state;
        if (root == this) {
            return s;
        }
        long s2 = s;
        while (true) {
            int phase = (int) (root.state >>> 32);
            if (phase == ((int) (s2 >>> 32))) {
                return s2;
            }
            VarHandle varHandle = STATE;
            long j2 = phase << 32;
            if (phase < 0) {
                j = COUNTS_MASK & s2;
            } else {
                int p = ((int) s2) >>> 16;
                j = p == 0 ? 1L : (PARTIES_MASK & s2) | p;
            }
            long s3 = j | j2;
            if ((boolean) varHandle.weakCompareAndSet(this, s2, s3)) {
                return s3;
            }
            s2 = this.state;
        }
    }

    public Phaser() {
        this(null, 0);
    }

    public Phaser(int parties) {
        this(null, parties);
    }

    public Phaser(Phaser parent) {
        this(parent, 0);
    }

    public Phaser(Phaser parent, int parties) {
        if ((parties >>> 16) != 0) {
            throw new IllegalArgumentException("Illegal number of parties");
        }
        int phase = 0;
        this.parent = parent;
        if (parent != null) {
            Phaser root = parent.root;
            this.root = root;
            this.evenQ = root.evenQ;
            this.oddQ = root.oddQ;
            if (parties != 0) {
                phase = parent.doRegister(1);
            }
        } else {
            this.root = this;
            this.evenQ = new AtomicReference<>();
            this.oddQ = new AtomicReference<>();
        }
        this.state = parties == 0 ? 1L : (phase << 32) | (parties << 16) | parties;
    }

    public int register() {
        return doRegister(1);
    }

    public int bulkRegister(int parties) {
        if (parties < 0) {
            throw new IllegalArgumentException();
        }
        if (parties == 0) {
            return getPhase();
        }
        return doRegister(parties);
    }

    public int arrive() {
        return doArrive(1);
    }

    public int arriveAndDeregister() {
        return doArrive(ONE_DEREGISTER);
    }

    public int arriveAndAwaitAdvance() {
        long s;
        int phase;
        int unarrived;
        long s2;
        long n;
        Phaser root = this.root;
        do {
            s = root == this ? this.state : reconcileState();
            phase = (int) (s >>> 32);
            if (phase < 0) {
                return phase;
            }
            int counts = (int) s;
            unarrived = counts == 1 ? 0 : 65535 & counts;
            if (unarrived <= 0) {
                throw new IllegalStateException(badArrive(s));
            }
            s2 = s - 1;
        } while (!(boolean) STATE.compareAndSet(this, s, s2));
        if (unarrived > 1) {
            return root.internalAwaitAdvance(phase, null);
        }
        if (root != this) {
            return this.parent.arriveAndAwaitAdvance();
        }
        long n2 = PARTIES_MASK & s2;
        int nextUnarrived = ((int) n2) >>> 16;
        if (onAdvance(phase, nextUnarrived)) {
            n = n2 | Long.MIN_VALUE;
        } else if (nextUnarrived == 0) {
            n = n2 | 1;
        } else {
            n = n2 | nextUnarrived;
        }
        int nextPhase = (phase + 1) & Integer.MAX_VALUE;
        if (!(boolean) STATE.compareAndSet(this, s2, n | (nextPhase << 32))) {
            return (int) (this.state >>> 32);
        }
        releaseWaiters(phase);
        return nextPhase;
    }

    public int awaitAdvance(int phase) {
        Phaser root = this.root;
        long s = root == this ? this.state : reconcileState();
        int p = (int) (s >>> 32);
        if (phase < 0) {
            return phase;
        }
        if (p == phase) {
            return root.internalAwaitAdvance(phase, null);
        }
        return p;
    }

    public int awaitAdvanceInterruptibly(int phase) throws InterruptedException {
        Phaser root = this.root;
        long s = root == this ? this.state : reconcileState();
        int p = (int) (s >>> 32);
        if (phase < 0) {
            return phase;
        }
        if (p == phase) {
            QNode node = new QNode(this, phase, true, false, 0L);
            p = root.internalAwaitAdvance(phase, node);
            if (node.wasInterrupted) {
                throw new InterruptedException();
            }
        }
        return p;
    }

    public int awaitAdvanceInterruptibly(int phase, long timeout, TimeUnit unit) throws InterruptedException, TimeoutException {
        long nanos = unit.toNanos(timeout);
        Phaser root = this.root;
        long s = root == this ? this.state : reconcileState();
        int p = (int) (s >>> 32);
        if (phase < 0) {
            return phase;
        }
        if (p == phase) {
            QNode node = new QNode(this, phase, true, true, nanos);
            p = root.internalAwaitAdvance(phase, node);
            if (node.wasInterrupted) {
                throw new InterruptedException();
            }
            if (p == phase) {
                throw new TimeoutException();
            }
        }
        return p;
    }

    public void forceTermination() {
        long s;
        Phaser root = this.root;
        do {
            s = root.state;
            if (s < 0) {
                return;
            }
        } while (!(boolean) STATE.compareAndSet(root, s, s | Long.MIN_VALUE));
        releaseWaiters(0);
        releaseWaiters(1);
    }

    public final int getPhase() {
        return (int) (this.root.state >>> 32);
    }

    public int getRegisteredParties() {
        return partiesOf(this.state);
    }

    public int getArrivedParties() {
        return arrivedOf(reconcileState());
    }

    public int getUnarrivedParties() {
        return unarrivedOf(reconcileState());
    }

    public Phaser getParent() {
        return this.parent;
    }

    public Phaser getRoot() {
        return this.root;
    }

    public boolean isTerminated() {
        return this.root.state < 0;
    }

    protected boolean onAdvance(int phase, int registeredParties) {
        return registeredParties == 0;
    }

    public String toString() {
        return stateToString(reconcileState());
    }

    private String stateToString(long s) {
        return super.toString() + "[phase = " + phaseOf(s) + " parties = " + partiesOf(s) + " arrived = " + arrivedOf(s) + "]";
    }

    private void releaseWaiters(int phase) {
        Thread t;
        AtomicReference<QNode> head = (phase & 1) == 0 ? this.evenQ : this.oddQ;
        while (true) {
            QNode q = head.get();
            if (q != null && q.phase != ((int) (this.root.state >>> 32))) {
                if (head.compareAndSet(q, q.next) && (t = q.thread) != null) {
                    q.thread = null;
                    LockSupport.unpark(t);
                }
            } else {
                return;
            }
        }
    }

    private int abortWait(int phase) {
        int p;
        Thread t;
        AtomicReference<QNode> head = (phase & 1) == 0 ? this.evenQ : this.oddQ;
        while (true) {
            QNode q = head.get();
            p = (int) (this.root.state >>> 32);
            if (q == null || ((t = q.thread) != null && q.phase == p)) {
                break;
            }
            if (head.compareAndSet(q, q.next) && t != null) {
                q.thread = null;
                LockSupport.unpark(t);
            }
        }
        return p;
    }

    static {
        SPINS_PER_ARRIVAL = NCPU < 2 ? 1 : 256;
        try {
            MethodHandles.Lookup l = MethodHandles.lookup();
            STATE = l.findVarHandle(Phaser.class, "state", Long.TYPE);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private int internalAwaitAdvance(int phase, QNode node) {
        int p;
        int lastUnarrived;
        boolean interrupted;
        releaseWaiters(phase - 1);
        int lastUnarrived2 = 0;
        int spins = SPINS_PER_ARRIVAL;
        QNode node2 = node;
        boolean queued = false;
        while (true) {
            long s = this.state;
            int i = (int) (s >>> 32);
            p = i;
            if (i != phase) {
                break;
            }
            if (node2 == null) {
                int unarrived = ((int) s) & 65535;
                if (unarrived != lastUnarrived2) {
                    lastUnarrived2 = unarrived;
                    if (unarrived < NCPU) {
                        spins += SPINS_PER_ARRIVAL;
                        lastUnarrived = lastUnarrived2;
                        interrupted = Thread.interrupted();
                        if (!interrupted || spins - 1 < 0) {
                            QNode node3 = new QNode(this, phase, false, false, 0L);
                            node3.wasInterrupted = interrupted;
                            node2 = node3;
                            spins = spins;
                        }
                        lastUnarrived2 = lastUnarrived;
                    }
                }
                lastUnarrived = lastUnarrived2;
                interrupted = Thread.interrupted();
                if (!interrupted) {
                }
                QNode node32 = new QNode(this, phase, false, false, 0L);
                node32.wasInterrupted = interrupted;
                node2 = node32;
                spins = spins;
                lastUnarrived2 = lastUnarrived;
            } else {
                if (node2.isReleasable()) {
                    break;
                }
                if (!queued) {
                    AtomicReference<QNode> head = (phase & 1) == 0 ? this.evenQ : this.oddQ;
                    QNode q = head.get();
                    node2.next = q;
                    if (q == null || q.phase == phase) {
                        if (((int) (this.state >>> 32)) == phase) {
                            queued = head.compareAndSet(q, node2);
                        }
                    }
                } else {
                    try {
                        ForkJoinPool.managedBlock(node2);
                    } catch (InterruptedException e) {
                        node2.wasInterrupted = true;
                    }
                }
            }
        }
        if (node2 != null) {
            if (node2.thread != null) {
                node2.thread = null;
            }
            if (node2.wasInterrupted && !node2.interruptible) {
                Thread.currentThread().interrupt();
            }
            if (p == phase) {
                int i2 = (int) (this.state >>> 32);
                p = i2;
                if (i2 == phase) {
                    return abortWait(phase);
                }
            }
        }
        releaseWaiters(phase);
        return p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class QNode implements ForkJoinPool.ManagedBlocker {
        final long deadline;
        final boolean interruptible;
        long nanos;
        QNode next;
        final int phase;
        final Phaser phaser;
        volatile Thread thread;
        final boolean timed;
        boolean wasInterrupted;

        QNode(Phaser phaser, int phase, boolean interruptible, boolean timed, long nanos) {
            this.phaser = phaser;
            this.phase = phase;
            this.interruptible = interruptible;
            this.nanos = nanos;
            this.timed = timed;
            this.deadline = timed ? System.nanoTime() + nanos : 0L;
            this.thread = Thread.currentThread();
        }

        @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
        public boolean isReleasable() {
            if (this.thread == null) {
                return true;
            }
            if (this.phaser.getPhase() != this.phase) {
                this.thread = null;
                return true;
            }
            if (Thread.interrupted()) {
                this.wasInterrupted = true;
            }
            if (this.wasInterrupted && this.interruptible) {
                this.thread = null;
                return true;
            }
            if (this.timed) {
                if (this.nanos > 0) {
                    long nanoTime = this.deadline - System.nanoTime();
                    this.nanos = nanoTime;
                    if (nanoTime > 0) {
                        return false;
                    }
                }
                this.thread = null;
                return true;
            }
            return false;
        }

        @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
        public boolean block() {
            while (!isReleasable()) {
                if (this.timed) {
                    LockSupport.parkNanos(this, this.nanos);
                } else {
                    LockSupport.park(this);
                }
            }
            return true;
        }
    }
}
