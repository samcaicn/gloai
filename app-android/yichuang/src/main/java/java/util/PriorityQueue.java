package java.util;

import android.compat.Compatibility;
import dalvik.system.VMRuntime;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.function.Consumer;
import java.util.function.Predicate;
import jdk.internal.access.SharedSecrets;
import jdk.internal.util.ArraysSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class PriorityQueue<E> extends AbstractQueue<E> implements Serializable {
    private static final int DEFAULT_INITIAL_CAPACITY = 11;
    public static final long PRIORITY_QUEUE_OFFER_NON_COMPARABLE_ONE_ELEMENT = 289878283;
    private static final long serialVersionUID = -7720805057305804111L;
    private final Comparator<? super E> comparator;
    transient int modCount;
    transient Object[] queue;
    int size;

    public PriorityQueue() {
        this(11, null);
    }

    public PriorityQueue(int initialCapacity) {
        this(initialCapacity, null);
    }

    public PriorityQueue(Comparator<? super E> comparator) {
        this(11, comparator);
    }

    public PriorityQueue(int initialCapacity, Comparator<? super E> comparator) {
        if (initialCapacity < 1) {
            throw new IllegalArgumentException();
        }
        this.queue = new Object[initialCapacity];
        this.comparator = comparator;
    }

    public PriorityQueue(Collection<? extends E> c) {
        if (c instanceof SortedSet) {
            SortedSet<? extends E> ss = (SortedSet) c;
            this.comparator = ss.comparator();
            initElementsFromCollection(ss);
        } else if (c instanceof PriorityQueue) {
            PriorityQueue<? extends E> pq = (PriorityQueue) c;
            this.comparator = pq.comparator();
            initFromPriorityQueue(pq);
        } else {
            this.comparator = null;
            initFromCollection(c);
        }
    }

    public PriorityQueue(PriorityQueue<? extends E> priorityQueue) {
        this.comparator = priorityQueue.comparator();
        initFromPriorityQueue(priorityQueue);
    }

    public PriorityQueue(SortedSet<? extends E> sortedSet) {
        this.comparator = sortedSet.comparator();
        initElementsFromCollection(sortedSet);
    }

    private static Object[] ensureNonEmpty(Object[] es) {
        return es.length > 0 ? es : new Object[1];
    }

    private void initFromPriorityQueue(PriorityQueue<? extends E> c) {
        if (c.getClass() == PriorityQueue.class) {
            this.queue = ensureNonEmpty(c.toArray());
            this.size = c.size();
        } else {
            initFromCollection(c);
        }
    }

    private void initElementsFromCollection(Collection<? extends E> c) {
        Object[] es = c.toArray();
        int len = es.length;
        if (c.getClass() != ArrayList.class) {
            es = Arrays.copyOf(es, len, Object[].class);
        }
        if (len == 1 || this.comparator != null) {
            for (Object e : es) {
                if (e == null) {
                    throw new NullPointerException();
                }
            }
        }
        this.queue = ensureNonEmpty(es);
        this.size = len;
    }

    private void initFromCollection(Collection<? extends E> c) {
        initElementsFromCollection(c);
        heapify();
    }

    private void grow(int minCapacity) {
        int oldCapacity = this.queue.length;
        int newCapacity = ArraysSupport.newLength(oldCapacity, minCapacity - oldCapacity, oldCapacity < 64 ? oldCapacity + 2 : oldCapacity >> 1);
        this.queue = Arrays.copyOf(this.queue, newCapacity);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean add(E e) {
        return offer(e);
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        if (e == null) {
            throw new NullPointerException();
        }
        this.modCount++;
        int i = this.size;
        if (i >= this.queue.length) {
            grow(i + 1);
        }
        if (i == 0) {
            boolean usePreAndroidUBehavior = VMRuntime.getSdkVersion() < 34 || !Compatibility.isChangeEnabled(PRIORITY_QUEUE_OFFER_NON_COMPARABLE_ONE_ELEMENT);
            if (usePreAndroidUBehavior) {
                this.queue[0] = e;
            } else {
                siftUp(i, e);
            }
        } else {
            siftUp(i, e);
        }
        this.size = i + 1;
        return true;
    }

    @Override // java.util.Queue
    public E peek() {
        return (E) this.queue[0];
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        int i = indexOf(o);
        if (i == -1) {
            return false;
        }
        removeAt(i);
        return true;
    }

    void removeEq(Object o) {
        Object[] es = this.queue;
        int n = this.size;
        for (int i = 0; i < n; i++) {
            if (o == es[i]) {
                removeAt(i);
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return Arrays.copyOf(this.queue, this.size);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        int i = this.size;
        if (tArr.length < i) {
            return (T[]) Arrays.copyOf(this.queue, i, tArr.getClass());
        }
        System.arraycopy(this.queue, 0, tArr, 0, i);
        if (tArr.length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new Itr();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private final class Itr implements Iterator<E> {
        private int cursor;
        private int expectedModCount;
        private ArrayDeque<E> forgetMeNot;
        private int lastRet = -1;
        private E lastRetElt;

        Itr() {
            this.expectedModCount = PriorityQueue.this.modCount;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.cursor < PriorityQueue.this.size || !(this.forgetMeNot == null || this.forgetMeNot.isEmpty());
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.expectedModCount != PriorityQueue.this.modCount) {
                throw new ConcurrentModificationException();
            }
            if (this.cursor < PriorityQueue.this.size) {
                Object[] objArr = PriorityQueue.this.queue;
                int i = this.cursor;
                this.cursor = i + 1;
                this.lastRet = i;
                return (E) objArr[i];
            }
            if (this.forgetMeNot != null) {
                this.lastRet = -1;
                this.lastRetElt = this.forgetMeNot.poll();
                if (this.lastRetElt != null) {
                    return this.lastRetElt;
                }
            }
            throw new NoSuchElementException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Iterator
        public void remove() {
            if (this.expectedModCount != PriorityQueue.this.modCount) {
                throw new ConcurrentModificationException();
            }
            if (this.lastRet != -1) {
                Object removeAt = PriorityQueue.this.removeAt(this.lastRet);
                this.lastRet = -1;
                if (removeAt == null) {
                    this.cursor--;
                } else {
                    if (this.forgetMeNot == null) {
                        this.forgetMeNot = new ArrayDeque<>();
                    }
                    this.forgetMeNot.add(removeAt);
                }
            } else if (this.lastRetElt != null) {
                PriorityQueue.this.removeEq(this.lastRetElt);
                this.lastRetElt = null;
            } else {
                throw new IllegalStateException();
            }
            this.expectedModCount = PriorityQueue.this.modCount;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.modCount++;
        Object[] es = this.queue;
        int n = this.size;
        for (int i = 0; i < n; i++) {
            es[i] = null;
        }
        this.size = 0;
    }

    @Override // java.util.Queue
    public E poll() {
        Object[] objArr = this.queue;
        E e = (E) objArr[0];
        if (e != null) {
            this.modCount++;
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

    E removeAt(int i) {
        Object[] objArr = this.queue;
        this.modCount++;
        int i2 = this.size - 1;
        this.size = i2;
        if (i2 == i) {
            objArr[i] = null;
        } else {
            E e = (E) objArr[i2];
            objArr[i2] = null;
            siftDown(i, e);
            if (objArr[i] == e) {
                siftUp(i, e);
                if (objArr[i] != e) {
                    return e;
                }
            }
        }
        return null;
    }

    private void siftUp(int k, E x) {
        if (this.comparator != null) {
            siftUpUsingComparator(k, x, this.queue, this.comparator);
        } else {
            siftUpComparable(k, x, this.queue);
        }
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

    private void siftDown(int k, E x) {
        if (this.comparator != null) {
            siftDownUsingComparator(k, x, this.queue, this.size, this.comparator);
        } else {
            siftDownComparable(k, x, this.queue, this.size);
        }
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

    public Comparator<? super E> comparator() {
        return this.comparator;
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        s.writeInt(Math.max(2, this.size + 1));
        Object[] es = this.queue;
        int n = this.size;
        for (int i = 0; i < n; i++) {
            s.writeObject(es[i]);
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        s.readInt();
        SharedSecrets.getJavaObjectInputStreamAccess().checkArray(s, Object[].class, this.size);
        Object[] es = new Object[Math.max(this.size, 1)];
        this.queue = es;
        int n = this.size;
        for (int i = 0; i < n; i++) {
            es[i] = s.readObject();
        }
        heapify();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Spliterator<E> spliterator() {
        return new PriorityQueueSpliterator(0, -1, 0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class PriorityQueueSpliterator implements Spliterator<E> {
        private int expectedModCount;
        private int fence;
        private int index;

        PriorityQueueSpliterator(int origin, int fence, int expectedModCount) {
            this.index = origin;
            this.fence = fence;
            this.expectedModCount = expectedModCount;
        }

        private int getFence() {
            int hi = this.fence;
            if (hi >= 0) {
                return hi;
            }
            this.expectedModCount = PriorityQueue.this.modCount;
            int hi2 = PriorityQueue.this.size;
            this.fence = hi2;
            return hi2;
        }

        @Override // java.util.Spliterator
        public PriorityQueue<E>.PriorityQueueSpliterator trySplit() {
            int hi = getFence();
            int lo = this.index;
            int mid = (lo + hi) >>> 1;
            if (lo >= mid) {
                return null;
            }
            PriorityQueue priorityQueue = PriorityQueue.this;
            this.index = mid;
            return new PriorityQueueSpliterator(lo, mid, this.expectedModCount);
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            if (this.fence < 0) {
                this.fence = PriorityQueue.this.size;
                this.expectedModCount = PriorityQueue.this.modCount;
            }
            Object[] es = PriorityQueue.this.queue;
            int hi = this.fence;
            this.index = hi;
            for (int i = this.index; i < hi; i++) {
                Object obj = es[i];
                if (obj == null) {
                    break;
                }
                action.accept(obj);
            }
            if (PriorityQueue.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super E> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            if (this.fence < 0) {
                this.fence = PriorityQueue.this.size;
                this.expectedModCount = PriorityQueue.this.modCount;
            }
            int i = this.index;
            if (i < this.fence) {
                this.index = i + 1;
                Object obj = PriorityQueue.this.queue[i];
                if (obj == null || PriorityQueue.this.modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
                action.accept(obj);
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

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        return bulkRemove(filter);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.PriorityQueue$$ExternalSyntheticLambda1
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
        return bulkRemove(new Predicate() { // from class: java.util.PriorityQueue$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PriorityQueue.lambda$retainAll$1(Collection.this, obj);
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
        int expectedModCount = this.modCount + 1;
        this.modCount = expectedModCount;
        Object[] es = this.queue;
        int end = this.size;
        int i = 0;
        while (i < end && !filter.test(es[i])) {
            i++;
        }
        if (i >= end) {
            if (this.modCount == expectedModCount) {
                return false;
            }
            throw new ConcurrentModificationException();
        }
        int beg = i;
        long[] deathRow = nBits(end - beg);
        deathRow[0] = 1;
        for (int i2 = beg + 1; i2 < end; i2++) {
            if (filter.test(es[i2])) {
                setBit(deathRow, i2 - beg);
            }
        }
        if (this.modCount != expectedModCount) {
            throw new ConcurrentModificationException();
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
        return true;
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> action) {
        Objects.requireNonNull(action);
        int expectedModCount = this.modCount;
        Object[] es = this.queue;
        int n = this.size;
        for (int i = 0; i < n; i++) {
            action.accept(es[i]);
        }
        int i2 = this.modCount;
        if (expectedModCount != i2) {
            throw new ConcurrentModificationException();
        }
    }
}
