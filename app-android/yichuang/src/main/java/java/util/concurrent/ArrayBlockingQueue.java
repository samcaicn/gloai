package java.util.concurrent;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ArrayBlockingQueue<E> extends AbstractQueue<E> implements BlockingQueue<E>, Serializable {
    private static final long serialVersionUID = -817911632652898426L;
    int count;
    final Object[] items;
    transient ArrayBlockingQueue<E>.Itrs itrs;
    final ReentrantLock lock;
    private final Condition notEmpty;
    private final Condition notFull;
    int putIndex;
    int takeIndex;

    static final int inc(int i, int modulus) {
        int i2 = i + 1;
        if (i2 >= modulus) {
            return 0;
        }
        return i2;
    }

    static final int dec(int i, int modulus) {
        int i2 = i - 1;
        if (i2 < 0) {
            int i3 = modulus - 1;
            return i3;
        }
        return i2;
    }

    final E itemAt(int i) {
        return (E) this.items[i];
    }

    static <E> E itemAt(Object[] objArr, int i) {
        return (E) objArr[i];
    }

    private void enqueue(E e) {
        Object[] items = this.items;
        items[this.putIndex] = e;
        int i = this.putIndex + 1;
        this.putIndex = i;
        if (i == items.length) {
            this.putIndex = 0;
        }
        this.count++;
        this.notEmpty.signal();
    }

    private E dequeue() {
        Object[] objArr = this.items;
        E e = (E) objArr[this.takeIndex];
        objArr[this.takeIndex] = null;
        int i = this.takeIndex + 1;
        this.takeIndex = i;
        if (i == objArr.length) {
            this.takeIndex = 0;
        }
        this.count--;
        if (this.itrs != null) {
            this.itrs.elementDequeued();
        }
        this.notFull.signal();
        return e;
    }

    void removeAt(int removeIndex) {
        int pred;
        Object[] items = this.items;
        if (removeIndex == this.takeIndex) {
            items[this.takeIndex] = null;
            int i = this.takeIndex + 1;
            this.takeIndex = i;
            if (i == items.length) {
                this.takeIndex = 0;
            }
            this.count--;
            if (this.itrs != null) {
                this.itrs.elementDequeued();
            }
        } else {
            int i2 = removeIndex;
            int putIndex = this.putIndex;
            while (true) {
                pred = i2;
                i2++;
                if (i2 == items.length) {
                    i2 = 0;
                }
                if (i2 == putIndex) {
                    break;
                } else {
                    items[pred] = items[i2];
                }
            }
            items[pred] = null;
            this.putIndex = pred;
            int i3 = this.count;
            this.count = i3 - 1;
            if (this.itrs != null) {
                this.itrs.removedAt(removeIndex);
            }
        }
        this.notFull.signal();
    }

    public ArrayBlockingQueue(int capacity) {
        this(capacity, false);
    }

    public ArrayBlockingQueue(int capacity, boolean fair) {
        if (capacity <= 0) {
            throw new IllegalArgumentException();
        }
        this.items = new Object[capacity];
        this.lock = new ReentrantLock(fair);
        this.notEmpty = this.lock.newCondition();
        this.notFull = this.lock.newCondition();
    }

    public ArrayBlockingQueue(int capacity, boolean fair, Collection<? extends E> c) {
        this(capacity, fair);
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            Object[] items = this.items;
            int i = 0;
            try {
                for (E e : c) {
                    int i2 = i + 1;
                    try {
                        items[i] = Objects.requireNonNull(e);
                        i = i2;
                    } catch (ArrayIndexOutOfBoundsException e2) {
                        throw new IllegalArgumentException();
                    }
                }
                this.count = i;
                this.putIndex = i == capacity ? 0 : i;
            } catch (ArrayIndexOutOfBoundsException e3) {
            }
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean add(E e) {
        return super.add(e);
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        Objects.requireNonNull(e);
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            if (this.count != this.items.length) {
                enqueue(e);
                lock.unlock();
                return true;
            }
            lock.unlock();
            return false;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e) throws InterruptedException {
        Objects.requireNonNull(e);
        ReentrantLock lock = this.lock;
        lock.lockInterruptibly();
        while (this.count == this.items.length) {
            try {
                this.notFull.await();
            } finally {
                lock.unlock();
            }
        }
        enqueue(e);
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E e, long timeout, TimeUnit unit) throws InterruptedException {
        Objects.requireNonNull(e);
        long nanos = unit.toNanos(timeout);
        ReentrantLock lock = this.lock;
        lock.lockInterruptibly();
        while (this.count == this.items.length) {
            try {
                if (nanos > 0) {
                    nanos = this.notFull.awaitNanos(nanos);
                } else {
                    lock.unlock();
                    return false;
                }
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        }
        enqueue(e);
        lock.unlock();
        return true;
    }

    @Override // java.util.Queue
    public E poll() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return this.count == 0 ? null : dequeue();
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        ReentrantLock lock = this.lock;
        lock.lockInterruptibly();
        while (this.count == 0) {
            try {
                this.notEmpty.await();
            } finally {
                lock.unlock();
            }
        }
        return dequeue();
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(timeout);
        ReentrantLock lock = this.lock;
        lock.lockInterruptibly();
        while (this.count == 0) {
            try {
                if (nanos > 0) {
                    nanos = this.notEmpty.awaitNanos(nanos);
                } else {
                    lock.unlock();
                    return null;
                }
            } finally {
                lock.unlock();
            }
        }
        return dequeue();
    }

    @Override // java.util.Queue
    public E peek() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return itemAt(this.takeIndex);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return this.count;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return this.items.length - this.count;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        if (o == null) {
            return false;
        }
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            if (this.count > 0) {
                Object[] items = this.items;
                int i = this.takeIndex;
                int end = this.putIndex;
                int to = i < end ? end : items.length;
                while (true) {
                    if (i < to) {
                        if (!o.equals(items[i])) {
                            i++;
                        } else {
                            removeAt(i);
                            lock.unlock();
                            return true;
                        }
                    } else {
                        if (to == end) {
                            break;
                        }
                        i = 0;
                        to = end;
                    }
                }
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (o == null) {
            return false;
        }
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            if (this.count > 0) {
                Object[] items = this.items;
                int i = this.takeIndex;
                int end = this.putIndex;
                int to = i < end ? end : items.length;
                while (true) {
                    if (i < to) {
                        if (!o.equals(items[i])) {
                            i++;
                        } else {
                            lock.unlock();
                            return true;
                        }
                    } else {
                        if (to == end) {
                            break;
                        }
                        i = 0;
                        to = end;
                    }
                }
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            Object[] items = this.items;
            int end = this.takeIndex + this.count;
            Object[] a = Arrays.copyOfRange(items, this.takeIndex, end);
            if (end != this.putIndex) {
                System.arraycopy(items, 0, a, items.length - this.takeIndex, this.putIndex);
            }
            return a;
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Object[]] */
    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] a) {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            Object[] items = this.items;
            int count = this.count;
            int firstLeg = Math.min(items.length - this.takeIndex, count);
            if (a.length < count) {
                a = Arrays.copyOfRange(items, this.takeIndex, this.takeIndex + count, a.getClass());
            } else {
                System.arraycopy(items, this.takeIndex, a, 0, firstLeg);
                if (a.length > count) {
                    a[count] = null;
                }
            }
            if (firstLeg < count) {
                System.arraycopy(items, 0, a, firstLeg, this.putIndex);
            }
            return a;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return Helpers.collectionToString(this);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            int i = this.count;
            if (i > 0) {
                circularClear(this.items, this.takeIndex, this.putIndex);
                this.takeIndex = this.putIndex;
                this.count = 0;
                if (this.itrs != null) {
                    this.itrs.queueIsEmpty();
                }
                for (int k = i; k > 0; k--) {
                    if (!lock.hasWaiters(this.notFull)) {
                        break;
                    }
                    this.notFull.signal();
                }
            }
        } finally {
            lock.unlock();
        }
    }

    private static void circularClear(Object[] items, int i, int end) {
        int to = i < end ? end : items.length;
        while (true) {
            if (i < to) {
                items[i] = null;
                i++;
            } else if (to != end) {
                i = 0;
                to = end;
            } else {
                return;
            }
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c) {
        return drainTo(c, Integer.MAX_VALUE);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c, int maxElements) {
        Objects.requireNonNull(c);
        if (c == this) {
            throw new IllegalArgumentException();
        }
        if (maxElements <= 0) {
            return 0;
        }
        Object[] items = this.items;
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            int n = Math.min(maxElements, this.count);
            int take = this.takeIndex;
            int i = 0;
            while (i < n) {
                try {
                    c.add(items[take]);
                    items[take] = null;
                    take++;
                    if (take == items.length) {
                        take = 0;
                    }
                    i++;
                } catch (Throwable th) {
                    if (i > 0) {
                        this.count -= i;
                        this.takeIndex = take;
                        if (this.itrs != null) {
                            if (this.count == 0) {
                                this.itrs.queueIsEmpty();
                            } else if (i > take) {
                                this.itrs.takeIndexWrapped();
                            }
                        }
                        while (i > 0 && lock.hasWaiters(this.notFull)) {
                            this.notFull.signal();
                            i--;
                        }
                    }
                    throw th;
                }
            }
            if (i > 0) {
                this.count -= i;
                this.takeIndex = take;
                if (this.itrs != null) {
                    if (this.count == 0) {
                        this.itrs.queueIsEmpty();
                    } else if (i > take) {
                        this.itrs.takeIndexWrapped();
                    }
                }
                while (i > 0 && lock.hasWaiters(this.notFull)) {
                    this.notFull.signal();
                    i--;
                }
            }
            return n;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new Itr();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class Itrs {
        private static final int LONG_SWEEP_PROBES = 16;
        private static final int SHORT_SWEEP_PROBES = 4;
        int cycles;
        private ArrayBlockingQueue<E>.Itrs.Node head;
        private ArrayBlockingQueue<E>.Itrs.Node sweeper;

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public class Node extends WeakReference<ArrayBlockingQueue<E>.Itr> {
            ArrayBlockingQueue<E>.Itrs.Node next;

            Node(ArrayBlockingQueue<E>.Itr iterator, ArrayBlockingQueue<E>.Itrs.Node next) {
                super(iterator);
                this.next = next;
            }
        }

        Itrs(ArrayBlockingQueue<E>.Itr initial) {
            register(initial);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
        
            if (r3 != null) goto L31;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            r5 = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
        
            r9.sweeper = r5;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        void doSomeSweeping(boolean r10) {
            /*
                r9 = this;
                if (r10 == 0) goto L5
                r0 = 16
                goto L6
            L5:
                r0 = 4
            L6:
                java.util.concurrent.ArrayBlockingQueue<E>$Itrs$Node r1 = r9.sweeper
                if (r1 != 0) goto Lf
                r2 = 0
                java.util.concurrent.ArrayBlockingQueue<E>$Itrs$Node r3 = r9.head
                r4 = 1
                goto L13
            Lf:
                r2 = r1
                java.util.concurrent.ArrayBlockingQueue<E>$Itrs$Node r3 = r2.next
                r4 = 0
            L13:
                r5 = 0
                if (r0 <= 0) goto L4a
                if (r3 != 0) goto L1f
                if (r4 == 0) goto L1b
                goto L4a
            L1b:
                r2 = 0
                java.util.concurrent.ArrayBlockingQueue<E>$Itrs$Node r3 = r9.head
                r4 = 1
            L1f:
                java.lang.Object r6 = r3.get()
                java.util.concurrent.ArrayBlockingQueue$Itr r6 = (java.util.concurrent.ArrayBlockingQueue.Itr) r6
                java.util.concurrent.ArrayBlockingQueue<E>$Itrs$Node r7 = r3.next
                if (r6 == 0) goto L32
                boolean r8 = r6.isDetached()
                if (r8 == 0) goto L30
                goto L32
            L30:
                r2 = r3
                goto L46
            L32:
                r0 = 16
                r3.clear()
                r3.next = r5
                if (r2 != 0) goto L44
                r9.head = r7
                if (r7 != 0) goto L46
                java.util.concurrent.ArrayBlockingQueue r8 = java.util.concurrent.ArrayBlockingQueue.this
                r8.itrs = r5
                return
            L44:
                r2.next = r7
            L46:
                r3 = r7
                int r0 = r0 + (-1)
                goto L13
            L4a:
                if (r3 != 0) goto L4d
                goto L4e
            L4d:
                r5 = r2
            L4e:
                r9.sweeper = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ArrayBlockingQueue.Itrs.doSomeSweeping(boolean):void");
        }

        void register(ArrayBlockingQueue<E>.Itr itr) {
            this.head = new Node(itr, this.head);
        }

        void takeIndexWrapped() {
            this.cycles++;
            ArrayBlockingQueue<E>.Itrs.Node o = null;
            ArrayBlockingQueue<E>.Itrs.Node p = this.head;
            while (p != null) {
                ArrayBlockingQueue<E>.Itr it = p.get();
                ArrayBlockingQueue<E>.Itrs.Node next = p.next;
                if (it == null || it.takeIndexWrapped()) {
                    p.clear();
                    p.next = null;
                    if (o == null) {
                        this.head = next;
                    } else {
                        o.next = next;
                    }
                } else {
                    o = p;
                }
                p = next;
            }
            ArrayBlockingQueue<E>.Itrs.Node o2 = this.head;
            if (o2 == null) {
                ArrayBlockingQueue.this.itrs = null;
            }
        }

        void removedAt(int removedIndex) {
            ArrayBlockingQueue<E>.Itrs.Node o = null;
            ArrayBlockingQueue<E>.Itrs.Node p = this.head;
            while (p != null) {
                ArrayBlockingQueue<E>.Itr it = p.get();
                ArrayBlockingQueue<E>.Itrs.Node next = p.next;
                if (it == null || it.removedAt(removedIndex)) {
                    p.clear();
                    p.next = null;
                    if (o == null) {
                        this.head = next;
                    } else {
                        o.next = next;
                    }
                } else {
                    o = p;
                }
                p = next;
            }
            ArrayBlockingQueue<E>.Itrs.Node o2 = this.head;
            if (o2 == null) {
                ArrayBlockingQueue.this.itrs = null;
            }
        }

        void queueIsEmpty() {
            for (ArrayBlockingQueue<E>.Itrs.Node p = this.head; p != null; p = p.next) {
                ArrayBlockingQueue<E>.Itr it = p.get();
                if (it != null) {
                    p.clear();
                    it.shutdown();
                }
            }
            this.head = null;
            ArrayBlockingQueue.this.itrs = null;
        }

        void elementDequeued() {
            if (ArrayBlockingQueue.this.count == 0) {
                queueIsEmpty();
            } else if (ArrayBlockingQueue.this.takeIndex == 0) {
                takeIndexWrapped();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class Itr implements Iterator<E> {
        private static final int DETACHED = -3;
        private static final int NONE = -1;
        private static final int REMOVED = -2;
        private int cursor;
        private E lastItem;
        private int lastRet = -1;
        private int nextIndex;
        private E nextItem;
        private int prevCycles;
        private int prevTakeIndex;

        Itr() {
            ReentrantLock reentrantLock = ArrayBlockingQueue.this.lock;
            reentrantLock.lock();
            try {
                if (ArrayBlockingQueue.this.count == 0) {
                    this.cursor = -1;
                    this.nextIndex = -1;
                    this.prevTakeIndex = -3;
                } else {
                    int i = ArrayBlockingQueue.this.takeIndex;
                    this.prevTakeIndex = i;
                    this.nextIndex = i;
                    this.nextItem = (E) ArrayBlockingQueue.this.itemAt(i);
                    this.cursor = incCursor(i);
                    if (ArrayBlockingQueue.this.itrs == null) {
                        ArrayBlockingQueue.this.itrs = new Itrs(this);
                    } else {
                        ArrayBlockingQueue.this.itrs.register(this);
                        ArrayBlockingQueue.this.itrs.doSomeSweeping(false);
                    }
                    this.prevCycles = ArrayBlockingQueue.this.itrs.cycles;
                }
            } finally {
                reentrantLock.unlock();
            }
        }

        boolean isDetached() {
            return this.prevTakeIndex < 0;
        }

        private int incCursor(int index) {
            int index2 = index + 1;
            if (index2 == ArrayBlockingQueue.this.items.length) {
                index2 = 0;
            }
            if (index2 == ArrayBlockingQueue.this.putIndex) {
                return -1;
            }
            return index2;
        }

        private boolean invalidated(int index, int prevTakeIndex, long dequeues, int length) {
            if (index < 0) {
                return false;
            }
            int distance = index - prevTakeIndex;
            if (distance < 0) {
                distance += length;
            }
            return dequeues > ((long) distance);
        }

        private void incorporateDequeues() {
            int cycles = ArrayBlockingQueue.this.itrs.cycles;
            int takeIndex = ArrayBlockingQueue.this.takeIndex;
            int prevCycles = this.prevCycles;
            int prevTakeIndex = this.prevTakeIndex;
            if (cycles != prevCycles || takeIndex != prevTakeIndex) {
                int len = ArrayBlockingQueue.this.items.length;
                long dequeues = ((cycles - prevCycles) * len) + (takeIndex - prevTakeIndex);
                if (invalidated(this.lastRet, prevTakeIndex, dequeues, len)) {
                    this.lastRet = -2;
                }
                if (invalidated(this.nextIndex, prevTakeIndex, dequeues, len)) {
                    this.nextIndex = -2;
                }
                if (invalidated(this.cursor, prevTakeIndex, dequeues, len)) {
                    this.cursor = takeIndex;
                }
                if (this.cursor < 0 && this.nextIndex < 0 && this.lastRet < 0) {
                    detach();
                } else {
                    this.prevCycles = cycles;
                    this.prevTakeIndex = takeIndex;
                }
            }
        }

        private void detach() {
            if (this.prevTakeIndex >= 0) {
                this.prevTakeIndex = -3;
                ArrayBlockingQueue.this.itrs.doSomeSweeping(true);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextItem != null) {
                return true;
            }
            noNext();
            return false;
        }

        private void noNext() {
            ReentrantLock reentrantLock = ArrayBlockingQueue.this.lock;
            reentrantLock.lock();
            try {
                if (!isDetached()) {
                    incorporateDequeues();
                    if (this.lastRet >= 0) {
                        this.lastItem = (E) ArrayBlockingQueue.this.itemAt(this.lastRet);
                        detach();
                    }
                }
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // java.util.Iterator
        public E next() {
            E e = this.nextItem;
            if (e == null) {
                throw new NoSuchElementException();
            }
            ReentrantLock reentrantLock = ArrayBlockingQueue.this.lock;
            reentrantLock.lock();
            try {
                if (!isDetached()) {
                    incorporateDequeues();
                }
                this.lastRet = this.nextIndex;
                int i = this.cursor;
                if (i >= 0) {
                    ArrayBlockingQueue arrayBlockingQueue = ArrayBlockingQueue.this;
                    this.nextIndex = i;
                    this.nextItem = (E) arrayBlockingQueue.itemAt(i);
                    this.cursor = incCursor(i);
                } else {
                    this.nextIndex = -1;
                    this.nextItem = null;
                    if (this.lastRet == -2) {
                        detach();
                    }
                }
                return e;
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            ReentrantLock reentrantLock = ArrayBlockingQueue.this.lock;
            reentrantLock.lock();
            try {
                E e = this.nextItem;
                if (e == null) {
                    return;
                }
                if (!isDetached()) {
                    incorporateDequeues();
                }
                consumer.accept(e);
                if (!isDetached() && this.cursor >= 0) {
                    Object[] objArr = ArrayBlockingQueue.this.items;
                    int i = this.cursor;
                    int i2 = ArrayBlockingQueue.this.putIndex;
                    int length = i < i2 ? i2 : objArr.length;
                    while (true) {
                        if (i < length) {
                            consumer.accept((Object) ArrayBlockingQueue.itemAt(objArr, i));
                            i++;
                        } else {
                            if (length == i2) {
                                return;
                            }
                            i = 0;
                            length = i2;
                        }
                    }
                }
            } finally {
                this.lastRet = -1;
                this.nextIndex = -1;
                this.cursor = -1;
                this.lastItem = null;
                this.nextItem = null;
                detach();
                reentrantLock.unlock();
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            ReentrantLock lock = ArrayBlockingQueue.this.lock;
            lock.lock();
            try {
                if (!isDetached()) {
                    incorporateDequeues();
                }
                int lastRet = this.lastRet;
                this.lastRet = -1;
                if (lastRet >= 0) {
                    if (!isDetached()) {
                        ArrayBlockingQueue.this.removeAt(lastRet);
                    } else {
                        E lastItem = this.lastItem;
                        this.lastItem = null;
                        if (ArrayBlockingQueue.this.itemAt(lastRet) == lastItem) {
                            ArrayBlockingQueue.this.removeAt(lastRet);
                        }
                    }
                } else if (lastRet == -1) {
                    throw new IllegalStateException();
                }
                if (this.cursor < 0 && this.nextIndex < 0) {
                    detach();
                }
            } finally {
                lock.unlock();
            }
        }

        void shutdown() {
            this.cursor = -1;
            if (this.nextIndex >= 0) {
                this.nextIndex = -2;
            }
            if (this.lastRet >= 0) {
                this.lastRet = -2;
                this.lastItem = null;
            }
            this.prevTakeIndex = -3;
        }

        private int distance(int index, int prevTakeIndex, int length) {
            int distance = index - prevTakeIndex;
            if (distance < 0) {
                return distance + length;
            }
            return distance;
        }

        boolean removedAt(int removedIndex) {
            if (isDetached()) {
                return true;
            }
            int takeIndex = ArrayBlockingQueue.this.takeIndex;
            int prevTakeIndex = this.prevTakeIndex;
            int len = ArrayBlockingQueue.this.items.length;
            int removedDistance = (((ArrayBlockingQueue.this.itrs.cycles - this.prevCycles) + (removedIndex < takeIndex ? 1 : 0)) * len) + (removedIndex - prevTakeIndex);
            int cursor = this.cursor;
            if (cursor >= 0) {
                int x = distance(cursor, prevTakeIndex, len);
                if (x == removedDistance) {
                    if (cursor == ArrayBlockingQueue.this.putIndex) {
                        cursor = -1;
                        this.cursor = -1;
                    }
                } else if (x > removedDistance) {
                    int dec = ArrayBlockingQueue.dec(cursor, len);
                    cursor = dec;
                    this.cursor = dec;
                }
            }
            int lastRet = this.lastRet;
            if (lastRet >= 0) {
                int x2 = distance(lastRet, prevTakeIndex, len);
                if (x2 == removedDistance) {
                    lastRet = -2;
                    this.lastRet = -2;
                } else if (x2 > removedDistance) {
                    int dec2 = ArrayBlockingQueue.dec(lastRet, len);
                    lastRet = dec2;
                    this.lastRet = dec2;
                }
            }
            int nextIndex = this.nextIndex;
            if (nextIndex >= 0) {
                int x3 = distance(nextIndex, prevTakeIndex, len);
                if (x3 == removedDistance) {
                    nextIndex = -2;
                    this.nextIndex = -2;
                } else if (x3 > removedDistance) {
                    int dec3 = ArrayBlockingQueue.dec(nextIndex, len);
                    nextIndex = dec3;
                    this.nextIndex = dec3;
                }
            }
            if (cursor >= 0 || nextIndex >= 0 || lastRet >= 0) {
                return false;
            }
            this.prevTakeIndex = -3;
            return true;
        }

        boolean takeIndexWrapped() {
            if (isDetached()) {
                return true;
            }
            if (ArrayBlockingQueue.this.itrs.cycles - this.prevCycles > 1) {
                shutdown();
                return true;
            }
            return false;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, 4368);
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> consumer) {
        Objects.requireNonNull(consumer);
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.count > 0) {
                Object[] objArr = this.items;
                int i = this.takeIndex;
                int i2 = this.putIndex;
                int length = i < i2 ? i2 : objArr.length;
                while (true) {
                    if (i < length) {
                        consumer.accept((Object) itemAt(objArr, i));
                        i++;
                    } else {
                        if (length == i2) {
                            break;
                        }
                        i = 0;
                        length = i2;
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        return bulkRemove(filter);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.ArrayBlockingQueue$$ExternalSyntheticLambda1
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
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.ArrayBlockingQueue$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ArrayBlockingQueue.lambda$retainAll$1(Collection.this, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$retainAll$1(Collection c, Object e) {
        return !c.contains(e);
    }

    private boolean bulkRemove(Predicate<? super E> predicate) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (this.itrs != null) {
                reentrantLock.unlock();
                return super.removeIf(predicate);
            }
            if (this.count > 0) {
                Object[] objArr = this.items;
                int i = this.takeIndex;
                int i2 = this.putIndex;
                int length = i < i2 ? i2 : objArr.length;
                while (true) {
                    if (i < length) {
                        if (predicate.test((Object) itemAt(objArr, i))) {
                            return bulkRemoveModified(predicate, i);
                        }
                        i++;
                    } else {
                        if (length == i2) {
                            break;
                        }
                        i = 0;
                        length = i2;
                    }
                }
            }
            reentrantLock.unlock();
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    private static long[] nBits(int n) {
        return new long[((n - 1) >> 6) + 1];
    }

    private static void setBit(long[] bits, int i) {
        int i2 = i >> 6;
        bits[i2] = bits[i2] | (1 << i);
    }

    private static boolean isClear(long[] bits, int i) {
        return (bits[i >> 6] & (1 << i)) == 0;
    }

    private int distanceNonEmpty(int i, int j) {
        int j2 = j - i;
        return j2 <= 0 ? j2 + this.items.length : j2;
    }

    private boolean bulkRemoveModified(Predicate<? super E> predicate, int i) {
        Object[] objArr = this.items;
        int length = this.items.length;
        int i2 = this.putIndex;
        long[] nBits = nBits(distanceNonEmpty(i, this.putIndex));
        nBits[0] = 1;
        int i3 = i + 1;
        int length2 = i3 <= i2 ? i2 : objArr.length;
        int i4 = i;
        while (true) {
            if (i3 < length2) {
                if (predicate.test((Object) itemAt(objArr, i3))) {
                    setBit(nBits, i3 - i4);
                }
                i3++;
            } else {
                if (length2 == i2) {
                    break;
                }
                i3 = 0;
                length2 = i2;
                i4 -= length;
            }
        }
        int i5 = i;
        int i6 = i + 1;
        int length3 = i6 <= i2 ? i2 : objArr.length;
        int i7 = i;
        while (true) {
            if (i6 < length3) {
                if (isClear(nBits, i6 - i7)) {
                    objArr[i5] = objArr[i6];
                    i5++;
                }
                i6++;
            } else {
                if (length3 == i2) {
                    break;
                }
                i6 = 0;
                length3 = i2;
                i7 -= length;
                while (i6 < length3 && i5 < length) {
                    if (isClear(nBits, i6 - i7)) {
                        objArr[i5] = objArr[i6];
                        i5++;
                    }
                    i6++;
                }
                if (i6 < length3) {
                    i5 = 0;
                } else if (i5 == length) {
                    i5 = 0;
                }
            }
        }
        this.count -= distanceNonEmpty(i5, i2);
        this.putIndex = i5;
        circularClear(objArr, i5, i2);
        return true;
    }

    void checkInvariants() {
        if (!invariantsSatisfied()) {
            String detail = String.format("takeIndex=%d putIndex=%d count=%d capacity=%d items=%s", Integer.valueOf(this.takeIndex), Integer.valueOf(this.putIndex), Integer.valueOf(this.count), Integer.valueOf(this.items.length), Arrays.toString(this.items));
            System.err.println(detail);
            throw new AssertionError((Object) detail);
        }
    }

    private boolean invariantsSatisfied() {
        int capacity = this.items.length;
        return capacity > 0 && this.items.getClass() == Object[].class && ((this.takeIndex | this.putIndex) | this.count) >= 0 && this.takeIndex < capacity && this.putIndex < capacity && this.count <= capacity && ((this.putIndex - this.takeIndex) - this.count) % capacity == 0 && (this.count == 0 || this.items[this.takeIndex] != null) && ((this.count == capacity || this.items[this.putIndex] == null) && (this.count == 0 || this.items[dec(this.putIndex, capacity)] != null));
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        if (!invariantsSatisfied()) {
            throw new InvalidObjectException("invariants violated");
        }
    }
}
