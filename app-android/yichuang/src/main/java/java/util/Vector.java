package java.util;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import jdk.internal.util.ArraysSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Vector<E> extends AbstractList<E> implements List<E>, RandomAccess, Cloneable, Serializable {
    private static final long serialVersionUID = -2767605614048989439L;
    protected int capacityIncrement;
    protected int elementCount;
    protected Object[] elementData;

    public Vector(int initialCapacity, int capacityIncrement) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + initialCapacity);
        }
        this.elementData = new Object[initialCapacity];
        this.capacityIncrement = capacityIncrement;
    }

    public Vector(int initialCapacity) {
        this(initialCapacity, 0);
    }

    public Vector() {
        this(10);
    }

    public Vector(Collection<? extends E> c) {
        Object[] a = c.toArray();
        this.elementCount = a.length;
        if (c.getClass() == ArrayList.class) {
            this.elementData = a;
        } else {
            this.elementData = Arrays.copyOf(a, this.elementCount, Object[].class);
        }
    }

    public synchronized void copyInto(Object[] anArray) {
        System.arraycopy(this.elementData, 0, anArray, 0, this.elementCount);
    }

    public synchronized void trimToSize() {
        this.modCount++;
        int oldCapacity = this.elementData.length;
        if (this.elementCount < oldCapacity) {
            this.elementData = Arrays.copyOf(this.elementData, this.elementCount);
        }
    }

    public synchronized void ensureCapacity(int minCapacity) {
        if (minCapacity > 0) {
            this.modCount++;
            if (minCapacity > this.elementData.length) {
                grow(minCapacity);
            }
        }
    }

    private Object[] grow(int minCapacity) {
        int oldCapacity = this.elementData.length;
        int newCapacity = ArraysSupport.newLength(oldCapacity, minCapacity - oldCapacity, this.capacityIncrement > 0 ? this.capacityIncrement : oldCapacity);
        Object[] copyOf = Arrays.copyOf(this.elementData, newCapacity);
        this.elementData = copyOf;
        return copyOf;
    }

    private Object[] grow() {
        return grow(this.elementCount + 1);
    }

    public synchronized void setSize(int newSize) {
        this.modCount++;
        if (newSize > this.elementData.length) {
            grow(newSize);
        }
        Object[] es = this.elementData;
        int to = this.elementCount;
        for (int i = newSize; i < to; i++) {
            es[i] = null;
        }
        this.elementCount = newSize;
    }

    public synchronized int capacity() {
        return this.elementData.length;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public synchronized int size() {
        return this.elementCount;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public synchronized boolean isEmpty() {
        return this.elementCount == 0;
    }

    public Enumeration<E> elements() {
        return new Enumeration<E>() { // from class: java.util.Vector.1
            int count = 0;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.count < Vector.this.elementCount;
            }

            @Override // java.util.Enumeration
            public E nextElement() {
                synchronized (Vector.this) {
                    if (this.count < Vector.this.elementCount) {
                        Vector vector = Vector.this;
                        int i = this.count;
                        this.count = i + 1;
                        return (E) vector.elementData(i);
                    }
                    throw new NoSuchElementException("Vector Enumeration");
                }
            }
        };
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        return indexOf(o, 0) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object o) {
        return indexOf(o, 0);
    }

    public synchronized int indexOf(Object o, int index) {
        if (o == null) {
            for (int i = index; i < this.elementCount; i++) {
                if (this.elementData[i] == null) {
                    return i;
                }
            }
        } else {
            for (int i2 = index; i2 < this.elementCount; i2++) {
                if (o.equals(this.elementData[i2])) {
                    return i2;
                }
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public synchronized int lastIndexOf(Object o) {
        return lastIndexOf(o, this.elementCount - 1);
    }

    public synchronized int lastIndexOf(Object o, int index) {
        if (index >= this.elementCount) {
            throw new IndexOutOfBoundsException(index + " >= " + this.elementCount);
        }
        if (o == null) {
            for (int i = index; i >= 0; i--) {
                if (this.elementData[i] == null) {
                    return i;
                }
            }
        } else {
            for (int i2 = index; i2 >= 0; i2--) {
                if (o.equals(this.elementData[i2])) {
                    return i2;
                }
            }
        }
        return -1;
    }

    public synchronized E elementAt(int index) {
        if (index >= this.elementCount) {
            throw new ArrayIndexOutOfBoundsException(index + " >= " + this.elementCount);
        }
        return elementData(index);
    }

    public synchronized E firstElement() {
        if (this.elementCount == 0) {
            throw new NoSuchElementException();
        }
        return elementData(0);
    }

    public synchronized E lastElement() {
        if (this.elementCount == 0) {
            throw new NoSuchElementException();
        }
        return elementData(this.elementCount - 1);
    }

    public synchronized void setElementAt(E obj, int index) {
        if (index >= this.elementCount) {
            throw new ArrayIndexOutOfBoundsException(index + " >= " + this.elementCount);
        }
        this.elementData[index] = obj;
    }

    public synchronized void removeElementAt(int index) {
        if (index >= this.elementCount) {
            throw new ArrayIndexOutOfBoundsException(index + " >= " + this.elementCount);
        }
        if (index < 0) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        int j = (this.elementCount - index) - 1;
        if (j > 0) {
            System.arraycopy(this.elementData, index + 1, this.elementData, index, j);
        }
        this.modCount++;
        this.elementCount--;
        this.elementData[this.elementCount] = null;
    }

    public synchronized void insertElementAt(E obj, int index) {
        if (index > this.elementCount) {
            throw new ArrayIndexOutOfBoundsException(index + " > " + this.elementCount);
        }
        this.modCount++;
        int s = this.elementCount;
        Object[] elementData = this.elementData;
        if (s == elementData.length) {
            elementData = grow();
        }
        System.arraycopy(elementData, index, elementData, index + 1, s - index);
        elementData[index] = obj;
        this.elementCount = s + 1;
    }

    public synchronized void addElement(E obj) {
        this.modCount++;
        add(obj, this.elementData, this.elementCount);
    }

    public synchronized boolean removeElement(Object obj) {
        this.modCount++;
        int i = indexOf(obj);
        if (i < 0) {
            return false;
        }
        removeElementAt(i);
        return true;
    }

    public synchronized void removeAllElements() {
        Object[] es = this.elementData;
        int to = this.elementCount;
        this.elementCount = 0;
        for (int i = 0; i < to; i++) {
            es[i] = null;
        }
        int to2 = this.modCount;
        this.modCount = to2 + 1;
    }

    public synchronized Object clone() {
        Vector<E> v;
        try {
            v = (Vector) super.clone();
            v.elementData = Arrays.copyOf(this.elementData, this.elementCount);
            v.modCount = 0;
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
        return v;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public synchronized Object[] toArray() {
        return Arrays.copyOf(this.elementData, this.elementCount);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public synchronized <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.elementCount) {
            return (T[]) Arrays.copyOf(this.elementData, this.elementCount, tArr.getClass());
        }
        System.arraycopy(this.elementData, 0, tArr, 0, this.elementCount);
        if (tArr.length > this.elementCount) {
            tArr[this.elementCount] = null;
        }
        return tArr;
    }

    E elementData(int i) {
        return (E) this.elementData[i];
    }

    static <E> E elementAt(Object[] objArr, int i) {
        return (E) objArr[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public synchronized E get(int index) {
        if (index >= this.elementCount) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        return elementData(index);
    }

    @Override // java.util.AbstractList, java.util.List
    public synchronized E set(int index, E element) {
        E oldValue;
        if (index >= this.elementCount) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        oldValue = elementData(index);
        this.elementData[index] = element;
        return oldValue;
    }

    private void add(E e, Object[] elementData, int s) {
        if (s == elementData.length) {
            elementData = grow();
        }
        elementData[s] = e;
        this.elementCount = s + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection
    public synchronized boolean add(E e) {
        this.modCount++;
        add(e, this.elementData, this.elementCount);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        return removeElement(o);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        insertElementAt(element, index);
    }

    @Override // java.util.AbstractList, java.util.List
    public synchronized E remove(int index) {
        E oldValue;
        this.modCount++;
        if (index >= this.elementCount) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        oldValue = elementData(index);
        int numMoved = (this.elementCount - index) - 1;
        if (numMoved > 0) {
            System.arraycopy(this.elementData, index + 1, this.elementData, index, numMoved);
        }
        Object[] objArr = this.elementData;
        int i = this.elementCount - 1;
        this.elementCount = i;
        objArr[i] = null;
        return oldValue;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        removeAllElements();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public synchronized boolean containsAll(Collection<?> c) {
        return super.containsAll(c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        Object[] a = c.toArray();
        this.modCount++;
        int numNew = a.length;
        if (numNew == 0) {
            return false;
        }
        synchronized (this) {
            Object[] elementData = this.elementData;
            int s = this.elementCount;
            if (numNew > elementData.length - s) {
                elementData = grow(s + numNew);
            }
            System.arraycopy(a, 0, elementData, s, numNew);
            this.elementCount = s + numNew;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.Vector$$ExternalSyntheticLambda1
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
        return bulkRemove(new Predicate() { // from class: java.util.Vector$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return Vector.lambda$retainAll$1(Collection.this, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$retainAll$1(Collection c, Object e) {
        return !c.contains(e);
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        return bulkRemove(filter);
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

    private synchronized boolean bulkRemove(Predicate<? super E> predicate) {
        int i = this.modCount;
        Object[] objArr = this.elementData;
        int i2 = this.elementCount;
        int i3 = 0;
        while (i3 < i2 && !predicate.test((Object) elementAt(objArr, i3))) {
            i3++;
        }
        if (i3 < i2) {
            int i4 = i3;
            long[] nBits = nBits(i2 - i4);
            nBits[0] = 1;
            for (int i5 = i4 + 1; i5 < i2; i5++) {
                if (predicate.test((Object) elementAt(objArr, i5))) {
                    setBit(nBits, i5 - i4);
                }
            }
            if (this.modCount != i) {
                throw new ConcurrentModificationException();
            }
            this.modCount++;
            int i6 = i4;
            for (int i7 = i4; i7 < i2; i7++) {
                if (isClear(nBits, i7 - i4)) {
                    objArr[i6] = objArr[i7];
                    i6++;
                }
            }
            this.elementCount = i6;
            for (int i8 = i6; i8 < i2; i8++) {
                objArr[i8] = null;
            }
            return true;
        }
        if (this.modCount == i) {
            return false;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public synchronized boolean addAll(int index, Collection<? extends E> c) {
        if (index >= 0) {
            if (index <= this.elementCount) {
                Object[] a = c.toArray();
                this.modCount++;
                int numNew = a.length;
                if (numNew == 0) {
                    return false;
                }
                Object[] elementData = this.elementData;
                int s = this.elementCount;
                if (numNew > elementData.length - s) {
                    elementData = grow(s + numNew);
                }
                int numMoved = s - index;
                if (numMoved > 0) {
                    System.arraycopy(elementData, index, elementData, index + numNew, numMoved);
                }
                System.arraycopy(a, 0, elementData, index, numNew);
                this.elementCount = s + numNew;
                return true;
            }
        }
        throw new ArrayIndexOutOfBoundsException(index);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.Set
    public synchronized boolean equals(Object o) {
        return super.equals(o);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.Set
    public synchronized int hashCode() {
        return super.hashCode();
    }

    @Override // java.util.AbstractCollection
    public synchronized String toString() {
        return super.toString();
    }

    @Override // java.util.AbstractList, java.util.List
    public synchronized List<E> subList(int fromIndex, int toIndex) {
        return Collections.synchronizedList(super.subList(fromIndex, toIndex), this);
    }

    @Override // java.util.AbstractList
    protected synchronized void removeRange(int fromIndex, int toIndex) {
        if (fromIndex > toIndex) {
            throw new IndexOutOfBoundsException("From Index: " + fromIndex + " > To Index: " + toIndex);
        }
        this.modCount++;
        shiftTailOverGap(this.elementData, fromIndex, toIndex);
    }

    private void shiftTailOverGap(Object[] es, int lo, int hi) {
        System.arraycopy(es, hi, es, lo, this.elementCount - hi);
        int to = this.elementCount;
        int i = this.elementCount - (hi - lo);
        this.elementCount = i;
        while (i < to) {
            es[i] = null;
            i++;
        }
    }

    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField gfields = in.readFields();
        int count = gfields.get("elementCount", 0);
        Object[] data = (Object[]) gfields.get("elementData", (Object) null);
        if (count < 0 || data == null || count > data.length) {
            throw new StreamCorruptedException("Inconsistent vector internals");
        }
        this.elementCount = count;
        this.elementData = (Object[]) data.clone();
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        Object[] data;
        ObjectOutputStream.PutField fields = s.putFields();
        synchronized (this) {
            fields.put("capacityIncrement", this.capacityIncrement);
            fields.put("elementCount", this.elementCount);
            data = (Object[]) this.elementData.clone();
        }
        fields.put("elementData", data);
        s.writeFields();
    }

    @Override // java.util.AbstractList, java.util.List
    public synchronized ListIterator<E> listIterator(int index) {
        if (index >= 0) {
            if (index <= this.elementCount) {
            }
        }
        throw new IndexOutOfBoundsException("Index: " + index);
        return new ListItr(index);
    }

    @Override // java.util.AbstractList, java.util.List
    public synchronized ListIterator<E> listIterator() {
        return new ListItr(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public synchronized Iterator<E> iterator() {
        return new Itr();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class Itr implements Iterator<E> {
        int cursor;
        int expectedModCount;
        int lastRet;
        protected int limit;

        private Itr() {
            this.limit = Vector.this.elementCount;
            this.lastRet = -1;
            this.expectedModCount = Vector.this.modCount;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.cursor < this.limit;
        }

        @Override // java.util.Iterator
        public E next() {
            E e;
            synchronized (Vector.this) {
                checkForComodification();
                int i = this.cursor;
                if (i >= this.limit) {
                    throw new NoSuchElementException();
                }
                this.cursor = i + 1;
                Vector vector = Vector.this;
                this.lastRet = i;
                e = (E) vector.elementData(i);
            }
            return e;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.lastRet == -1) {
                throw new IllegalStateException();
            }
            synchronized (Vector.this) {
                checkForComodification();
                Vector.this.remove(this.lastRet);
                this.expectedModCount = Vector.this.modCount;
                this.limit--;
            }
            this.cursor = this.lastRet;
            this.lastRet = -1;
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            synchronized (Vector.this) {
                int i = this.limit;
                int i2 = this.cursor;
                if (i2 >= i) {
                    return;
                }
                Object[] objArr = Vector.this.elementData;
                if (i2 >= objArr.length) {
                    throw new ConcurrentModificationException();
                }
                while (i2 < i && Vector.this.modCount == this.expectedModCount) {
                    consumer.accept((Object) Vector.elementAt(objArr, i2));
                    i2++;
                }
                this.cursor = i2;
                this.lastRet = i2 - 1;
                checkForComodification();
            }
        }

        final void checkForComodification() {
            if (Vector.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class ListItr extends Vector<E>.Itr implements ListIterator<E> {
        ListItr(int index) {
            super();
            this.cursor = index;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.cursor != 0;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.cursor;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.cursor - 1;
        }

        @Override // java.util.ListIterator
        public E previous() {
            E e;
            synchronized (Vector.this) {
                checkForComodification();
                int i = this.cursor - 1;
                if (i < 0) {
                    throw new NoSuchElementException();
                }
                this.cursor = i;
                Vector vector = Vector.this;
                this.lastRet = i;
                e = (E) vector.elementData(i);
            }
            return e;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            if (this.lastRet == -1) {
                throw new IllegalStateException();
            }
            synchronized (Vector.this) {
                checkForComodification();
                Vector.this.set(this.lastRet, e);
            }
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            int i = this.cursor;
            synchronized (Vector.this) {
                checkForComodification();
                Vector.this.add(i, e);
                this.expectedModCount = Vector.this.modCount;
                this.limit++;
            }
            this.cursor = i + 1;
            this.lastRet = -1;
        }
    }

    @Override // java.lang.Iterable
    public synchronized void forEach(Consumer<? super E> consumer) {
        Objects.requireNonNull(consumer);
        int i = this.modCount;
        Object[] objArr = this.elementData;
        int i2 = this.elementCount;
        for (int i3 = 0; this.modCount == i && i3 < i2; i3++) {
            consumer.accept((Object) elementAt(objArr, i3));
        }
        if (this.modCount != i) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.List
    public synchronized void replaceAll(UnaryOperator<E> unaryOperator) {
        Objects.requireNonNull(unaryOperator);
        int expectedModCount = this.modCount;
        Object[] es = this.elementData;
        int size = this.elementCount;
        for (int i = 0; this.modCount == expectedModCount && i < size; i++) {
            es[i] = unaryOperator.apply(elementAt(es, i));
        }
        int i2 = this.modCount;
        if (i2 != expectedModCount) {
            throw new ConcurrentModificationException();
        }
        this.modCount++;
    }

    @Override // java.util.List
    public synchronized void sort(Comparator<? super E> c) {
        int expectedModCount = this.modCount;
        Arrays.sort(this.elementData, 0, this.elementCount, c);
        if (this.modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
        this.modCount++;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return new VectorSpliterator(null, 0, -1, 0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class VectorSpliterator implements Spliterator<E> {
        private Object[] array;
        private int expectedModCount;
        private int fence;
        private int index;

        VectorSpliterator(Object[] array, int origin, int fence, int expectedModCount) {
            this.array = array;
            this.index = origin;
            this.fence = fence;
            this.expectedModCount = expectedModCount;
        }

        private int getFence() {
            int i = this.fence;
            int hi = i;
            if (i < 0) {
                synchronized (Vector.this) {
                    this.array = Vector.this.elementData;
                    this.expectedModCount = Vector.this.modCount;
                    int i2 = Vector.this.elementCount;
                    this.fence = i2;
                    hi = i2;
                }
            }
            return hi;
        }

        @Override // java.util.Spliterator
        public Spliterator<E> trySplit() {
            int hi = getFence();
            int lo = this.index;
            int mid = (lo + hi) >>> 1;
            if (lo >= mid) {
                return null;
            }
            Vector vector = Vector.this;
            Object[] objArr = this.array;
            this.index = mid;
            return new VectorSpliterator(objArr, lo, mid, this.expectedModCount);
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super E> action) {
            Objects.requireNonNull(action);
            int fence = getFence();
            int i = this.index;
            if (fence > i) {
                this.index = i + 1;
                action.accept(this.array[i]);
                if (Vector.this.modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
                return true;
            }
            return false;
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> action) {
            Objects.requireNonNull(action);
            int hi = getFence();
            Object[] a = this.array;
            this.index = hi;
            for (int i = this.index; i < hi; i++) {
                action.accept(a[i]);
            }
            if (Vector.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return getFence() - this.index;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 16464;
        }
    }

    void checkInvariants() {
    }
}
