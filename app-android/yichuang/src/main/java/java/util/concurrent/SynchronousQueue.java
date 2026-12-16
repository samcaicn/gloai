package java.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.locks.LockSupport;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class SynchronousQueue<E> extends AbstractQueue<E> implements BlockingQueue<E>, Serializable {
    static final long SPIN_FOR_TIMEOUT_THRESHOLD = 1023;
    private static final long serialVersionUID = -3223113410248163686L;
    private ReentrantLock qlock;
    private volatile transient Transferer<E> transferer;
    private WaitQueue waitingConsumers;
    private WaitQueue waitingProducers;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class Transferer<E> {
        abstract E transfer(E e, boolean z, long j);

        Transferer() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class TransferStack<E> extends Transferer<E> {
        static final int DATA = 1;
        static final int FULFILLING = 2;
        static final int REQUEST = 0;
        private static final VarHandle SHEAD;
        volatile SNode head;

        TransferStack() {
        }

        static boolean isFulfilling(int m) {
            return (m & 2) != 0;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public static final class SNode implements ForkJoinPool.ManagedBlocker {
            private static final VarHandle SMATCH;
            private static final VarHandle SNEXT;
            private static final VarHandle SWAITER;
            Object item;
            volatile SNode match;
            int mode;
            volatile SNode next;
            volatile Thread waiter;

            SNode(Object item) {
                this.item = item;
            }

            boolean casNext(SNode cmp, SNode val) {
                return cmp == this.next && (boolean) SNEXT.compareAndSet(this, cmp, val);
            }

            boolean tryMatch(SNode s) {
                SNode sNode = this.match;
                SNode m = sNode;
                if (sNode == null) {
                    if ((boolean) SMATCH.compareAndSet(this, null, s)) {
                        Thread w = this.waiter;
                        if (w != null) {
                            LockSupport.unpark(w);
                        }
                        return true;
                    }
                    m = this.match;
                }
                return m == s;
            }

            boolean tryCancel() {
                return (boolean) SMATCH.compareAndSet(this, null, this);
            }

            boolean isCancelled() {
                return this.match == this;
            }

            @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
            public final boolean isReleasable() {
                return this.match != null || Thread.currentThread().isInterrupted();
            }

            @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
            public final boolean block() {
                while (!isReleasable()) {
                    LockSupport.park();
                }
                return true;
            }

            void forgetWaiter() {
                (void) SWAITER.setOpaque(this, null);
            }

            static {
                try {
                    MethodHandles.Lookup l = MethodHandles.lookup();
                    SMATCH = l.findVarHandle(SNode.class, "match", SNode.class);
                    SNEXT = l.findVarHandle(SNode.class, "next", SNode.class);
                    SWAITER = l.findVarHandle(SNode.class, "waiter", Thread.class);
                } catch (ReflectiveOperationException e) {
                    throw new ExceptionInInitializerError(e);
                }
            }
        }

        boolean casHead(SNode h, SNode nh) {
            return h == this.head && (boolean) SHEAD.compareAndSet(this, h, nh);
        }

        static SNode snode(SNode s, Object e, SNode next, int mode) {
            if (s == null) {
                s = new SNode(e);
            }
            s.mode = mode;
            s.next = next;
            return s;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x00c8 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00a8 A[SYNTHETIC] */
        @Override // java.util.concurrent.SynchronousQueue.Transferer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        E transfer(E r20, boolean r21, long r22) {
            /*
                Method dump skipped, instructions count: 286
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.SynchronousQueue.TransferStack.transfer(java.lang.Object, boolean, long):java.lang.Object");
        }

        void clean(SNode s) {
            SNode p;
            s.item = null;
            s.forgetWaiter();
            SNode past = s.next;
            if (past != null && past.isCancelled()) {
                past = past.next;
            }
            while (true) {
                SNode sNode = this.head;
                p = sNode;
                if (sNode == null || p == past || !p.isCancelled()) {
                    break;
                } else {
                    casHead(p, p.next);
                }
            }
            while (p != null && p != past) {
                SNode n = p.next;
                if (n != null && n.isCancelled()) {
                    p.casNext(n, n.next);
                } else {
                    p = n;
                }
            }
        }

        static {
            try {
                MethodHandles.Lookup l = MethodHandles.lookup();
                SHEAD = l.findVarHandle(TransferStack.class, "head", SNode.class);
            } catch (ReflectiveOperationException e) {
                throw new ExceptionInInitializerError(e);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class TransferQueue<E> extends Transferer<E> {
        private static final VarHandle QCLEANME;
        private static final VarHandle QHEAD;
        private static final VarHandle QTAIL;
        volatile transient QNode cleanMe;
        volatile transient QNode head;
        volatile transient QNode tail;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public static final class QNode implements ForkJoinPool.ManagedBlocker {
            private static final VarHandle QITEM;
            private static final VarHandle QNEXT;
            private static final VarHandle QWAITER;
            final boolean isData;
            volatile Object item;
            volatile QNode next;
            volatile Thread waiter;

            QNode(Object item, boolean isData) {
                this.item = item;
                this.isData = isData;
            }

            boolean casNext(QNode cmp, QNode val) {
                return this.next == cmp && (boolean) QNEXT.compareAndSet(this, cmp, val);
            }

            boolean casItem(Object cmp, Object val) {
                return this.item == cmp && (boolean) QITEM.compareAndSet(this, cmp, val);
            }

            boolean tryCancel(Object cmp) {
                return (boolean) QITEM.compareAndSet(this, cmp, this);
            }

            boolean isCancelled() {
                return this.item == this;
            }

            boolean isOffList() {
                return this.next == this;
            }

            void forgetWaiter() {
                (void) QWAITER.setOpaque(this, null);
            }

            boolean isFulfilled() {
                boolean z = this.isData;
                Object x = this.item;
                return z == (x == null) || x == this;
            }

            @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
            public final boolean isReleasable() {
                boolean z = this.isData;
                Object x = this.item;
                return z == (x == null) || x == this || Thread.currentThread().isInterrupted();
            }

            @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
            public final boolean block() {
                while (!isReleasable()) {
                    LockSupport.park();
                }
                return true;
            }

            static {
                try {
                    MethodHandles.Lookup l = MethodHandles.lookup();
                    QITEM = l.findVarHandle(QNode.class, "item", Object.class);
                    QNEXT = l.findVarHandle(QNode.class, "next", QNode.class);
                    QWAITER = l.findVarHandle(QNode.class, "waiter", Thread.class);
                } catch (ReflectiveOperationException e) {
                    throw new ExceptionInInitializerError(e);
                }
            }
        }

        TransferQueue() {
            QNode h = new QNode(null, false);
            this.head = h;
            this.tail = h;
        }

        void advanceHead(QNode h, QNode nh) {
            if (h == this.head && (boolean) QHEAD.compareAndSet(this, h, nh)) {
                h.next = h;
            }
        }

        void advanceTail(QNode t, QNode nt) {
            if (this.tail == t) {
                (boolean) QTAIL.compareAndSet(this, t, nt);
            }
        }

        boolean casCleanMe(QNode cmp, QNode val) {
            return this.cleanMe == cmp && (boolean) QCLEANME.compareAndSet(this, cmp, val);
        }

        /* JADX WARN: Code restructure failed: missing block: B:100:0x0119, code lost:
        
            r12.item = r12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:101:0x011b, code lost:
        
            if (r17 == null) goto L109;
         */
        /* JADX WARN: Code restructure failed: missing block: B:103:?, code lost:
        
            return (E) r17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x0121, code lost:
        
            return r22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:0x0109, code lost:
        
            if (r4 != 1) goto L102;
         */
        /* JADX WARN: Code restructure failed: missing block: B:95:0x010b, code lost:
        
            r12.forgetWaiter();
         */
        /* JADX WARN: Code restructure failed: missing block: B:97:0x0112, code lost:
        
            if (r12.isOffList() != false) goto L107;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x0114, code lost:
        
            advanceHead(r6, r12);
         */
        /* JADX WARN: Code restructure failed: missing block: B:99:0x0117, code lost:
        
            if (r17 == null) goto L107;
         */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00c4  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00c0 A[SYNTHETIC] */
        @Override // java.util.concurrent.SynchronousQueue.Transferer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        E transfer(E r22, boolean r23, long r24) {
            /*
                Method dump skipped, instructions count: 296
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.SynchronousQueue.TransferQueue.transfer(java.lang.Object, boolean, long):java.lang.Object");
        }

        void clean(QNode pred, QNode s) {
            QNode dn;
            QNode sn;
            s.forgetWaiter();
            while (pred.next == s) {
                QNode h = this.head;
                QNode hn = h.next;
                if (hn != null && hn.isCancelled()) {
                    advanceHead(h, hn);
                } else {
                    QNode t = this.tail;
                    if (t == h) {
                        return;
                    }
                    QNode tn = t.next;
                    if (t != this.tail) {
                        continue;
                    } else if (tn != null) {
                        advanceTail(t, tn);
                    } else {
                        if (s != t && ((sn = s.next) == s || pred.casNext(s, sn))) {
                            return;
                        }
                        QNode sn2 = this.cleanMe;
                        if (sn2 != null) {
                            QNode d = sn2.next;
                            if (d == null || d == sn2 || !d.isCancelled() || (d != t && (dn = d.next) != null && dn != d && sn2.casNext(d, dn))) {
                                casCleanMe(sn2, null);
                            }
                            if (sn2 == pred) {
                                return;
                            }
                        } else if (casCleanMe(null, pred)) {
                            return;
                        }
                    }
                }
            }
        }

        static {
            try {
                MethodHandles.Lookup l = MethodHandles.lookup();
                QHEAD = l.findVarHandle(TransferQueue.class, "head", QNode.class);
                QTAIL = l.findVarHandle(TransferQueue.class, "tail", QNode.class);
                QCLEANME = l.findVarHandle(TransferQueue.class, "cleanMe", QNode.class);
            } catch (ReflectiveOperationException e) {
                throw new ExceptionInInitializerError(e);
            }
        }
    }

    public SynchronousQueue() {
        this(false);
    }

    public SynchronousQueue(boolean fair) {
        this.transferer = fair ? new TransferQueue<>() : new TransferStack<>();
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e) throws InterruptedException {
        if (e == null) {
            throw new NullPointerException();
        }
        if (this.transferer.transfer(e, false, 0L) == null) {
            Thread.interrupted();
            throw new InterruptedException();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E e, long timeout, TimeUnit unit) throws InterruptedException {
        if (e == null) {
            throw new NullPointerException();
        }
        if (this.transferer.transfer(e, true, unit.toNanos(timeout)) != null) {
            return true;
        }
        if (!Thread.interrupted()) {
            return false;
        }
        throw new InterruptedException();
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        if (e != null) {
            return this.transferer.transfer(e, true, 0L) != null;
        }
        throw new NullPointerException();
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        E e = this.transferer.transfer(null, false, 0L);
        if (e != null) {
            return e;
        }
        Thread.interrupted();
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        E e = this.transferer.transfer(null, true, unit.toNanos(timeout));
        if (e != null || !Thread.interrupted()) {
            return e;
        }
        throw new InterruptedException();
    }

    @Override // java.util.Queue
    public E poll() {
        return this.transferer.transfer(null, true, 0L);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 0;
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return 0;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean containsAll(Collection<?> c) {
        return c.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> c) {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection<?> c) {
        return false;
    }

    @Override // java.util.Queue
    public E peek() {
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return Collections.emptyIterator();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.emptySpliterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return new Object[0];
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] a) {
        if (a.length > 0) {
            a[0] = null;
        }
        return a;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return "[]";
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c) {
        Objects.requireNonNull(c);
        if (c == this) {
            throw new IllegalArgumentException();
        }
        int n = 0;
        while (true) {
            E e = poll();
            if (e != null) {
                c.add(e);
                n++;
            } else {
                return n;
            }
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c, int maxElements) {
        Objects.requireNonNull(c);
        if (c == this) {
            throw new IllegalArgumentException();
        }
        int n = 0;
        while (n < maxElements) {
            E e = poll();
            if (e == null) {
                break;
            }
            c.add(e);
            n++;
        }
        return n;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static class WaitQueue implements Serializable {
        WaitQueue() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static class LifoWaitQueue extends WaitQueue {
        private static final long serialVersionUID = -3633113410248163686L;

        LifoWaitQueue() {
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static class FifoWaitQueue extends WaitQueue {
        private static final long serialVersionUID = -3623113410248163686L;

        FifoWaitQueue() {
        }
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        boolean fair = this.transferer instanceof TransferQueue;
        if (fair) {
            this.qlock = new ReentrantLock(true);
            this.waitingProducers = new FifoWaitQueue();
            this.waitingConsumers = new FifoWaitQueue();
        } else {
            this.qlock = new ReentrantLock();
            this.waitingProducers = new LifoWaitQueue();
            this.waitingConsumers = new LifoWaitQueue();
        }
        s.defaultWriteObject();
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        if (this.waitingProducers instanceof FifoWaitQueue) {
            this.transferer = new TransferQueue();
        } else {
            this.transferer = new TransferStack();
        }
    }
}
