package java.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Predicate;
import jdk.internal.access.SharedSecrets;
import jdk.internal.util.ArraysSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class PriorityBlockingQueue<E> extends AbstractQueue<E> implements BlockingQueue<E>, Serializable {
    private static final VarHandle ALLOCATIONSPINLOCK;
    private static final int DEFAULT_INITIAL_CAPACITY = 11;
    private static final long serialVersionUID = 5595510919245408276L;
    private volatile transient int allocationSpinLock;
    private transient Comparator<? super E> comparator;
    private final ReentrantLock lock;
    private final Condition notEmpty;
    private PriorityQueue<E> q;
    private transient Object[] queue;
    private transient int size;

    public PriorityBlockingQueue() {
        this(11, null);
    }

    public PriorityBlockingQueue(int initialCapacity) {
        this(initialCapacity, null);
    }

    public PriorityBlockingQueue(int initialCapacity, Comparator<? super E> comparator) {
        this.lock = new ReentrantLock();
        this.notEmpty = this.lock.newCondition();
        if (initialCapacity < 1) {
            throw new IllegalArgumentException();
        }
        this.comparator = comparator;
        this.queue = new Object[Math.max(1, initialCapacity)];
    }

    public PriorityBlockingQueue(Collection<? extends E> c) {
        this.lock = new ReentrantLock();
        this.notEmpty = this.lock.newCondition();
        boolean heapify = true;
        boolean screen = true;
        if (c instanceof SortedSet) {
            SortedSet<? extends E> ss = (SortedSet) c;
            this.comparator = ss.comparator();
            heapify = false;
        } else if (c instanceof PriorityBlockingQueue) {
            PriorityBlockingQueue<? extends E> pq = (PriorityBlockingQueue) c;
            this.comparator = pq.comparator();
            screen = false;
            if (pq.getClass() == PriorityBlockingQueue.class) {
                heapify = false;
            }
        }
        Object[] es = c.toArray();
        int n = es.length;
        es = es.getClass() != Object[].class ? Arrays.copyOf(es, n, Object[].class) : es;
        if (screen && (n == 1 || this.comparator != null)) {
            for (Object e : es) {
                if (e == null) {
                    throw new NullPointerException();
                }
            }
        }
        this.queue = ensureNonEmpty(es);
        this.size = n;
        if (heapify) {
            heapify();
        }
    }

    private static Object[] ensureNonEmpty(Object[] es) {
        return es.length > 0 ? es : new Object[1];
    }

    private void tryGrow(Object[] array, int oldCap) {
        int growth;
        this.lock.unlock();
        Object[] newArray = null;
        if (this.allocationSpinLock == 0 && (boolean) ALLOCATIONSPINLOCK.compareAndSet(this, 0, 1)) {
            if (oldCap < 64) {
                growth = oldCap + 2;
            } else {
                growth = oldCap >> 1;
            }
            try {
                int newCap = ArraysSupport.newLength(oldCap, 1, growth);
                if (this.queue == array) {
                    newArray = new Object[newCap];
                }
            } finally {
                this.allocationSpinLock = 0;
            }
        }
        if (newArray == null) {
            Thread.yield();
        }
        this.lock.lock();
        if (newArray != null && this.queue == array) {
            this.queue = newArray;
            System.arraycopy(array, 0, newArray, 0, oldCap);
        }
    }

    private E dequeue() {
        Object[] objArr = this.queue;
        E e = (E) objArr[0];
        if (e != null) {
            int i = this.size - 1;
            this.size = i;
            Object obj = objArr[i];
            objArr[i] = null;
            if (i > 0) {
                Comparator<? super E> comparator = this.comparator;
                if (comparator == null) {
                    siftDownComparable(0, obj, objArr, i);
                } else {
                    siftDownUsingComparator(0, obj, objArr, i, comparator);
                }
            }
        }
        return e;
    }

    private static <T> void siftUpComparable(int k, T x, Object[] objArr) {
        Comparable<? super T> key = (Comparable) x;
        while (k > 0) {
            int parent = (k - 1) >>> 1;
            Object e = objArr[parent];
            if (key.compareTo(e) >= 0) {
                break;
            }
            objArr[k] = e;
            k = parent;
        }
        objArr[k] = key;
    }

    private static <T> void siftUpUsingComparator(int k, T x, Object[] es, Comparator<? super T> cmp) {
        while (k > 0) {
            int parent = (k - 1) >>> 1;
            Object e = es[parent];
            if (cmp.compare(x, e) >= 0) {
                break;
            }
            es[k] = e;
            k = parent;
        }
        es[k] = x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void siftDownComparable(int k, T x, Object[] objArr, int n) {
        Comparable<? super T> key = (Comparable) x;
        int half = n >>> 1;
        while (k < half) {
            int child = (k << 1) + 1;
            Object c = objArr[child];
            int right = child + 1;
            if (right < n && ((Comparable) c).compareTo(objArr[right]) > 0) {
                child = right;
                c = objArr[right];
            }
            if (key.compareTo(c) <= 0) {
                break;
            }
            objArr[k] = c;
            k = child;
        }
        objArr[k] = key;
    }

    private static <T> void siftDownUsingComparator(int k, T x, Object[] es, int n, Comparator<? super T> cmp) {
        int half = n >>> 1;
        while (k < half) {
            int child = (k << 1) + 1;
            Object c = es[child];
            int right = child + 1;
            if (right < n && cmp.compare(c, es[right]) > 0) {
                child = right;
                c = es[right];
            }
            if (cmp.compare(x, c) <= 0) {
                break;
            }
            es[k] = c;
            k = child;
        }
        es[k] = x;
    }

    private void heapify() {
        Object[] es = this.queue;
        int n = this.size;
        int i = (n >>> 1) - 1;
        Comparator<? super E> cmp = this.comparator;
        if (cmp == null) {
            while (i >= 0) {
                siftDownComparable(i, es[i], es, n);
                i--;
            }
        } else {
            while (i >= 0) {
                siftDownUsingComparator(i, es[i], es, n, cmp);
                i--;
            }
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean add(E e) {
        return offer(e);
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        int n;
        Object[] es;
        if (e == null) {
            throw new NullPointerException();
        }
        ReentrantLock lock = this.lock;
        lock.lock();
        while (true) {
            n = this.size;
            es = this.queue;
            int cap = es.length;
            if (n >= cap) {
                tryGrow(es, cap);
            } else {
                try {
                    break;
                } catch (Throwable th) {
                    lock.unlock();
                    throw th;
                }
            }
        }
        Comparator<? super E> cmp = this.comparator;
        if (cmp == null) {
            siftUpComparable(n, e, es);
        } else {
            siftUpUsingComparator(n, e, es, cmp);
        }
        this.size = n + 1;
        this.notEmpty.signal();
        lock.unlock();
        return true;
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e) {
        offer(e);
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E e, long timeout, TimeUnit unit) {
        return offer(e);
    }

    @Override // java.util.Queue
    public E poll() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return dequeue();
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        ReentrantLock lock = this.lock;
        lock.lockInterruptibly();
        while (true) {
            try {
                E result = dequeue();
                if (result != null) {
                    return result;
                }
                this.notEmpty.await();
            } finally {
                lock.unlock();
            }
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        E result;
        long nanos = unit.toNanos(timeout);
        ReentrantLock lock = this.lock;
        lock.lockInterruptibly();
        while (true) {
            try {
                result = dequeue();
                if (result != null || nanos <= 0) {
                    break;
                }
                nanos = this.notEmpty.awaitNanos(nanos);
            } finally {
                lock.unlock();
            }
        }
        return result;
    }

    @Override // java.util.Queue
    public E peek() {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            return (E) this.queue[0];
        } finally {
            reentrantLock.unlock();
        }
    }

    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return this.size;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return Integer.MAX_VALUE;
    }

    private int indexOf(Object o) {
        if (o != null) {
            Object[] es = this.queue;
            int n = this.size;
            for (int i = 0; i < n; i++) {
                if (o.equals(es[i])) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    private void removeAt(int i) {
        Object[] es = this.queue;
        int n = this.size - 1;
        if (n == i) {
            es[i] = null;
        } else {
            Object obj = es[n];
            es[n] = null;
            Comparator<? super E> cmp = this.comparator;
            if (cmp == null) {
                siftDownComparable(i, obj, es, n);
            } else {
                siftDownUsingComparator(i, obj, es, n, cmp);
            }
            if (es[i] == obj) {
                if (cmp == null) {
                    siftUpComparable(i, obj, es);
                } else {
                    siftUpUsingComparator(i, obj, es, cmp);
                }
            }
        }
        this.size = n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            int i = indexOf(o);
            if (i != -1) {
                removeAt(i);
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

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
    
        removeAt(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void removeEq(java.lang.Object r6) {
        /*
            r5 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r5.lock
            r0.lock()
            java.lang.Object[] r1 = r5.queue     // Catch: java.lang.Throwable -> L1c
            r2 = 0
            int r3 = r5.size     // Catch: java.lang.Throwable -> L1c
        La:
            if (r2 >= r3) goto L17
            r4 = r1[r2]     // Catch: java.lang.Throwable -> L1c
            if (r6 != r4) goto L14
            r5.removeAt(r2)     // Catch: java.lang.Throwable -> L1c
            goto L17
        L14:
            int r2 = r2 + 1
            goto La
        L17:
            r0.unlock()
            return
        L1c:
            r1 = move-exception
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.PriorityBlockingQueue.removeEq(java.lang.Object):void");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return indexOf(o) != -1;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return Helpers.collectionToString(this);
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
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            int n = Math.min(this.size, maxElements);
            for (int i = 0; i < n; i++) {
                c.add(this.queue[0]);
                dequeue();
            }
            return n;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            Object[] es = this.queue;
            int n = this.size;
            for (int i = 0; i < n; i++) {
                es[i] = null;
            }
            this.size = 0;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return Arrays.copyOf(this.queue, this.size);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int i = this.size;
            if (tArr.length < i) {
                return (T[]) Arrays.copyOf(this.queue, this.size, tArr.getClass());
            }
            System.arraycopy(this.queue, 0, tArr, 0, i);
            if (tArr.length > i) {
                tArr[i] = null;
            }
            return tArr;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new Itr(toArray());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class Itr implements Iterator<E> {
        final Object[] array;
        int cursor;
        int lastRet = -1;

        Itr(Object[] array) {
            this.array = array;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.cursor < this.array.length;
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.cursor >= this.array.length) {
                throw new NoSuchElementException();
            }
            Object[] objArr = this.array;
            int i = this.cursor;
            this.cursor = i + 1;
            this.lastRet = i;
            return (E) objArr[i];
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.lastRet < 0) {
                throw new IllegalStateException();
            }
            PriorityBlockingQueue.this.removeEq(this.array[this.lastRet]);
            this.lastRet = -1;
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> action) {
            Objects.requireNonNull(action);
            Object[] es = this.array;
            int i = this.cursor;
            if (i < es.length) {
                this.lastRet = -1;
                this.cursor = es.length;
                for (int i2 = i; i2 < es.length; i2++) {
                    action.accept(es[i2]);
                }
                this.lastRet = es.length - 1;
            }
        }
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        this.lock.lock();
        try {
            this.q = new PriorityQueue<>(Math.max(this.size, 1), this.comparator);
            this.q.addAll(this);
            s.defaultWriteObject();
        } finally {
            this.q = null;
            this.lock.unlock();
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        try {
            s.defaultReadObject();
            int sz = this.q.size();
            SharedSecrets.getJavaObjectInputStreamAccess().checkArray(s, Object[].class, sz);
            this.queue = new Object[Math.max(1, sz)];
            this.comparator = this.q.comparator();
            addAll(this.q);
        } finally {
            this.q = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class PBQSpliterator implements Spliterator<E> {
        Object[] array;
        int fence;
        int index;

        PBQSpliterator() {
        }

        PBQSpliterator(Object[] array, int index, int fence) {
            this.array = array;
            this.index = index;
            this.fence = fence;
        }

        private int getFence() {
            if (this.array == null) {
                Object[] array = PriorityBlockingQueue.this.toArray();
                this.array = array;
                this.fence = array.length;
            }
            return this.fence;
        }

        @Override // java.util.Spliterator
        public PriorityBlockingQueue<E>.PBQSpliterator trySplit() {
            int hi = getFence();
            int lo = this.index;
            int mid = (lo + hi) >>> 1;
            if (lo >= mid) {
                return null;
            }
            PriorityBlockingQueue priorityBlockingQueue = PriorityBlockingQueue.this;
            Object[] objArr = this.array;
            this.index = mid;
            return new PBQSpliterator(objArr, lo, mid);
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> action) {
            Objects.requireNonNull(action);
            int hi = getFence();
            int lo = this.index;
            Object[] es = this.array;
            this.index = hi;
            for (int i = lo; i < hi; i++) {
                action.accept(es[i]);
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super E> action) {
            Objects.requireNonNull(action);
            if (getFence() > this.index && this.index >= 0) {
                Object[] objArr = this.array;
                int i = this.index;
                this.index = i + 1;
                action.accept(objArr[i]);
                return true;
            }
            return false;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return getFence() - this.index;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 16704;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return new PBQSpliterator();
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        return bulkRemove(filter);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.PriorityBlockingQueue$$ExternalSyntheticLambda1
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
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.PriorityBlockingQueue$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PriorityBlockingQueue.lambda$retainAll$1(Collection.this, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$retainAll$1(Collection c, Object e) {
        return !c.contains(e);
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

    private boolean bulkRemove(Predicate<? super E> filter) {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            Object[] es = this.queue;
            int end = this.size;
            int i = 0;
            while (i < end && !filter.test(es[i])) {
                i++;
            }
            if (i >= end) {
                return false;
            }
            int beg = i;
            long[] deathRow = nBits(end - beg);
            deathRow[0] = 1;
            for (int i2 = beg + 1; i2 < end; i2++) {
                if (filter.test(es[i2])) {
                    setBit(deathRow, i2 - beg);
                }
            }
            int w = beg;
            for (int i3 = beg; i3 < end; i3++) {
                if (isClear(deathRow, i3 - beg)) {
                    es[w] = es[i3];
                    w++;
                }
            }
            this.size = w;
            for (int i4 = w; i4 < end; i4++) {
                es[i4] = null;
            }
            heapify();
            lock.unlock();
            return true;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> action) {
        Objects.requireNonNull(action);
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            Object[] es = this.queue;
            int n = this.size;
            for (int i = 0; i < n; i++) {
                action.accept(es[i]);
            }
        } finally {
            lock.unlock();
        }
    }

    static {
        try {
            MethodHandles.Lookup l = MethodHandles.lookup();
            ALLOCATIONSPINLOCK = l.findVarHandle(PriorityBlockingQueue.class, "allocationSpinLock", Integer.TYPE);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
