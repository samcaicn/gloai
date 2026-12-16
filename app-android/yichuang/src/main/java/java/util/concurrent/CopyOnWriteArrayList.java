package java.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.invoke.VarHandle;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import jdk.internal.access.SharedSecrets;
import jdk.internal.util.ArraysSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class CopyOnWriteArrayList<E> implements List<E>, RandomAccess, Cloneable, Serializable {
    private static final long serialVersionUID = 8673264195747942595L;
    private volatile transient Object[] array;
    final transient Object lock = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Object[] getArray() {
        return this.array;
    }

    final void setArray(Object[] a) {
        this.array = a;
    }

    public CopyOnWriteArrayList() {
        setArray(new Object[0]);
    }

    public CopyOnWriteArrayList(Collection<? extends E> c) {
        Object[] es;
        if (c.getClass() == CopyOnWriteArrayList.class) {
            es = ((CopyOnWriteArrayList) c).getArray();
        } else {
            es = c.toArray();
            if (es.getClass() != Object[].class) {
                es = Arrays.copyOf(es, es.length, Object[].class);
            }
        }
        setArray(es);
    }

    public CopyOnWriteArrayList(E[] toCopyIn) {
        setArray(Arrays.copyOf(toCopyIn, toCopyIn.length, Object[].class));
    }

    @Override // java.util.List, java.util.Collection, java.util.Set
    public int size() {
        return getArray().length;
    }

    @Override // java.util.List, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int indexOfRange(Object o, Object[] es, int from, int to) {
        if (o == null) {
            for (int i = from; i < to; i++) {
                if (es[i] == null) {
                    return i;
                }
            }
            return -1;
        }
        for (int i2 = from; i2 < to; i2++) {
            if (o.equals(es[i2])) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int lastIndexOfRange(Object o, Object[] es, int from, int to) {
        if (o == null) {
            for (int i = to - 1; i >= from; i--) {
                if (es[i] == null) {
                    return i;
                }
            }
            return -1;
        }
        for (int i2 = to - 1; i2 >= from; i2--) {
            if (o.equals(es[i2])) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    @Override // java.util.List
    public int indexOf(Object o) {
        Object[] es = getArray();
        return indexOfRange(o, es, 0, es.length);
    }

    public int indexOf(E e, int index) {
        Object[] es = getArray();
        return indexOfRange(e, es, index, es.length);
    }

    @Override // java.util.List
    public int lastIndexOf(Object o) {
        Object[] es = getArray();
        return lastIndexOfRange(o, es, 0, es.length);
    }

    public int lastIndexOf(E e, int index) {
        Object[] es = getArray();
        return lastIndexOfRange(e, es, 0, index + 1);
    }

    public Object clone() {
        try {
            CopyOnWriteArrayList<E> clone = (CopyOnWriteArrayList) super.clone();
            clone.resetLock();
            VarHandle.releaseFence();
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new InternalError();
        }
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return (Object[]) getArray().clone();
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        Object[] array = getArray();
        int length = array.length;
        if (tArr.length < length) {
            return (T[]) Arrays.copyOf(array, length, tArr.getClass());
        }
        System.arraycopy(array, 0, tArr, 0, length);
        if (tArr.length > length) {
            tArr[length] = null;
        }
        return tArr;
    }

    static <E> E elementAt(Object[] objArr, int i) {
        return (E) objArr[i];
    }

    static String outOfBounds(int index, int size) {
        return "Index: " + index + ", Size: " + size;
    }

    @Override // java.util.List
    public E get(int i) {
        return (E) elementAt(getArray(), i);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E getFirst() {
        Object[] array = getArray();
        if (array.length == 0) {
            throw new NoSuchElementException();
        }
        return (E) elementAt(array, 0);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E getLast() {
        Object[] array = getArray();
        if (array.length == 0) {
            throw new NoSuchElementException();
        }
        return (E) elementAt(array, array.length - 1);
    }

    @Override // java.util.List
    public E set(int i, E e) {
        E e2;
        synchronized (this.lock) {
            Object[] array = getArray();
            e2 = (E) elementAt(array, i);
            if (e2 != e) {
                array = (Object[]) array.clone();
                array[i] = e;
            }
            setArray(array);
        }
        return e2;
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(E e) {
        synchronized (this.lock) {
            Object[] es = getArray();
            int len = es.length;
            Object[] es2 = Arrays.copyOf(es, len + 1);
            es2[len] = e;
            setArray(es2);
        }
        return true;
    }

    @Override // java.util.List
    public void add(int index, E element) {
        Object[] newElements;
        synchronized (this.lock) {
            Object[] es = getArray();
            int len = es.length;
            if (index > len || index < 0) {
                throw new IndexOutOfBoundsException(outOfBounds(index, len));
            }
            int numMoved = len - index;
            if (numMoved == 0) {
                newElements = Arrays.copyOf(es, len + 1);
            } else {
                newElements = new Object[len + 1];
                System.arraycopy(es, 0, newElements, 0, index);
                System.arraycopy(es, index, newElements, index + 1, numMoved);
            }
            newElements[index] = element;
            setArray(newElements);
        }
    }

    @Override // java.util.List, java.util.SequencedCollection
    public void addFirst(E e) {
        add(0, e);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public void addLast(E e) {
        synchronized (this.lock) {
            add(getArray().length, e);
        }
    }

    @Override // java.util.List
    public E remove(int i) {
        E e;
        Object[] objArr;
        synchronized (this.lock) {
            Object[] array = getArray();
            int length = array.length;
            e = (E) elementAt(array, i);
            int i2 = (length - i) - 1;
            if (i2 == 0) {
                objArr = Arrays.copyOf(array, length - 1);
            } else {
                objArr = new Object[length - 1];
                System.arraycopy(array, 0, objArr, 0, i);
                System.arraycopy(array, i + 1, objArr, i, i2);
            }
            setArray(objArr);
        }
        return e;
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E removeFirst() {
        E remove;
        synchronized (this.lock) {
            if (getArray().length == 0) {
                throw new NoSuchElementException();
            }
            remove = remove(0);
        }
        return remove;
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E removeLast() {
        E remove;
        synchronized (this.lock) {
            int size = getArray().length;
            if (size == 0) {
                throw new NoSuchElementException();
            }
            remove = remove(size - 1);
        }
        return remove;
    }

    @Override // java.util.List, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        Object[] snapshot = getArray();
        int index = indexOfRange(o, snapshot, 0, snapshot.length);
        return index >= 0 && remove(o, snapshot, index);
    }

    private boolean remove(Object o, Object[] snapshot, int index) {
        synchronized (this.lock) {
            Object[] current = getArray();
            int len = current.length;
            if (snapshot != current) {
                int prefix = Math.min(index, len);
                int i = 0;
                while (true) {
                    if (i < prefix) {
                        if (current[i] == snapshot[i] || !Objects.equals(o, current[i])) {
                            i++;
                        } else {
                            index = i;
                            break;
                        }
                    } else {
                        if (index >= len) {
                            return false;
                        }
                        if (current[index] != o && (index = indexOfRange(o, current, index, len)) < 0) {
                            return false;
                        }
                    }
                }
            }
            int prefix2 = len - 1;
            Object[] newElements = new Object[prefix2];
            System.arraycopy(current, 0, newElements, 0, index);
            System.arraycopy(current, index + 1, newElements, index, (len - index) - 1);
            setArray(newElements);
            return true;
        }
    }

    void removeRange(int fromIndex, int toIndex) {
        synchronized (this.lock) {
            Object[] es = getArray();
            int len = es.length;
            if (fromIndex < 0 || toIndex > len || toIndex < fromIndex) {
                throw new IndexOutOfBoundsException();
            }
            int newlen = len - (toIndex - fromIndex);
            int numMoved = len - toIndex;
            if (numMoved == 0) {
                setArray(Arrays.copyOf(es, newlen));
            } else {
                Object[] newElements = new Object[newlen];
                System.arraycopy(es, 0, newElements, 0, fromIndex);
                System.arraycopy(es, toIndex, newElements, fromIndex, numMoved);
                setArray(newElements);
            }
        }
    }

    public boolean addIfAbsent(E e) {
        Object[] snapshot = getArray();
        return indexOfRange(e, snapshot, 0, snapshot.length) < 0 && addIfAbsent(e, snapshot);
    }

    private boolean addIfAbsent(E e, Object[] snapshot) {
        synchronized (this.lock) {
            Object[] current = getArray();
            int len = current.length;
            if (snapshot != current) {
                int common = Math.min(snapshot.length, len);
                for (int i = 0; i < common; i++) {
                    if (current[i] != snapshot[i] && Objects.equals(e, current[i])) {
                        return false;
                    }
                }
                int i2 = indexOfRange(e, current, common, len);
                if (i2 >= 0) {
                    return false;
                }
            }
            Object[] newElements = Arrays.copyOf(current, len + 1);
            newElements[len] = e;
            setArray(newElements);
            return true;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection<?> c) {
        Object[] es = getArray();
        int len = es.length;
        for (Object e : c) {
            if (indexOfRange(e, es, 0, len) < 0) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.CopyOnWriteArrayList$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                boolean contains;
                contains = Collection.this.contains(obj);
                return contains;
            }
        });
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.CopyOnWriteArrayList$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return CopyOnWriteArrayList.lambda$retainAll$1(Collection.this, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$retainAll$1(Collection c, Object e) {
        return !c.contains(e);
    }

    public int addAllAbsent(Collection<? extends E> c) {
        int added;
        Object[] cs = c.toArray();
        if (c.getClass() != ArrayList.class) {
            cs = (Object[]) cs.clone();
        }
        if (cs.length == 0) {
            return 0;
        }
        synchronized (this.lock) {
            Object[] es = getArray();
            int len = es.length;
            added = 0;
            for (Object e : cs) {
                if (indexOfRange(e, es, 0, len) < 0 && indexOfRange(e, cs, 0, added) < 0) {
                    cs[added] = e;
                    added++;
                }
            }
            if (added > 0) {
                Object[] newElements = Arrays.copyOf(es, len + added);
                System.arraycopy(cs, 0, newElements, len, added);
                setArray(newElements);
            }
        }
        return added;
    }

    @Override // java.util.List, java.util.Collection, java.util.Set
    public void clear() {
        synchronized (this.lock) {
            setArray(new Object[0]);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        Object[] newElements;
        Object[] cs = c.getClass() == CopyOnWriteArrayList.class ? ((CopyOnWriteArrayList) c).getArray() : c.toArray();
        if (cs.length == 0) {
            return false;
        }
        synchronized (this.lock) {
            Object[] es = getArray();
            int len = es.length;
            if (len == 0 && (c.getClass() == CopyOnWriteArrayList.class || c.getClass() == ArrayList.class)) {
                newElements = cs;
            } else {
                Object[] newElements2 = Arrays.copyOf(es, cs.length + len);
                System.arraycopy(cs, 0, newElements2, len, cs.length);
                newElements = newElements2;
            }
            setArray(newElements);
        }
        return true;
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection<? extends E> c) {
        Object[] newElements;
        Object[] cs = c.toArray();
        synchronized (this.lock) {
            Object[] es = getArray();
            int len = es.length;
            if (index > len || index < 0) {
                throw new IndexOutOfBoundsException(outOfBounds(index, len));
            }
            if (cs.length == 0) {
                return false;
            }
            int numMoved = len - index;
            if (numMoved == 0) {
                newElements = Arrays.copyOf(es, cs.length + len);
            } else {
                newElements = new Object[cs.length + len];
                System.arraycopy(es, 0, newElements, 0, index);
                System.arraycopy(es, index, newElements, cs.length + index, numMoved);
            }
            System.arraycopy(cs, 0, newElements, index, cs.length);
            setArray(newElements);
            return true;
        }
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> action) {
        Objects.requireNonNull(action);
        for (Object x : getArray()) {
            action.accept(x);
        }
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

    private boolean bulkRemove(Predicate<? super E> filter) {
        boolean bulkRemove;
        synchronized (this.lock) {
            bulkRemove = bulkRemove(filter, 0, getArray().length);
        }
        return bulkRemove;
    }

    boolean bulkRemove(Predicate<? super E> predicate, int i, int i2) {
        Object[] array = getArray();
        while (i < i2 && !predicate.test((Object) elementAt(array, i))) {
            i++;
        }
        if (i < i2) {
            int i3 = i;
            long[] nBits = nBits(i2 - i3);
            int i4 = 1;
            nBits[0] = 1;
            for (int i5 = i3 + 1; i5 < i2; i5++) {
                if (predicate.test((Object) elementAt(array, i5))) {
                    setBit(nBits, i5 - i3);
                    i4++;
                }
            }
            if (array != getArray()) {
                throw new ConcurrentModificationException();
            }
            Object[] copyOf = Arrays.copyOf(array, array.length - i4);
            int i6 = i3;
            int i7 = i3;
            while (i7 < i2) {
                if (isClear(nBits, i7 - i3)) {
                    copyOf[i6] = array[i7];
                    i6++;
                }
                i7++;
            }
            System.arraycopy(array, i7, copyOf, i6, array.length - i7);
            setArray(copyOf);
            return true;
        }
        if (array == getArray()) {
            return false;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<E> operator) {
        synchronized (this.lock) {
            replaceAllRange(operator, 0, getArray().length);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    void replaceAllRange(UnaryOperator<E> unaryOperator, int i, int end) {
        Objects.requireNonNull(unaryOperator);
        Object[] es = (Object[]) getArray().clone();
        while (i < end) {
            es[i] = unaryOperator.apply(elementAt(es, i));
            i++;
        }
        setArray(es);
    }

    @Override // java.util.List
    public void sort(Comparator<? super E> c) {
        synchronized (this.lock) {
            sortRange(c, 0, getArray().length);
        }
    }

    void sortRange(Comparator<? super E> c, int i, int end) {
        Object[] es = (Object[]) getArray().clone();
        Arrays.sort(es, i, end, c);
        setArray(es);
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        Object[] es = getArray();
        s.writeInt(es.length);
        for (Object element : es) {
            s.writeObject(element);
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        resetLock();
        int len = s.readInt();
        SharedSecrets.getJavaObjectInputStreamAccess().checkArray(s, Object[].class, len);
        Object[] es = new Object[len];
        for (int i = 0; i < len; i++) {
            es[i] = s.readObject();
        }
        setArray(es);
    }

    public String toString() {
        return Arrays.toString(getArray());
    }

    @Override // java.util.List, java.util.Collection, java.util.Set
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof List)) {
            return false;
        }
        List<?> list = (List) o;
        Iterator<E> it = list.iterator();
        for (Object element : getArray()) {
            if (!it.hasNext() || !Objects.equals(element, it.next())) {
                return false;
            }
        }
        return true ^ it.hasNext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int hashCodeOfRange(Object[] es, int from, int to) {
        int hashCode = 1;
        for (int i = from; i < to; i++) {
            Object x = es[i];
            hashCode = (hashCode * 31) + (x == null ? 0 : x.hashCode());
        }
        return hashCode;
    }

    @Override // java.util.List, java.util.Collection, java.util.Set
    public int hashCode() {
        Object[] es = getArray();
        return hashCodeOfRange(es, 0, es.length);
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new COWIterator(getArray(), 0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new COWIterator(getArray(), 0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int index) {
        Object[] es = getArray();
        int len = es.length;
        if (index < 0 || index > len) {
            throw new IndexOutOfBoundsException(outOfBounds(index, len));
        }
        return new COWIterator(es, index);
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(getArray(), 1040);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class COWIterator<E> implements ListIterator<E> {
        private int cursor;
        private final Object[] snapshot;

        COWIterator(Object[] es, int initialCursor) {
            this.cursor = initialCursor;
            this.snapshot = es;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.cursor < this.snapshot.length;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.cursor > 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Object[] objArr = this.snapshot;
            int i = this.cursor;
            this.cursor = i + 1;
            return (E) objArr[i];
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            Object[] objArr = this.snapshot;
            int i = this.cursor - 1;
            this.cursor = i;
            return (E) objArr[i];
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
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            int length = this.snapshot.length;
            this.cursor = length;
            for (int i = this.cursor; i < length; i++) {
                consumer.accept((Object) CopyOnWriteArrayList.elementAt(this.snapshot, i));
            }
        }
    }

    @Override // java.util.List
    public List<E> subList(int fromIndex, int toIndex) {
        COWSubList cOWSubList;
        synchronized (this.lock) {
            Object[] es = getArray();
            int len = es.length;
            int size = toIndex - fromIndex;
            if (fromIndex < 0 || toIndex > len || size < 0) {
                throw new IndexOutOfBoundsException();
            }
            cOWSubList = new COWSubList(es, fromIndex, size);
        }
        return cOWSubList;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class COWSubList implements List<E>, RandomAccess {
        private Object[] expectedArray;
        private final int offset;
        private int size;

        COWSubList(Object[] es, int offset, int size) {
            this.expectedArray = es;
            this.offset = offset;
            this.size = size;
        }

        private void checkForComodification() {
            if (CopyOnWriteArrayList.this.getArray() != this.expectedArray) {
                throw new ConcurrentModificationException();
            }
        }

        private Object[] getArrayChecked() {
            Object[] a = CopyOnWriteArrayList.this.getArray();
            if (a != this.expectedArray) {
                throw new ConcurrentModificationException();
            }
            return a;
        }

        private void rangeCheck(int index) {
            if (index < 0 || index >= this.size) {
                throw new IndexOutOfBoundsException(CopyOnWriteArrayList.outOfBounds(index, this.size));
            }
        }

        private void rangeCheckForAdd(int index) {
            if (index < 0 || index > this.size) {
                throw new IndexOutOfBoundsException(CopyOnWriteArrayList.outOfBounds(index, this.size));
            }
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            Object[] es;
            int offset;
            int size;
            synchronized (CopyOnWriteArrayList.this.lock) {
                es = getArrayChecked();
                offset = this.offset;
                size = this.size;
            }
            return Arrays.copyOfRange(es, offset, offset + size);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            Object[] arrayChecked;
            int i;
            int i2;
            synchronized (CopyOnWriteArrayList.this.lock) {
                arrayChecked = getArrayChecked();
                i = this.offset;
                i2 = this.size;
            }
            if (tArr.length < i2) {
                return (T[]) Arrays.copyOfRange(arrayChecked, i, i + i2, tArr.getClass());
            }
            System.arraycopy(arrayChecked, i, tArr, 0, i2);
            if (tArr.length > i2) {
                tArr[i2] = null;
            }
            return tArr;
        }

        @Override // java.util.List
        public int indexOf(Object o) {
            Object[] es;
            int offset;
            int size;
            synchronized (CopyOnWriteArrayList.this.lock) {
                es = getArrayChecked();
                offset = this.offset;
                size = this.size;
            }
            int i = CopyOnWriteArrayList.indexOfRange(o, es, offset, offset + size);
            if (i == -1) {
                return -1;
            }
            return i - offset;
        }

        @Override // java.util.List
        public int lastIndexOf(Object o) {
            Object[] es;
            int offset;
            int size;
            synchronized (CopyOnWriteArrayList.this.lock) {
                es = getArrayChecked();
                offset = this.offset;
                size = this.size;
            }
            int i = CopyOnWriteArrayList.lastIndexOfRange(o, es, offset, offset + size);
            if (i == -1) {
                return -1;
            }
            return i - offset;
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return indexOf(o) >= 0;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection<?> c) {
            Object[] es;
            int offset;
            int size;
            synchronized (CopyOnWriteArrayList.this.lock) {
                es = getArrayChecked();
                offset = this.offset;
                size = this.size;
            }
            for (Object o : c) {
                if (CopyOnWriteArrayList.indexOfRange(o, es, offset, offset + size) < 0) {
                    return false;
                }
            }
            return true;
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return size() == 0;
        }

        public String toString() {
            return Arrays.toString(toArray());
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public int hashCode() {
            Object[] es;
            int offset;
            int size;
            synchronized (CopyOnWriteArrayList.this.lock) {
                es = getArrayChecked();
                offset = this.offset;
                size = this.size;
            }
            return CopyOnWriteArrayList.hashCodeOfRange(es, offset, offset + size);
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public boolean equals(Object o) {
            Object[] es;
            int offset;
            int size;
            if (o == this) {
                return true;
            }
            if (!(o instanceof List)) {
                return false;
            }
            Iterator<E> it = ((List) o).iterator();
            synchronized (CopyOnWriteArrayList.this.lock) {
                es = getArrayChecked();
                offset = this.offset;
                size = this.size;
            }
            int end = offset + size;
            for (int i = offset; i < end; i++) {
                if (!it.hasNext() || !Objects.equals(es[i], it.next())) {
                    return false;
                }
            }
            return true ^ it.hasNext();
        }

        @Override // java.util.List
        public E set(int i, E e) {
            E e2;
            synchronized (CopyOnWriteArrayList.this.lock) {
                rangeCheck(i);
                checkForComodification();
                e2 = (E) CopyOnWriteArrayList.this.set(this.offset + i, e);
                this.expectedArray = CopyOnWriteArrayList.this.getArray();
            }
            return e2;
        }

        @Override // java.util.List
        public E get(int i) {
            E e;
            synchronized (CopyOnWriteArrayList.this.lock) {
                rangeCheck(i);
                checkForComodification();
                e = (E) CopyOnWriteArrayList.this.get(this.offset + i);
            }
            return e;
        }

        @Override // java.util.List, java.util.SequencedCollection
        public E getFirst() {
            E e;
            synchronized (CopyOnWriteArrayList.this.lock) {
                if (this.size == 0) {
                    throw new NoSuchElementException();
                }
                e = (E) get(0);
            }
            return e;
        }

        @Override // java.util.List, java.util.SequencedCollection
        public E getLast() {
            E e;
            synchronized (CopyOnWriteArrayList.this.lock) {
                if (this.size == 0) {
                    throw new NoSuchElementException();
                }
                e = (E) get(this.size - 1);
            }
            return e;
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public int size() {
            int i;
            synchronized (CopyOnWriteArrayList.this.lock) {
                checkForComodification();
                i = this.size;
            }
            return i;
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(E element) {
            synchronized (CopyOnWriteArrayList.this.lock) {
                checkForComodification();
                CopyOnWriteArrayList.this.add(this.offset + this.size, element);
                this.expectedArray = CopyOnWriteArrayList.this.getArray();
                this.size++;
            }
            return true;
        }

        @Override // java.util.List
        public void add(int index, E element) {
            synchronized (CopyOnWriteArrayList.this.lock) {
                checkForComodification();
                rangeCheckForAdd(index);
                CopyOnWriteArrayList.this.add(this.offset + index, element);
                this.expectedArray = CopyOnWriteArrayList.this.getArray();
                this.size++;
            }
        }

        @Override // java.util.List, java.util.SequencedCollection
        public void addFirst(E e) {
            add(0, e);
        }

        @Override // java.util.List, java.util.SequencedCollection
        public void addLast(E e) {
            synchronized (CopyOnWriteArrayList.this.lock) {
                add(this.size, e);
            }
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<? extends E> c) {
            boolean modified;
            synchronized (CopyOnWriteArrayList.this.lock) {
                Object[] oldArray = getArrayChecked();
                modified = CopyOnWriteArrayList.this.addAll(this.offset + this.size, c);
                int i = this.size;
                Object[] array = CopyOnWriteArrayList.this.getArray();
                this.expectedArray = array;
                this.size = i + (array.length - oldArray.length);
            }
            return modified;
        }

        @Override // java.util.List
        public boolean addAll(int index, Collection<? extends E> c) {
            boolean modified;
            synchronized (CopyOnWriteArrayList.this.lock) {
                rangeCheckForAdd(index);
                Object[] oldArray = getArrayChecked();
                modified = CopyOnWriteArrayList.this.addAll(this.offset + index, c);
                int i = this.size;
                Object[] array = CopyOnWriteArrayList.this.getArray();
                this.expectedArray = array;
                this.size = i + (array.length - oldArray.length);
            }
            return modified;
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public void clear() {
            synchronized (CopyOnWriteArrayList.this.lock) {
                checkForComodification();
                CopyOnWriteArrayList.this.removeRange(this.offset, this.offset + this.size);
                this.expectedArray = CopyOnWriteArrayList.this.getArray();
                this.size = 0;
            }
        }

        @Override // java.util.List
        public E remove(int i) {
            E e;
            synchronized (CopyOnWriteArrayList.this.lock) {
                rangeCheck(i);
                checkForComodification();
                e = (E) CopyOnWriteArrayList.this.remove(this.offset + i);
                this.expectedArray = CopyOnWriteArrayList.this.getArray();
                this.size--;
            }
            return e;
        }

        @Override // java.util.List, java.util.SequencedCollection
        public E removeFirst() {
            E e;
            synchronized (CopyOnWriteArrayList.this.lock) {
                if (this.size == 0) {
                    throw new NoSuchElementException();
                }
                e = (E) remove(0);
            }
            return e;
        }

        @Override // java.util.List, java.util.SequencedCollection
        public E removeLast() {
            E e;
            synchronized (CopyOnWriteArrayList.this.lock) {
                if (this.size == 0) {
                    throw new NoSuchElementException();
                }
                e = (E) remove(this.size - 1);
            }
            return e;
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            synchronized (CopyOnWriteArrayList.this.lock) {
                checkForComodification();
                int index = indexOf(o);
                if (index == -1) {
                    return false;
                }
                remove(index);
                return true;
            }
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return listIterator(0);
        }

        @Override // java.util.List
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.List
        public ListIterator<E> listIterator(int index) {
            COWSubListIterator cOWSubListIterator;
            synchronized (CopyOnWriteArrayList.this.lock) {
                checkForComodification();
                rangeCheckForAdd(index);
                cOWSubListIterator = new COWSubListIterator(CopyOnWriteArrayList.this, index, this.offset, this.size);
            }
            return cOWSubListIterator;
        }

        @Override // java.util.List
        public List<E> subList(int fromIndex, int toIndex) {
            COWSubList cOWSubList;
            synchronized (CopyOnWriteArrayList.this.lock) {
                checkForComodification();
                if (fromIndex < 0 || toIndex > this.size || fromIndex > toIndex) {
                    throw new IndexOutOfBoundsException();
                }
                cOWSubList = new COWSubList(this.expectedArray, this.offset + fromIndex, toIndex - fromIndex);
            }
            return cOWSubList;
        }

        @Override // java.lang.Iterable
        public void forEach(Consumer<? super E> consumer) {
            Object[] arrayChecked;
            int i;
            int i2;
            Objects.requireNonNull(consumer);
            synchronized (CopyOnWriteArrayList.this.lock) {
                arrayChecked = getArrayChecked();
                i = this.offset;
                i2 = this.size + i;
            }
            while (i < i2) {
                consumer.accept((Object) CopyOnWriteArrayList.elementAt(arrayChecked, i));
                i++;
            }
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator<E> operator) {
            synchronized (CopyOnWriteArrayList.this.lock) {
                checkForComodification();
                CopyOnWriteArrayList.this.replaceAllRange(operator, this.offset, this.offset + this.size);
                this.expectedArray = CopyOnWriteArrayList.this.getArray();
            }
        }

        @Override // java.util.List
        public void sort(Comparator<? super E> c) {
            synchronized (CopyOnWriteArrayList.this.lock) {
                checkForComodification();
                CopyOnWriteArrayList.this.sortRange(c, this.offset, this.offset + this.size);
                this.expectedArray = CopyOnWriteArrayList.this.getArray();
            }
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(final Collection<?> c) {
            Objects.requireNonNull(c);
            return bulkRemove(new Predicate() { // from class: java.util.concurrent.CopyOnWriteArrayList$COWSubList$$ExternalSyntheticLambda0
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    boolean contains;
                    contains = Collection.this.contains(obj);
                    return contains;
                }
            });
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(final Collection<?> c) {
            Objects.requireNonNull(c);
            return bulkRemove(new Predicate() { // from class: java.util.concurrent.CopyOnWriteArrayList$COWSubList$$ExternalSyntheticLambda1
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return CopyOnWriteArrayList.COWSubList.lambda$retainAll$1(Collection.this, obj);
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

        private boolean bulkRemove(Predicate<? super E> filter) {
            boolean modified;
            synchronized (CopyOnWriteArrayList.this.lock) {
                Object[] oldArray = getArrayChecked();
                modified = CopyOnWriteArrayList.this.bulkRemove(filter, this.offset, this.offset + this.size);
                int i = this.size;
                Object[] array = CopyOnWriteArrayList.this.getArray();
                this.expectedArray = array;
                this.size = i + (array.length - oldArray.length);
            }
            return modified;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Spliterator<E> spliterator() {
            Spliterator<E> spliterator;
            synchronized (CopyOnWriteArrayList.this.lock) {
                spliterator = Spliterators.spliterator(getArrayChecked(), this.offset, this.offset + this.size, 1040);
            }
            return spliterator;
        }

        @Override // java.util.List, java.util.SequencedCollection
        public List<E> reversed() {
            return new Reversed(this, CopyOnWriteArrayList.this.lock);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class COWSubListIterator<E> implements ListIterator<E> {
        private final ListIterator<E> it;
        private final int offset;
        private final int size;

        COWSubListIterator(List<E> l, int index, int offset, int size) {
            this.offset = offset;
            this.size = size;
            this.it = l.listIterator(index + offset);
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return nextIndex() < this.size;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            if (hasNext()) {
                return this.it.next();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return previousIndex() >= 0;
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (hasPrevious()) {
                return this.it.previous();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.it.nextIndex() - this.offset;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.it.previousIndex() - this.offset;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            while (hasNext()) {
                consumer.accept(this.it.next());
            }
        }
    }

    @Override // java.util.List, java.util.SequencedCollection
    public List<E> reversed() {
        return new Reversed(this, this.lock);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Reversed<E> implements List<E>, RandomAccess {
        final List<E> base;
        final Object lock;

        Reversed(List<E> base, Object lock) {
            this.base = base;
            this.lock = lock;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public class DescendingIterator implements Iterator<E> {
            final ListIterator<E> it;

            DescendingIterator() {
                synchronized (Reversed.this.lock) {
                    this.it = Reversed.this.base.listIterator(Reversed.this.base.size());
                }
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.it.hasPrevious();
            }

            @Override // java.util.Iterator
            public E next() {
                return this.it.previous();
            }

            @Override // java.util.Iterator
            public void remove() {
                this.it.remove();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public class DescendingListIterator implements ListIterator<E> {
            final ListIterator<E> it;
            final int size;

            DescendingListIterator(int pos) {
                synchronized (Reversed.this.lock) {
                    this.size = Reversed.this.base.size();
                    if (pos < 0 || pos > this.size) {
                        throw new IndexOutOfBoundsException();
                    }
                    this.it = Reversed.this.base.listIterator(this.size - pos);
                }
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                return this.it.hasPrevious();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public E next() {
                return this.it.previous();
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.it.hasNext();
            }

            @Override // java.util.ListIterator
            public E previous() {
                return this.it.next();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.size - this.it.nextIndex();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return nextIndex() - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.ListIterator
            public void set(E e) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.ListIterator
            public void add(E e) {
                throw new UnsupportedOperationException();
            }
        }

        @Override // java.lang.Iterable
        public void forEach(Consumer<? super E> action) {
            Iterator<E> it = iterator();
            while (it.hasNext()) {
                E e = it.next();
                action.accept(e);
            }
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new DescendingIterator();
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        public Spliterator<E> spliterator() {
            return Spliterators.spliterator(this, 16);
        }

        @Override // java.util.List, java.util.Collection
        public boolean add(E e) {
            this.base.add(0, e);
            return true;
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<? extends E> c) {
            Object[] array = c.toArray();
            if (array.length <= 0) {
                return false;
            }
            ArraysSupport.reverse(array);
            this.base.addAll(0, Arrays.asList(array));
            return true;
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public void clear() {
            this.base.clear();
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return this.base.contains(o);
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(Collection<?> c) {
            return this.base.containsAll(c);
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof List)) {
                return false;
            }
            ListIterator<E> e1 = listIterator();
            ListIterator<E> listIterator = ((List) o).listIterator();
            while (e1.hasNext() && listIterator.hasNext()) {
                E o1 = e1.next();
                Object o2 = listIterator.next();
                if (o1 == null) {
                    if (o2 != null) {
                        return false;
                    }
                } else if (!o1.equals(o2)) {
                    return false;
                }
            }
            return (e1.hasNext() || listIterator.hasNext()) ? false : true;
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public int hashCode() {
            int hashCode = 1;
            Iterator<E> it = iterator();
            while (it.hasNext()) {
                E e = it.next();
                hashCode = (hashCode * 31) + (e == null ? 0 : e.hashCode());
            }
            return hashCode;
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.base.isEmpty();
        }

        @Override // java.util.Collection
        public Stream<E> parallelStream() {
            return StreamSupport.stream(spliterator(), true);
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            synchronized (this.lock) {
                int index = indexOf(o);
                if (index == -1) {
                    return false;
                }
                remove(index);
                return true;
            }
        }

        @Override // java.util.List, java.util.Collection
        public boolean removeAll(Collection<?> c) {
            return this.base.removeAll(c);
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<?> c) {
            return this.base.retainAll(c);
        }

        @Override // java.util.List, java.util.Collection, java.util.Set
        public int size() {
            return this.base.size();
        }

        @Override // java.util.Collection
        public Stream<E> stream() {
            return StreamSupport.stream(spliterator(), false);
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return ArraysSupport.reverse(this.base.toArray());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ Object[] lambda$toArray$0(Object[] a, int i) {
            return (Object[]) Array.newInstance(a.getClass().getComponentType(), i);
        }

        @Override // java.util.List, java.util.Collection
        public <T> T[] toArray(final T[] tArr) {
            return (T[]) toArray(new IntFunction() { // from class: java.util.concurrent.CopyOnWriteArrayList$Reversed$$ExternalSyntheticLambda0
                @Override // java.util.function.IntFunction
                public final Object apply(int i) {
                    return CopyOnWriteArrayList.Reversed.lambda$toArray$0(tArr, i);
                }
            });
        }

        @Override // java.util.Collection
        public <T> T[] toArray(IntFunction<T[]> intFunction) {
            return (T[]) ArraysSupport.reverse(this.base.toArray(intFunction));
        }

        public String toString() {
            Iterator<E> it = iterator();
            if (!it.hasNext()) {
                return "[]";
            }
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            while (true) {
                E e = it.next();
                sb.append(e == this ? "(this Collection)" : e);
                if (!it.hasNext()) {
                    return sb.append(']').toString();
                }
                sb.append(',').append(' ');
            }
        }

        @Override // java.util.List
        public void add(int index, E element) {
            synchronized (this.lock) {
                this.base.add(this.base.size() - index, element);
            }
        }

        @Override // java.util.List, java.util.SequencedCollection
        public void addFirst(E e) {
            this.base.add(e);
        }

        @Override // java.util.List, java.util.SequencedCollection
        public void addLast(E e) {
            this.base.add(0, e);
        }

        @Override // java.util.List
        public boolean addAll(int index, Collection<? extends E> c) {
            Object[] array = c.toArray();
            if (array.length > 0) {
                ArraysSupport.reverse(array);
                synchronized (this.lock) {
                    this.base.addAll(this.base.size() - index, Arrays.asList(array));
                }
                return true;
            }
            return false;
        }

        @Override // java.util.List
        public E get(int i) {
            E e;
            synchronized (this.lock) {
                e = this.base.get((this.base.size() - i) - 1);
            }
            return e;
        }

        @Override // java.util.List, java.util.SequencedCollection
        public E getFirst() {
            E e;
            synchronized (this.lock) {
                int size = this.base.size();
                if (size == 0) {
                    throw new NoSuchElementException();
                }
                e = this.base.get(size - 1);
            }
            return e;
        }

        @Override // java.util.List, java.util.SequencedCollection
        public E getLast() {
            E e;
            synchronized (this.lock) {
                if (this.base.size() == 0) {
                    throw new NoSuchElementException();
                }
                e = this.base.get(0);
            }
            return e;
        }

        @Override // java.util.List
        public int indexOf(Object o) {
            int i;
            synchronized (this.lock) {
                int i2 = this.base.lastIndexOf(o);
                i = -1;
                if (i2 != -1) {
                    i = (this.base.size() - i2) - 1;
                }
            }
            return i;
        }

        @Override // java.util.List
        public int lastIndexOf(Object o) {
            int i;
            synchronized (this.lock) {
                int i2 = this.base.indexOf(o);
                i = -1;
                if (i2 != -1) {
                    i = (this.base.size() - i2) - 1;
                }
            }
            return i;
        }

        @Override // java.util.List
        public ListIterator<E> listIterator() {
            return new DescendingListIterator(0);
        }

        @Override // java.util.List
        public ListIterator<E> listIterator(int index) {
            return new DescendingListIterator(index);
        }

        @Override // java.util.List
        public E remove(int index) {
            E remove;
            synchronized (this.lock) {
                remove = this.base.remove((this.base.size() - index) - 1);
            }
            return remove;
        }

        @Override // java.util.List, java.util.SequencedCollection
        public E removeFirst() {
            E remove;
            synchronized (this.lock) {
                int size = this.base.size();
                if (size == 0) {
                    throw new NoSuchElementException();
                }
                remove = this.base.remove(size - 1);
            }
            return remove;
        }

        @Override // java.util.List, java.util.SequencedCollection
        public E removeLast() {
            E remove;
            synchronized (this.lock) {
                if (this.base.size() == 0) {
                    throw new NoSuchElementException();
                }
                remove = this.base.remove(0);
            }
            return remove;
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate<? super E> filter) {
            return this.base.removeIf(filter);
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator<E> operator) {
            this.base.replaceAll(operator);
        }

        @Override // java.util.List
        public void sort(Comparator<? super E> c) {
            this.base.sort(Collections.reverseOrder(c));
        }

        @Override // java.util.List
        public E set(int index, E element) {
            E e;
            synchronized (this.lock) {
                e = this.base.set((this.base.size() - index) - 1, element);
            }
            return e;
        }

        @Override // java.util.List
        public List<E> subList(int fromIndex, int toIndex) {
            Reversed reversed;
            synchronized (this.lock) {
                int size = this.base.size();
                List<E> sub = this.base.subList(size - toIndex, size - fromIndex);
                reversed = new Reversed(sub, this.lock);
            }
            return reversed;
        }

        @Override // java.util.List, java.util.SequencedCollection
        public List<E> reversed() {
            return this.base;
        }
    }

    private void resetLock() {
        Field lockField = (Field) AccessController.doPrivileged(new PrivilegedAction() { // from class: java.util.concurrent.CopyOnWriteArrayList$$ExternalSyntheticLambda1
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return CopyOnWriteArrayList.lambda$resetLock$2();
            }
        });
        try {
            lockField.set(this, new Object());
        } catch (IllegalAccessException e) {
            throw new Error(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ Field lambda$resetLock$2() {
        try {
            Field f = CopyOnWriteArrayList.class.getDeclaredField("lock");
            f.setAccessible(true);
            return f;
        } catch (ReflectiveOperationException e) {
            throw new Error(e);
        }
    }
}
