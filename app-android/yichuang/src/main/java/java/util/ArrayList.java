package java.util;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import jdk.internal.access.SharedSecrets;
import jdk.internal.util.ArraysSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ArrayList<E> extends AbstractList<E> implements List<E>, RandomAccess, Cloneable, Serializable {
    private static final int DEFAULT_CAPACITY = 10;
    private static final long serialVersionUID = 8683452581122892189L;
    transient Object[] elementData;
    private int size;
    private static final Object[] EMPTY_ELEMENTDATA = new Object[0];
    private static final Object[] DEFAULTCAPACITY_EMPTY_ELEMENTDATA = new Object[0];

    public ArrayList(int initialCapacity) {
        if (initialCapacity > 0) {
            this.elementData = new Object[initialCapacity];
        } else {
            if (initialCapacity == 0) {
                this.elementData = EMPTY_ELEMENTDATA;
                return;
            }
            throw new IllegalArgumentException("Illegal Capacity: " + initialCapacity);
        }
    }

    public ArrayList() {
        this.elementData = DEFAULTCAPACITY_EMPTY_ELEMENTDATA;
    }

    public ArrayList(Collection<? extends E> c) {
        Object[] a = c.toArray();
        int length = a.length;
        this.size = length;
        if (length != 0) {
            if (c.getClass() == ArrayList.class) {
                this.elementData = a;
                return;
            } else {
                this.elementData = Arrays.copyOf(a, this.size, Object[].class);
                return;
            }
        }
        this.elementData = EMPTY_ELEMENTDATA;
    }

    public void trimToSize() {
        Object[] copyOf;
        this.modCount++;
        if (this.size < this.elementData.length) {
            if (this.size == 0) {
                copyOf = EMPTY_ELEMENTDATA;
            } else {
                copyOf = Arrays.copyOf(this.elementData, this.size);
            }
            this.elementData = copyOf;
        }
    }

    public void ensureCapacity(int minCapacity) {
        if (minCapacity > this.elementData.length) {
            if (this.elementData != DEFAULTCAPACITY_EMPTY_ELEMENTDATA || minCapacity > 10) {
                this.modCount++;
                grow(minCapacity);
            }
        }
    }

    private Object[] grow(int minCapacity) {
        int oldCapacity = this.elementData.length;
        if (oldCapacity > 0 || this.elementData != DEFAULTCAPACITY_EMPTY_ELEMENTDATA) {
            int newCapacity = ArraysSupport.newLength(oldCapacity, minCapacity - oldCapacity, oldCapacity >> 1);
            Object[] copyOf = Arrays.copyOf(this.elementData, newCapacity);
            this.elementData = copyOf;
            return copyOf;
        }
        Object[] objArr = new Object[Math.max(10, minCapacity)];
        this.elementData = objArr;
        return objArr;
    }

    private Object[] grow() {
        return grow(this.size + 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object o) {
        return indexOfRange(o, 0, this.size);
    }

    int indexOfRange(Object o, int start, int end) {
        Object[] es = this.elementData;
        if (o == null) {
            for (int i = start; i < end; i++) {
                if (es[i] == null) {
                    return i;
                }
            }
            return -1;
        }
        for (int i2 = start; i2 < end; i2++) {
            if (o.equals(es[i2])) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object o) {
        return lastIndexOfRange(o, 0, this.size);
    }

    int lastIndexOfRange(Object o, int start, int end) {
        Object[] es = this.elementData;
        if (o == null) {
            for (int i = end - 1; i >= start; i--) {
                if (es[i] == null) {
                    return i;
                }
            }
            return -1;
        }
        for (int i2 = end - 1; i2 >= start; i2--) {
            if (o.equals(es[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public Object clone() {
        try {
            ArrayList<?> v = (ArrayList) super.clone();
            v.elementData = Arrays.copyOf(this.elementData, this.size);
            v.modCount = 0;
            return v;
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return Arrays.copyOf(this.elementData, this.size);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.size) {
            return (T[]) Arrays.copyOf(this.elementData, this.size, tArr.getClass());
        }
        System.arraycopy(this.elementData, 0, tArr, 0, this.size);
        if (tArr.length > this.size) {
            tArr[this.size] = null;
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
    public E get(int index) {
        Objects.checkIndex(index, this.size);
        return elementData(index);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E getFirst() {
        if (this.size == 0) {
            throw new NoSuchElementException();
        }
        return elementData(0);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E getLast() {
        int last = this.size - 1;
        if (last < 0) {
            throw new NoSuchElementException();
        }
        return elementData(last);
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        Objects.checkIndex(index, this.size);
        E oldValue = elementData(index);
        this.elementData[index] = element;
        return oldValue;
    }

    private void add(E e, Object[] elementData, int s) {
        if (s == elementData.length) {
            elementData = grow();
        }
        elementData[s] = e;
        this.size = s + 1;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection
    public boolean add(E e) {
        this.modCount++;
        add(e, this.elementData, this.size);
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        rangeCheckForAdd(index);
        this.modCount++;
        int s = this.size;
        Object[] objArr = this.elementData;
        Object[] elementData = objArr;
        if (s == objArr.length) {
            elementData = grow();
        }
        System.arraycopy(elementData, index, elementData, index + 1, s - index);
        elementData[index] = element;
        this.size = s + 1;
    }

    @Override // java.util.List, java.util.SequencedCollection
    public void addFirst(E element) {
        add(0, element);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public void addLast(E element) {
        add(element);
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i) {
        Objects.checkIndex(i, this.size);
        Object[] objArr = this.elementData;
        E e = (E) objArr[i];
        fastRemove(objArr, i);
        return e;
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E removeFirst() {
        if (this.size == 0) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.elementData;
        E e = (E) objArr[0];
        fastRemove(objArr, 0);
        return e;
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E removeLast() {
        int i = this.size - 1;
        if (i < 0) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.elementData;
        E e = (E) objArr[i];
        fastRemove(objArr, i);
        return e;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.Set
    public boolean equals(Object o) {
        boolean equal;
        if (o == this) {
            return true;
        }
        if (!(o instanceof List)) {
            return false;
        }
        int expectedModCount = this.modCount;
        if (o.getClass() == ArrayList.class) {
            equal = equalsArrayList((ArrayList) o);
        } else {
            equal = equalsRange((List) o, 0, this.size);
        }
        checkForComodification(expectedModCount);
        return equal;
    }

    boolean equalsRange(List<?> other, int from, int to) {
        Object[] es = this.elementData;
        if (to > es.length) {
            throw new ConcurrentModificationException();
        }
        Iterator<?> oit = other.iterator();
        while (from < to) {
            if (oit.hasNext() && Objects.equals(es[from], oit.next())) {
                from++;
            } else {
                return false;
            }
        }
        return !oit.hasNext();
    }

    private boolean equalsArrayList(ArrayList<?> other) {
        int otherModCount = other.modCount;
        int s = this.size;
        boolean z = s == other.size;
        boolean equal = z;
        if (z) {
            Object[] otherEs = other.elementData;
            Object[] es = this.elementData;
            if (s > es.length || s > otherEs.length) {
                throw new ConcurrentModificationException();
            }
            int i = 0;
            while (true) {
                if (i >= s) {
                    break;
                }
                if (Objects.equals(es[i], otherEs[i])) {
                    i++;
                } else {
                    equal = false;
                    break;
                }
            }
        }
        other.checkForComodification(otherModCount);
        return equal;
    }

    private void checkForComodification(int expectedModCount) {
        if (this.modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.Set
    public int hashCode() {
        int expectedModCount = this.modCount;
        int hash = hashCodeRange(0, this.size);
        checkForComodification(expectedModCount);
        return hash;
    }

    int hashCodeRange(int from, int to) {
        Object[] es = this.elementData;
        if (to > es.length) {
            throw new ConcurrentModificationException();
        }
        int hashCode = 1;
        for (int i = from; i < to; i++) {
            Object e = es[i];
            hashCode = (hashCode * 31) + (e == null ? 0 : e.hashCode());
        }
        return hashCode;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        Object[] es = this.elementData;
        int size = this.size;
        int i = 0;
        if (o == null) {
            while (i < size) {
                if (es[i] != null) {
                    i++;
                }
            }
            return false;
        }
        while (i < size) {
            if (!o.equals(es[i])) {
                i++;
            }
        }
        return false;
        fastRemove(es, i);
        return true;
    }

    private void fastRemove(Object[] es, int i) {
        this.modCount++;
        int newSize = this.size - 1;
        if (newSize > i) {
            System.arraycopy(es, i + 1, es, i, newSize - i);
        }
        this.size = newSize;
        es[newSize] = null;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.modCount++;
        Object[] es = this.elementData;
        int to = this.size;
        this.size = 0;
        for (int i = 0; i < to; i++) {
            es[i] = null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        Object[] a = c.toArray();
        this.modCount++;
        int numNew = a.length;
        if (numNew == 0) {
            return false;
        }
        Object[] objArr = this.elementData;
        Object[] elementData = objArr;
        int length = objArr.length;
        int s = this.size;
        if (numNew > length - s) {
            elementData = grow(s + numNew);
        }
        System.arraycopy(a, 0, elementData, s, numNew);
        this.size = s + numNew;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends E> c) {
        rangeCheckForAdd(index);
        Object[] a = c.toArray();
        this.modCount++;
        int numNew = a.length;
        if (numNew == 0) {
            return false;
        }
        Object[] objArr = this.elementData;
        Object[] elementData = objArr;
        int length = objArr.length;
        int s = this.size;
        if (numNew > length - s) {
            elementData = grow(s + numNew);
        }
        int numMoved = s - index;
        if (numMoved > 0) {
            System.arraycopy(elementData, index, elementData, index + numNew, numMoved);
        }
        System.arraycopy(a, 0, elementData, index, numNew);
        this.size = s + numNew;
        return true;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int fromIndex, int toIndex) {
        if (fromIndex > toIndex) {
            throw new IndexOutOfBoundsException(outOfBoundsMsg(fromIndex, toIndex));
        }
        this.modCount++;
        shiftTailOverGap(this.elementData, fromIndex, toIndex);
    }

    private void shiftTailOverGap(Object[] es, int lo, int hi) {
        System.arraycopy(es, hi, es, lo, this.size - hi);
        int to = this.size;
        int i = this.size - (hi - lo);
        this.size = i;
        while (i < to) {
            es[i] = null;
            i++;
        }
    }

    private void rangeCheckForAdd(int index) {
        if (index > this.size || index < 0) {
            throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
        }
    }

    private String outOfBoundsMsg(int index) {
        return "Index: " + index + ", Size: " + this.size;
    }

    private static String outOfBoundsMsg(int fromIndex, int toIndex) {
        return "From Index: " + fromIndex + " > To Index: " + toIndex;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection<?> c) {
        return batchRemove(c, false, 0, this.size);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection<?> c) {
        return batchRemove(c, true, 0, this.size);
    }

    boolean batchRemove(Collection<?> c, boolean complement, int from, int end) {
        int w;
        Throwable ex;
        Objects.requireNonNull(c);
        Object[] es = this.elementData;
        int r = from;
        while (r != end) {
            if (c.contains(es[r]) == complement) {
                r++;
            } else {
                for (int r2 = r + 1; r2 < end; r2++) {
                    try {
                        Object e = es[r2];
                        if (c.contains(e) == complement) {
                            w = r + 1;
                            try {
                                es[r] = e;
                                r = w;
                            } catch (Throwable th) {
                                ex = th;
                                try {
                                    System.arraycopy(es, r2, es, w, end - r2);
                                    w += end - r2;
                                    throw ex;
                                } catch (Throwable ex2) {
                                    this.modCount += end - w;
                                    shiftTailOverGap(es, w, end);
                                    throw ex2;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        w = r;
                        ex = th2;
                    }
                }
                int w2 = this.modCount;
                this.modCount = w2 + (end - r);
                shiftTailOverGap(es, r, end);
                return true;
            }
        }
        return false;
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        int expectedModCount = this.modCount;
        s.defaultWriteObject();
        s.writeInt(this.size);
        for (int i = 0; i < this.size; i++) {
            s.writeObject(this.elementData[i]);
        }
        int i2 = this.modCount;
        if (i2 != expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        s.readInt();
        if (this.size <= 0) {
            if (this.size == 0) {
                this.elementData = EMPTY_ELEMENTDATA;
                return;
            }
            throw new InvalidObjectException("Invalid size: " + this.size);
        }
        SharedSecrets.getJavaObjectInputStreamAccess().checkArray(s, Object[].class, this.size);
        Object[] elements = new Object[this.size];
        for (int i = 0; i < this.size; i++) {
            elements[i] = s.readObject();
        }
        this.elementData = elements;
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int index) {
        rangeCheckForAdd(index);
        return new ListItr(index);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator() {
        return new ListItr(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new Itr();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class Itr implements Iterator<E> {
        int cursor;
        int expectedModCount;
        int lastRet = -1;
        protected int limit;

        Itr() {
            this.limit = ArrayList.this.size;
            this.expectedModCount = ArrayList.this.modCount;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.cursor < this.limit;
        }

        @Override // java.util.Iterator
        public E next() {
            checkForComodification();
            int i = this.cursor;
            if (i >= this.limit) {
                throw new NoSuchElementException();
            }
            Object[] objArr = ArrayList.this.elementData;
            if (i >= objArr.length) {
                throw new ConcurrentModificationException();
            }
            this.cursor = i + 1;
            this.lastRet = i;
            return (E) objArr[i];
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.lastRet < 0) {
                throw new IllegalStateException();
            }
            checkForComodification();
            try {
                ArrayList.this.remove(this.lastRet);
                this.cursor = this.lastRet;
                this.lastRet = -1;
                this.expectedModCount = ArrayList.this.modCount;
                this.limit--;
            } catch (IndexOutOfBoundsException e) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            int i = ArrayList.this.size;
            int i2 = this.cursor;
            if (i2 < i) {
                Object[] objArr = ArrayList.this.elementData;
                if (i2 >= objArr.length) {
                    throw new ConcurrentModificationException();
                }
                while (i2 < i && ArrayList.this.modCount == this.expectedModCount) {
                    consumer.accept((Object) ArrayList.elementAt(objArr, i2));
                    i2++;
                }
                this.cursor = i2;
                this.lastRet = i2 - 1;
                checkForComodification();
            }
        }

        final void checkForComodification() {
            if (ArrayList.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class ListItr extends ArrayList<E>.Itr implements ListIterator<E> {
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
            checkForComodification();
            int i = this.cursor - 1;
            if (i < 0) {
                throw new NoSuchElementException();
            }
            Object[] objArr = ArrayList.this.elementData;
            if (i >= objArr.length) {
                throw new ConcurrentModificationException();
            }
            this.cursor = i;
            this.lastRet = i;
            return (E) objArr[i];
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            if (this.lastRet < 0) {
                throw new IllegalStateException();
            }
            checkForComodification();
            try {
                ArrayList.this.set(this.lastRet, e);
            } catch (IndexOutOfBoundsException e2) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            checkForComodification();
            try {
                int i = this.cursor;
                ArrayList.this.add(i, e);
                this.cursor = i + 1;
                this.lastRet = -1;
                this.expectedModCount = ArrayList.this.modCount;
                this.limit++;
            } catch (IndexOutOfBoundsException e2) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public List<E> subList(int fromIndex, int toIndex) {
        subListRangeCheck(fromIndex, toIndex, this.size);
        return new SubList(this, fromIndex, toIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class SubList<E> extends AbstractList<E> implements RandomAccess {
        private final int offset;
        private final SubList<E> parent;
        private final ArrayList<E> root;
        private int size;

        public SubList(ArrayList<E> root, int fromIndex, int toIndex) {
            this.root = root;
            this.parent = null;
            this.offset = fromIndex;
            this.size = toIndex - fromIndex;
            this.modCount = root.modCount;
        }

        private SubList(SubList<E> parent, int fromIndex, int toIndex) {
            this.root = parent.root;
            this.parent = parent;
            this.offset = parent.offset + fromIndex;
            this.size = toIndex - fromIndex;
            this.modCount = parent.modCount;
        }

        @Override // java.util.AbstractList, java.util.List
        public E set(int index, E element) {
            Objects.checkIndex(index, this.size);
            checkForComodification();
            E oldValue = this.root.elementData(this.offset + index);
            this.root.elementData[this.offset + index] = element;
            return oldValue;
        }

        @Override // java.util.AbstractList, java.util.List
        public E get(int index) {
            Objects.checkIndex(index, this.size);
            checkForComodification();
            return this.root.elementData(this.offset + index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            checkForComodification();
            return this.size;
        }

        @Override // java.util.AbstractList, java.util.List
        public void add(int index, E element) {
            rangeCheckForAdd(index);
            checkForComodification();
            this.root.add(this.offset + index, element);
            updateSizeAndModCount(1);
        }

        @Override // java.util.AbstractList, java.util.List
        public E remove(int index) {
            Objects.checkIndex(index, this.size);
            checkForComodification();
            E result = this.root.remove(this.offset + index);
            updateSizeAndModCount(-1);
            return result;
        }

        @Override // java.util.AbstractList
        protected void removeRange(int fromIndex, int toIndex) {
            checkForComodification();
            this.root.removeRange(this.offset + fromIndex, this.offset + toIndex);
            updateSizeAndModCount(fromIndex - toIndex);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends E> c) {
            return addAll(this.size, c);
        }

        @Override // java.util.AbstractList, java.util.List
        public boolean addAll(int index, Collection<? extends E> c) {
            rangeCheckForAdd(index);
            int cSize = c.size();
            if (cSize == 0) {
                return false;
            }
            checkForComodification();
            this.root.addAll(this.offset + index, c);
            updateSizeAndModCount(cSize);
            return true;
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator<E> operator) {
            this.root.replaceAllRange(operator, this.offset, this.offset + this.size);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c) {
            return batchRemove(c, false);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> c) {
            return batchRemove(c, true);
        }

        private boolean batchRemove(Collection<?> c, boolean complement) {
            checkForComodification();
            int oldSize = ((ArrayList) this.root).size;
            boolean modified = this.root.batchRemove(c, complement, this.offset, this.offset + this.size);
            if (modified) {
                updateSizeAndModCount(((ArrayList) this.root).size - oldSize);
            }
            return modified;
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate<? super E> filter) {
            checkForComodification();
            int oldSize = ((ArrayList) this.root).size;
            boolean modified = this.root.removeIf(filter, this.offset, this.offset + this.size);
            if (modified) {
                updateSizeAndModCount(((ArrayList) this.root).size - oldSize);
            }
            return modified;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            checkForComodification();
            return Arrays.copyOfRange(this.root.elementData, this.offset, this.offset + this.size);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            checkForComodification();
            if (tArr.length < this.size) {
                return (T[]) Arrays.copyOfRange(this.root.elementData, this.offset, this.offset + this.size, tArr.getClass());
            }
            System.arraycopy(this.root.elementData, this.offset, tArr, 0, this.size);
            if (tArr.length > this.size) {
                tArr[this.size] = null;
            }
            return tArr;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.Set
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof List)) {
                return false;
            }
            boolean equal = this.root.equalsRange((List) o, this.offset, this.offset + this.size);
            checkForComodification();
            return equal;
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.Set
        public int hashCode() {
            int hash = this.root.hashCodeRange(this.offset, this.offset + this.size);
            checkForComodification();
            return hash;
        }

        @Override // java.util.AbstractList, java.util.List
        public int indexOf(Object o) {
            int index = this.root.indexOfRange(o, this.offset, this.offset + this.size);
            checkForComodification();
            if (index >= 0) {
                return index - this.offset;
            }
            return -1;
        }

        @Override // java.util.AbstractList, java.util.List
        public int lastIndexOf(Object o) {
            int index = this.root.lastIndexOfRange(o, this.offset, this.offset + this.size);
            checkForComodification();
            if (index >= 0) {
                return index - this.offset;
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return indexOf(o) >= 0;
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return listIterator();
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(final int index) {
            checkForComodification();
            rangeCheckForAdd(index);
            return new ListIterator<E>() { // from class: java.util.ArrayList.SubList.1
                int cursor;
                int expectedModCount;
                int lastRet = -1;

                {
                    this.cursor = index;
                    this.expectedModCount = SubList.this.modCount;
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public boolean hasNext() {
                    return this.cursor != SubList.this.size;
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public E next() {
                    checkForComodification();
                    int i = this.cursor;
                    if (i >= SubList.this.size) {
                        throw new NoSuchElementException();
                    }
                    Object[] objArr = SubList.this.root.elementData;
                    if (SubList.this.offset + i >= objArr.length) {
                        throw new ConcurrentModificationException();
                    }
                    this.cursor = i + 1;
                    int i2 = SubList.this.offset;
                    this.lastRet = i;
                    return (E) objArr[i2 + i];
                }

                @Override // java.util.ListIterator
                public boolean hasPrevious() {
                    return this.cursor != 0;
                }

                @Override // java.util.ListIterator
                public E previous() {
                    checkForComodification();
                    int i = this.cursor - 1;
                    if (i < 0) {
                        throw new NoSuchElementException();
                    }
                    Object[] objArr = SubList.this.root.elementData;
                    if (SubList.this.offset + i >= objArr.length) {
                        throw new ConcurrentModificationException();
                    }
                    this.cursor = i;
                    int i2 = SubList.this.offset;
                    this.lastRet = i;
                    return (E) objArr[i2 + i];
                }

                @Override // java.util.Iterator
                public void forEachRemaining(Consumer<? super E> consumer) {
                    Objects.requireNonNull(consumer);
                    int i = SubList.this.size;
                    int i2 = this.cursor;
                    if (i2 < i) {
                        Object[] objArr = SubList.this.root.elementData;
                        if (SubList.this.offset + i2 >= objArr.length) {
                            throw new ConcurrentModificationException();
                        }
                        while (i2 < i && SubList.this.root.modCount == this.expectedModCount) {
                            consumer.accept((Object) ArrayList.elementAt(objArr, SubList.this.offset + i2));
                            i2++;
                        }
                        this.cursor = i2;
                        this.lastRet = i2 - 1;
                        checkForComodification();
                    }
                }

                @Override // java.util.ListIterator
                public int nextIndex() {
                    return this.cursor;
                }

                @Override // java.util.ListIterator
                public int previousIndex() {
                    return this.cursor - 1;
                }

                @Override // java.util.ListIterator, java.util.Iterator
                public void remove() {
                    if (this.lastRet < 0) {
                        throw new IllegalStateException();
                    }
                    checkForComodification();
                    try {
                        SubList.this.remove(this.lastRet);
                        this.cursor = this.lastRet;
                        this.lastRet = -1;
                        this.expectedModCount = SubList.this.modCount;
                    } catch (IndexOutOfBoundsException e) {
                        throw new ConcurrentModificationException();
                    }
                }

                @Override // java.util.ListIterator
                public void set(E e) {
                    if (this.lastRet < 0) {
                        throw new IllegalStateException();
                    }
                    checkForComodification();
                    try {
                        SubList.this.root.set(SubList.this.offset + this.lastRet, e);
                    } catch (IndexOutOfBoundsException e2) {
                        throw new ConcurrentModificationException();
                    }
                }

                @Override // java.util.ListIterator
                public void add(E e) {
                    checkForComodification();
                    try {
                        int i = this.cursor;
                        SubList.this.add(i, e);
                        this.cursor = i + 1;
                        this.lastRet = -1;
                        this.expectedModCount = SubList.this.modCount;
                    } catch (IndexOutOfBoundsException e2) {
                        throw new ConcurrentModificationException();
                    }
                }

                final void checkForComodification() {
                    if (SubList.this.root.modCount != this.expectedModCount) {
                        throw new ConcurrentModificationException();
                    }
                }
            };
        }

        @Override // java.util.AbstractList, java.util.List
        public List<E> subList(int fromIndex, int toIndex) {
            subListRangeCheck(fromIndex, toIndex, this.size);
            return new SubList(this, fromIndex, toIndex);
        }

        private void rangeCheckForAdd(int index) {
            if (index < 0 || index > this.size) {
                throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
            }
        }

        private String outOfBoundsMsg(int index) {
            return "Index: " + index + ", Size: " + this.size;
        }

        private void checkForComodification() {
            if (this.root.modCount != this.modCount) {
                throw new ConcurrentModificationException();
            }
        }

        private void updateSizeAndModCount(int sizeChange) {
            SubList<E> slist = this;
            do {
                slist.size += sizeChange;
                slist.modCount = this.root.modCount;
                slist = slist.parent;
            } while (slist != null);
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Spliterator<E> spliterator() {
            checkForComodification();
            return new Spliterator<E>() { // from class: java.util.ArrayList.SubList.2
                private int expectedModCount;
                private int fence = -1;
                private int index;

                {
                    this.index = SubList.this.offset;
                }

                private int getFence() {
                    int hi = this.fence;
                    if (hi >= 0) {
                        return hi;
                    }
                    this.expectedModCount = SubList.this.modCount;
                    int hi2 = SubList.this.offset + SubList.this.size;
                    this.fence = hi2;
                    return hi2;
                }

                @Override // java.util.Spliterator
                public ArrayList<E>.ArrayListSpliterator trySplit() {
                    int hi = getFence();
                    int lo = this.index;
                    int mid = (lo + hi) >>> 1;
                    if (lo >= mid) {
                        return null;
                    }
                    ArrayList arrayList = SubList.this.root;
                    Objects.requireNonNull(arrayList);
                    this.index = mid;
                    return new ArrayListSpliterator(lo, mid, this.expectedModCount);
                }

                @Override // java.util.Spliterator
                public boolean tryAdvance(Consumer<? super E> action) {
                    Objects.requireNonNull(action);
                    int hi = getFence();
                    int i = this.index;
                    if (i < hi) {
                        this.index = i + 1;
                        action.accept(SubList.this.root.elementData[i]);
                        if (SubList.this.root.modCount != this.expectedModCount) {
                            throw new ConcurrentModificationException();
                        }
                        return true;
                    }
                    return false;
                }

                @Override // java.util.Spliterator
                public void forEachRemaining(Consumer<? super E> action) {
                    int mc;
                    Objects.requireNonNull(action);
                    ArrayList<E> lst = SubList.this.root;
                    Object[] a = lst.elementData;
                    if (a != null) {
                        int i = this.fence;
                        int hi = i;
                        if (i < 0) {
                            mc = SubList.this.modCount;
                            hi = SubList.this.offset + SubList.this.size;
                        } else {
                            mc = this.expectedModCount;
                        }
                        int i2 = this.index;
                        if (i2 >= 0) {
                            this.index = hi;
                            if (hi <= a.length) {
                                for (int i3 = i2; i3 < hi; i3++) {
                                    action.accept(a[i3]);
                                }
                                if (lst.modCount == mc) {
                                    return;
                                }
                            }
                        }
                    }
                    throw new ConcurrentModificationException();
                }

                @Override // java.util.Spliterator
                public long estimateSize() {
                    return getFence() - this.index;
                }

                @Override // java.util.Spliterator
                public int characteristics() {
                    return 16464;
                }
            };
        }
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> consumer) {
        Objects.requireNonNull(consumer);
        int i = this.modCount;
        Object[] objArr = this.elementData;
        int i2 = this.size;
        for (int i3 = 0; this.modCount == i && i3 < i2; i3++) {
            consumer.accept((Object) elementAt(objArr, i3));
        }
        if (this.modCount != i) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return new ArrayListSpliterator(0, -1, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class ArrayListSpliterator implements Spliterator<E> {
        private int expectedModCount;
        private int fence;
        private int index;

        ArrayListSpliterator(int origin, int fence, int expectedModCount) {
            this.index = origin;
            this.fence = fence;
            this.expectedModCount = expectedModCount;
        }

        private int getFence() {
            int hi = this.fence;
            if (hi >= 0) {
                return hi;
            }
            this.expectedModCount = ArrayList.this.modCount;
            int hi2 = ArrayList.this.size;
            this.fence = hi2;
            return hi2;
        }

        @Override // java.util.Spliterator
        public ArrayList<E>.ArrayListSpliterator trySplit() {
            int hi = getFence();
            int lo = this.index;
            int mid = (lo + hi) >>> 1;
            if (lo >= mid) {
                return null;
            }
            ArrayList arrayList = ArrayList.this;
            this.index = mid;
            return new ArrayListSpliterator(lo, mid, this.expectedModCount);
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super E> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            int hi = getFence();
            int i = this.index;
            if (i < hi) {
                this.index = i + 1;
                action.accept(ArrayList.this.elementData[i]);
                if (ArrayList.this.modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
                return true;
            }
            return false;
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> action) {
            int mc;
            if (action == null) {
                throw new NullPointerException();
            }
            Object[] a = ArrayList.this.elementData;
            if (a != null) {
                int i = this.fence;
                int hi = i;
                if (i < 0) {
                    mc = ArrayList.this.modCount;
                    hi = ArrayList.this.size;
                } else {
                    mc = this.expectedModCount;
                }
                int i2 = this.index;
                if (i2 >= 0) {
                    this.index = hi;
                    if (hi <= a.length) {
                        for (int i3 = i2; i3 < hi; i3++) {
                            action.accept(a[i3]);
                        }
                        if (ArrayList.this.modCount == mc) {
                            return;
                        }
                    }
                }
            }
            throw new ConcurrentModificationException();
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

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        return removeIf(filter, 0, this.size);
    }

    boolean removeIf(Predicate<? super E> predicate, int i, int i2) {
        Objects.requireNonNull(predicate);
        int i3 = this.modCount;
        Object[] objArr = this.elementData;
        while (i < i2 && !predicate.test((Object) elementAt(objArr, i))) {
            i++;
        }
        if (i < i2) {
            int i4 = i;
            long[] nBits = nBits(i2 - i4);
            nBits[0] = 1;
            for (int i5 = i4 + 1; i5 < i2; i5++) {
                if (predicate.test((Object) elementAt(objArr, i5))) {
                    setBit(nBits, i5 - i4);
                }
            }
            if (this.modCount != i3) {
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
            shiftTailOverGap(objArr, i6, i2);
            return true;
        }
        if (this.modCount == i3) {
            return false;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<E> operator) {
        replaceAllRange(operator, 0, this.size);
        this.modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void replaceAllRange(UnaryOperator<E> unaryOperator, int i, int end) {
        Objects.requireNonNull(unaryOperator);
        int expectedModCount = this.modCount;
        Object[] es = this.elementData;
        while (this.modCount == expectedModCount && i < end) {
            es[i] = unaryOperator.apply(elementAt(es, i));
            i++;
        }
        if (this.modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List
    public void sort(Comparator<? super E> c) {
        int expectedModCount = this.modCount;
        Arrays.sort(this.elementData, 0, this.size, c);
        if (this.modCount != expectedModCount) {
            throw new ConcurrentModificationException();
        }
        this.modCount++;
    }

    void checkInvariants() {
    }
}
