package java.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Spliterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class LinkedBlockingQueue<E> extends AbstractQueue<E> implements BlockingQueue<E>, Serializable {
    private static final long serialVersionUID = -6903933977591709194L;
    private final int capacity;
    private final AtomicInteger count;
    transient Node<E> head;
    private transient Node<E> last;
    private final Condition notEmpty;
    private final Condition notFull;
    private final ReentrantLock putLock;
    private final ReentrantLock takeLock;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Node<E> {
        E item;
        Node<E> next;

        Node(E x) {
            this.item = x;
        }
    }

    private void signalNotEmpty() {
        ReentrantLock takeLock = this.takeLock;
        takeLock.lock();
        try {
            this.notEmpty.signal();
        } finally {
            takeLock.unlock();
        }
    }

    private void signalNotFull() {
        ReentrantLock putLock = this.putLock;
        putLock.lock();
        try {
            this.notFull.signal();
        } finally {
            putLock.unlock();
        }
    }

    private void enqueue(Node<E> node) {
        this.last.next = node;
        this.last = node;
    }

    private E dequeue() {
        Node<E> h = this.head;
        Node<E> first = h.next;
        h.next = h;
        this.head = first;
        E x = first.item;
        first.item = null;
        return x;
    }

    void fullyLock() {
        this.putLock.lock();
        this.takeLock.lock();
    }

    void fullyUnlock() {
        this.takeLock.unlock();
        this.putLock.unlock();
    }

    public LinkedBlockingQueue() {
        this(Integer.MAX_VALUE);
    }

    public LinkedBlockingQueue(int capacity) {
        this.count = new AtomicInteger();
        this.takeLock = new ReentrantLock();
        this.notEmpty = this.takeLock.newCondition();
        this.putLock = new ReentrantLock();
        this.notFull = this.putLock.newCondition();
        if (capacity <= 0) {
            throw new IllegalArgumentException();
        }
        this.capacity = capacity;
        Node<E> node = new Node<>(null);
        this.head = node;
        this.last = node;
    }

    public LinkedBlockingQueue(Collection<? extends E> c) {
        this(Integer.MAX_VALUE);
        ReentrantLock putLock = this.putLock;
        putLock.lock();
        int n = 0;
        try {
            for (E e : c) {
                if (e == null) {
                    throw new NullPointerException();
                }
                if (n == this.capacity) {
                    throw new IllegalStateException("Queue full");
                }
                enqueue(new Node<>(e));
                n++;
            }
            this.count.set(n);
        } finally {
            putLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.count.get();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return this.capacity - this.count.get();
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e) throws InterruptedException {
        if (e == null) {
            throw new NullPointerException();
        }
        Node<E> node = new Node<>(e);
        ReentrantLock putLock = this.putLock;
        AtomicInteger count = this.count;
        putLock.lockInterruptibly();
        while (count.get() == this.capacity) {
            try {
                this.notFull.await();
            } finally {
                putLock.unlock();
            }
        }
        enqueue(node);
        int c = count.getAndIncrement();
        if (c + 1 < this.capacity) {
            this.notFull.signal();
        }
        if (c == 0) {
            signalNotEmpty();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E e, long timeout, TimeUnit unit) throws InterruptedException {
        if (e == null) {
            throw new NullPointerException();
        }
        long nanos = unit.toNanos(timeout);
        ReentrantLock putLock = this.putLock;
        AtomicInteger count = this.count;
        putLock.lockInterruptibly();
        while (count.get() == this.capacity) {
            try {
                if (nanos > 0) {
                    nanos = this.notFull.awaitNanos(nanos);
                } else {
                    putLock.unlock();
                    return false;
                }
            } finally {
                putLock.unlock();
            }
        }
        enqueue(new Node<>(e));
        int c = count.getAndIncrement();
        if (c + 1 < this.capacity) {
            this.notFull.signal();
        }
        if (c == 0) {
            signalNotEmpty();
            return true;
        }
        return true;
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        if (e == null) {
            throw new NullPointerException();
        }
        AtomicInteger count = this.count;
        if (count.get() == this.capacity) {
            return false;
        }
        Node<E> node = new Node<>(e);
        ReentrantLock putLock = this.putLock;
        putLock.lock();
        try {
            if (count.get() == this.capacity) {
                return false;
            }
            enqueue(node);
            int c = count.getAndIncrement();
            if (c + 1 < this.capacity) {
                this.notFull.signal();
            }
            if (c == 0) {
                signalNotEmpty();
                return true;
            }
            return true;
        } finally {
            putLock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        AtomicInteger count = this.count;
        ReentrantLock takeLock = this.takeLock;
        takeLock.lockInterruptibly();
        while (count.get() == 0) {
            try {
                this.notEmpty.await();
            } catch (Throwable th) {
                takeLock.unlock();
                throw th;
            }
        }
        E x = dequeue();
        int c = count.getAndDecrement();
        if (c > 1) {
            this.notEmpty.signal();
        }
        takeLock.unlock();
        if (c == this.capacity) {
            signalNotFull();
        }
        return x;
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(timeout);
        AtomicInteger count = this.count;
        ReentrantLock takeLock = this.takeLock;
        takeLock.lockInterruptibly();
        while (count.get() == 0) {
            try {
                if (nanos > 0) {
                    nanos = this.notEmpty.awaitNanos(nanos);
                } else {
                    takeLock.unlock();
                    return null;
                }
            } catch (Throwable th) {
                takeLock.unlock();
                throw th;
            }
        }
        E x = dequeue();
        int c = count.getAndDecrement();
        if (c > 1) {
            this.notEmpty.signal();
        }
        takeLock.unlock();
        if (c == this.capacity) {
            signalNotFull();
        }
        return x;
    }

    @Override // java.util.Queue
    public E poll() {
        AtomicInteger count = this.count;
        if (count.get() == 0) {
            return null;
        }
        ReentrantLock takeLock = this.takeLock;
        takeLock.lock();
        try {
            if (count.get() == 0) {
                return null;
            }
            E x = dequeue();
            int c = count.getAndDecrement();
            if (c > 1) {
                this.notEmpty.signal();
            }
            takeLock.unlock();
            if (c == this.capacity) {
                signalNotFull();
            }
            return x;
        } finally {
            takeLock.unlock();
        }
    }

    @Override // java.util.Queue
    public E peek() {
        AtomicInteger count = this.count;
        if (count.get() == 0) {
            return null;
        }
        ReentrantLock takeLock = this.takeLock;
        takeLock.lock();
        try {
            return count.get() > 0 ? this.head.next.item : null;
        } finally {
            takeLock.unlock();
        }
    }

    void unlink(Node<E> p, Node<E> pred) {
        p.item = null;
        pred.next = p.next;
        if (this.last == p) {
            this.last = pred;
        }
        if (this.count.getAndDecrement() == this.capacity) {
            this.notFull.signal();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        if (o == null) {
            return false;
        }
        fullyLock();
        try {
            Node<E> pred = this.head;
            for (Node<E> p = pred.next; p != null; p = p.next) {
                if (!o.equals(p.item)) {
                    pred = p;
                } else {
                    unlink(p, pred);
                    fullyUnlock();
                    return true;
                }
            }
            return false;
        } finally {
            fullyUnlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (o == null) {
            return false;
        }
        fullyLock();
        try {
            for (Node<E> p = this.head.next; p != null; p = p.next) {
                if (o.equals(p.item)) {
                    fullyUnlock();
                    return true;
                }
            }
            return false;
        } finally {
            fullyUnlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        fullyLock();
        try {
            int size = this.count.get();
            Object[] a = new Object[size];
            int k = 0;
            Node<E> p = this.head.next;
            while (p != null) {
                int k2 = k + 1;
                a[k] = p.item;
                p = p.next;
                k = k2;
            }
            return a;
        } finally {
            fullyUnlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        fullyLock();
        try {
            int i = this.count.get();
            if (tArr.length < i) {
                tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), i);
            }
            int i2 = 0;
            Node<E> node = this.head.next;
            while (node != null) {
                tArr[i2] = node.item;
                node = node.next;
                i2++;
            }
            if (tArr.length > i2) {
                tArr[i2] = 0;
            }
            return tArr;
        } finally {
            fullyUnlock();
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return Helpers.collectionToString(this);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        fullyLock();
        try {
            Node<E> h = this.head;
            while (true) {
                Node<E> p = h.next;
                if (p == null) {
                    break;
                }
                h.next = h;
                p.item = null;
                h = p;
            }
            Node<E> h2 = this.last;
            this.head = h2;
            if (this.count.getAndSet(0) == this.capacity) {
                this.notFull.signal();
            }
        } finally {
            fullyUnlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c) {
        return drainTo(c, Integer.MAX_VALUE);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection, int i) {
        Objects.requireNonNull(collection);
        if (collection == this) {
            throw new IllegalArgumentException();
        }
        boolean z = false;
        if (i <= 0) {
            return 0;
        }
        boolean z2 = false;
        ReentrantLock reentrantLock = this.takeLock;
        reentrantLock.lock();
        try {
            int min = Math.min(i, this.count.get());
            Node<E> node = this.head;
            int i2 = 0;
            while (true) {
                if (i2 >= min) {
                    break;
                }
                try {
                    Node<E> node2 = node.next;
                    collection.add(node2.item);
                    node2.item = null;
                    node.next = node;
                    node = node2;
                    i2++;
                } finally {
                    if (i2 > 0) {
                        this.head = node;
                        if (this.count.getAndAdd(-i2) == this.capacity) {
                            z = true;
                        }
                        boolean z3 = z;
                    }
                }
            }
            return min;
        } finally {
            reentrantLock.unlock();
            if (0 != 0) {
                signalNotFull();
            }
        }
    }

    Node<E> succ(Node<E> p) {
        Node<E> p2 = p.next;
        return p == p2 ? this.head.next : p2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new Itr();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class Itr implements Iterator<E> {
        private Node<E> ancestor;
        private Node<E> lastRet;
        private Node<E> next;
        private E nextItem;

        Itr() {
            LinkedBlockingQueue.this.fullyLock();
            try {
                Node<E> node = LinkedBlockingQueue.this.head.next;
                this.next = node;
                if (node != null) {
                    this.nextItem = this.next.item;
                }
            } finally {
                LinkedBlockingQueue.this.fullyUnlock();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next != null;
        }

        @Override // java.util.Iterator
        public E next() {
            Node<E> p = this.next;
            if (p == null) {
                throw new NoSuchElementException();
            }
            this.lastRet = p;
            E x = this.nextItem;
            LinkedBlockingQueue.this.fullyLock();
            E e = null;
            try {
                Node<E> p2 = p.next;
                while (p2 != null) {
                    E e2 = p2.item;
                    e = e2;
                    if (e2 != null) {
                        break;
                    }
                    p2 = LinkedBlockingQueue.this.succ(p2);
                }
                this.next = p2;
                this.nextItem = e;
                return x;
            } finally {
                LinkedBlockingQueue.this.fullyUnlock();
            }
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> action) {
            int n;
            Objects.requireNonNull(action);
            Node<E> node = this.next;
            Node<E> p = node;
            if (node == null) {
                return;
            }
            this.lastRet = p;
            this.next = null;
            Object[] es = null;
            int len = 1;
            do {
                LinkedBlockingQueue.this.fullyLock();
                if (es == null) {
                    try {
                        Node<E> q = p.next;
                        p = q;
                        while (q != null && (q.item == null || (len = len + 1) != 64)) {
                            q = LinkedBlockingQueue.this.succ(q);
                        }
                        es = new Object[len];
                        es[0] = this.nextItem;
                        this.nextItem = null;
                        n = 1;
                    } catch (Throwable th) {
                        LinkedBlockingQueue.this.fullyUnlock();
                        throw th;
                    }
                } else {
                    n = 0;
                }
                while (p != null && n < len) {
                    E e = p.item;
                    es[n] = e;
                    if (e != null) {
                        this.lastRet = p;
                        n++;
                    }
                    p = LinkedBlockingQueue.this.succ(p);
                }
                LinkedBlockingQueue.this.fullyUnlock();
                for (int i = 0; i < n; i++) {
                    action.accept(es[i]);
                }
                if (n <= 0) {
                    return;
                }
            } while (p != null);
        }

        @Override // java.util.Iterator
        public void remove() {
            Node<E> p = this.lastRet;
            if (p == null) {
                throw new IllegalStateException();
            }
            this.lastRet = null;
            LinkedBlockingQueue.this.fullyLock();
            try {
                if (p.item != null) {
                    if (this.ancestor == null) {
                        this.ancestor = LinkedBlockingQueue.this.head;
                    }
                    this.ancestor = LinkedBlockingQueue.this.findPred(p, this.ancestor);
                    LinkedBlockingQueue.this.unlink(p, this.ancestor);
                }
            } finally {
                LinkedBlockingQueue.this.fullyUnlock();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private final class LBQSpliterator implements Spliterator<E> {
        static final int MAX_BATCH = 33554432;
        int batch;
        Node<E> current;
        long est;
        boolean exhausted;

        LBQSpliterator() {
            this.est = LinkedBlockingQueue.this.size();
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return this.est;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
        /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
        @Override // java.util.Spliterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.util.Spliterator<E> trySplit() {
            /*
                r12 = this;
                boolean r0 = r12.exhausted
                if (r0 != 0) goto L7c
                java.util.concurrent.LinkedBlockingQueue$Node<E> r0 = r12.current
                r1 = r0
                if (r0 != 0) goto L12
                java.util.concurrent.LinkedBlockingQueue r0 = java.util.concurrent.LinkedBlockingQueue.this
                java.util.concurrent.LinkedBlockingQueue$Node<E> r0 = r0.head
                java.util.concurrent.LinkedBlockingQueue$Node<E> r0 = r0.next
                r1 = r0
                if (r0 == 0) goto L7c
            L12:
                java.util.concurrent.LinkedBlockingQueue$Node<E> r0 = r1.next
                if (r0 == 0) goto L7c
                int r0 = r12.batch
                r2 = 1
                int r0 = r0 + r2
                r3 = 33554432(0x2000000, float:9.403955E-38)
                int r0 = java.lang.Math.min(r0, r3)
                r12.batch = r0
                java.lang.Object[] r3 = new java.lang.Object[r0]
                r4 = 0
                java.util.concurrent.LinkedBlockingQueue$Node<E> r5 = r12.current
                java.util.concurrent.LinkedBlockingQueue r6 = java.util.concurrent.LinkedBlockingQueue.this
                r6.fullyLock()
                if (r5 != 0) goto L3a
                java.util.concurrent.LinkedBlockingQueue r6 = java.util.concurrent.LinkedBlockingQueue.this     // Catch: java.lang.Throwable -> L38
                java.util.concurrent.LinkedBlockingQueue$Node<E> r6 = r6.head     // Catch: java.lang.Throwable -> L38
                java.util.concurrent.LinkedBlockingQueue$Node<E> r6 = r6.next     // Catch: java.lang.Throwable -> L38
                r5 = r6
                if (r6 == 0) goto L54
                goto L3a
            L38:
                r2 = move-exception
                goto L4e
            L3a:
                if (r5 == 0) goto L54
                if (r4 >= r0) goto L54
                E r6 = r5.item     // Catch: java.lang.Throwable -> L38
                r3[r4] = r6     // Catch: java.lang.Throwable -> L38
                if (r6 == 0) goto L46
                int r4 = r4 + 1
            L46:
                java.util.concurrent.LinkedBlockingQueue r6 = java.util.concurrent.LinkedBlockingQueue.this     // Catch: java.lang.Throwable -> L38
                java.util.concurrent.LinkedBlockingQueue$Node r6 = r6.succ(r5)     // Catch: java.lang.Throwable -> L38
                r5 = r6
                goto L3a
            L4e:
                java.util.concurrent.LinkedBlockingQueue r6 = java.util.concurrent.LinkedBlockingQueue.this
                r6.fullyUnlock()
                throw r2
            L54:
                java.util.concurrent.LinkedBlockingQueue r6 = java.util.concurrent.LinkedBlockingQueue.this
                r6.fullyUnlock()
                r12.current = r5
                r6 = 0
                if (r5 != 0) goto L65
                r12.est = r6
                r12.exhausted = r2
                goto L71
            L65:
                long r8 = r12.est
                long r10 = (long) r4
                long r8 = r8 - r10
                r12.est = r8
                int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
                if (r2 >= 0) goto L71
                r12.est = r6
            L71:
                if (r4 <= 0) goto L7c
            L74:
                r2 = 0
                r6 = 4368(0x1110, float:6.121E-42)
                java.util.Spliterator r2 = java.util.Spliterators.spliterator(r3, r2, r4, r6)
                return r2
            L7c:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.LinkedBlockingQueue.LBQSpliterator.trySplit():java.util.Spliterator");
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        
            if (r1 != null) goto L28;
         */
        @Override // java.util.Spliterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean tryAdvance(java.util.function.Consumer<? super E> r4) {
            /*
                r3 = this;
                java.util.Objects.requireNonNull(r4)
                boolean r0 = r3.exhausted
                if (r0 != 0) goto L43
                r0 = 0
                java.util.concurrent.LinkedBlockingQueue r1 = java.util.concurrent.LinkedBlockingQueue.this
                r1.fullyLock()
                java.util.concurrent.LinkedBlockingQueue$Node<E> r1 = r3.current     // Catch: java.lang.Throwable -> L3c
                r2 = r1
                if (r1 != 0) goto L1b
                java.util.concurrent.LinkedBlockingQueue r1 = java.util.concurrent.LinkedBlockingQueue.this     // Catch: java.lang.Throwable -> L3c
                java.util.concurrent.LinkedBlockingQueue$Node<E> r1 = r1.head     // Catch: java.lang.Throwable -> L3c
                java.util.concurrent.LinkedBlockingQueue$Node<E> r1 = r1.next     // Catch: java.lang.Throwable -> L3c
                r2 = r1
                if (r1 == 0) goto L29
            L1b:
                E r1 = r2.item     // Catch: java.lang.Throwable -> L3c
                r0 = r1
                java.util.concurrent.LinkedBlockingQueue r1 = java.util.concurrent.LinkedBlockingQueue.this     // Catch: java.lang.Throwable -> L3c
                java.util.concurrent.LinkedBlockingQueue$Node r1 = r1.succ(r2)     // Catch: java.lang.Throwable -> L3c
                r2 = r1
                if (r0 != 0) goto L29
                if (r2 != 0) goto L1b
            L29:
                r3.current = r2     // Catch: java.lang.Throwable -> L3c
                r1 = 1
                if (r2 != 0) goto L30
                r3.exhausted = r1     // Catch: java.lang.Throwable -> L3c
            L30:
                java.util.concurrent.LinkedBlockingQueue r2 = java.util.concurrent.LinkedBlockingQueue.this
                r2.fullyUnlock()
                if (r0 == 0) goto L43
                r4.accept(r0)
                return r1
            L3c:
                r1 = move-exception
                java.util.concurrent.LinkedBlockingQueue r2 = java.util.concurrent.LinkedBlockingQueue.this
                r2.fullyUnlock()
                throw r1
            L43:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.LinkedBlockingQueue.LBQSpliterator.tryAdvance(java.util.function.Consumer):boolean");
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> action) {
            Objects.requireNonNull(action);
            if (!this.exhausted) {
                this.exhausted = true;
                Node<E> p = this.current;
                this.current = null;
                LinkedBlockingQueue.this.forEachFrom(action, p);
            }
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 4368;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return new LBQSpliterator();
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> action) {
        Objects.requireNonNull(action);
        forEachFrom(action, null);
    }

    void forEachFrom(Consumer<? super E> action, Node<E> p) {
        Object[] es = null;
        int len = 0;
        do {
            fullyLock();
            if (es == null) {
                if (p == null) {
                    try {
                        p = this.head.next;
                    } catch (Throwable th) {
                        fullyUnlock();
                        throw th;
                    }
                }
                Node<E> q = p;
                while (q != null && (q.item == null || (len = len + 1) != 64)) {
                    q = succ(q);
                }
                es = new Object[len];
            }
            int n = 0;
            while (p != null && n < len) {
                E e = p.item;
                es[n] = e;
                if (e != null) {
                    n++;
                }
                p = succ(p);
            }
            fullyUnlock();
            for (int i = 0; i < n; i++) {
                action.accept(es[i]);
            }
            if (n <= 0) {
                return;
            }
        } while (p != null);
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        return bulkRemove(filter);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.LinkedBlockingQueue$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean contains;
                contains = Collection.this.contains(obj);
                return contains;
            }
        });
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.LinkedBlockingQueue$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LinkedBlockingQueue.lambda$retainAll$1(Collection.this, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$retainAll$1(Collection c, Object e) {
        return !c.contains(e);
    }

    Node<E> findPred(Node<E> p, Node<E> ancestor) {
        if (ancestor.item == null) {
            ancestor = this.head;
        }
        while (true) {
            Node<E> q = ancestor.next;
            if (q != p) {
                ancestor = q;
            } else {
                return ancestor;
            }
        }
    }

    private boolean bulkRemove(Predicate<? super E> predicate) {
        int i = 0;
        Node<E>[] nodeArr = null;
        Node<E> node = this.head;
        Node<E> node2 = null;
        boolean z = false;
        while (true) {
            fullyLock();
            if (nodeArr == null) {
                try {
                    Node<E> node3 = this.head.next;
                    node2 = node3;
                    while (node3 != null && (node3.item == null || (i = i + 1) != 64)) {
                        node3 = succ(node3);
                    }
                    nodeArr = new Node[i];
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
            Node<E> node4 = node2;
            int i2 = 0;
            while (node4 != null && i2 < i) {
                int i3 = i2 + 1;
                try {
                    nodeArr[i2] = node4;
                    node4 = succ(node4);
                    i2 = i3;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            }
            fullyUnlock();
            long j = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                E e = nodeArr[i4].item;
                if (e != null && predicate.test(e)) {
                    j |= 1 << i4;
                }
            }
            if (j != 0) {
                fullyLock();
                for (int i5 = 0; i5 < i2; i5++) {
                    if (((1 << i5) & j) != 0) {
                        try {
                            Node<E> node5 = nodeArr[i5];
                            if (node5.item != null) {
                                node = findPred(node5, node);
                                unlink(node5, node);
                                z = true;
                            }
                        } finally {
                            fullyUnlock();
                        }
                    }
                    nodeArr[i5] = null;
                }
            }
            if (i2 <= 0 || node4 == null) {
                break;
            }
            node2 = node4;
        }
        return z;
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        fullyLock();
        try {
            s.defaultWriteObject();
            for (Node<E> p = this.head.next; p != null; p = p.next) {
                s.writeObject(p.item);
            }
            s.writeObject(null);
        } finally {
            fullyUnlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.count.set(0);
        Node<E> node = new Node<>(null);
        this.head = node;
        this.last = node;
        while (true) {
            Object readObject = s.readObject();
            if (readObject != null) {
                add(readObject);
            } else {
                return;
            }
        }
    }
}
