package java.util;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import jdk.internal.access.JavaUtilCollectionAccess;
import jdk.internal.access.SharedSecrets;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ImmutableCollections {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object EMPTY;
    static final ListN<?> EMPTY_LIST;
    static final ListN<?> EMPTY_LIST_NULLS;
    static final MapN<?, ?> EMPTY_MAP;
    static final SetN<?> EMPTY_SET;
    static final int EXPAND_FACTOR = 2;
    private static final boolean REVERSE;
    private static final long SALT32L;

    static {
        long seed = System.nanoTime();
        SALT32L = ((int) ((2611923443488327891L * seed) >> 16)) & 4294967295L;
        long j = SALT32L & 1;
        boolean z = true;
        boolean z2 = $assertionsDisabled;
        REVERSE = j == 0;
        EMPTY = new Object();
        EMPTY_LIST = new ListN<>(new Object[0], z2);
        EMPTY_LIST_NULLS = new ListN<>(new Object[0], z);
        EMPTY_SET = new SetN<>(new Object[0]);
        EMPTY_MAP = new MapN<>(new Object[0]);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static class Access {
        Access() {
        }

        static {
            SharedSecrets.setJavaUtilCollectionAccess(new JavaUtilCollectionAccess() { // from class: java.util.ImmutableCollections.Access.1
                @Override // jdk.internal.access.JavaUtilCollectionAccess
                public <E> List<E> listFromTrustedArray(Object[] array) {
                    return ImmutableCollections.listFromTrustedArray(array);
                }

                @Override // jdk.internal.access.JavaUtilCollectionAccess
                public <E> List<E> listFromTrustedArrayNullsAllowed(Object[] array) {
                    return ImmutableCollections.listFromTrustedArrayNullsAllowed(array);
                }
            });
        }
    }

    private ImmutableCollections() {
    }

    static UnsupportedOperationException uoe() {
        return new UnsupportedOperationException();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static abstract class AbstractImmutableCollection<E> extends AbstractCollection<E> {
        AbstractImmutableCollection() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(E e) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends E> c) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate<? super E> filter) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> c) {
            throw ImmutableCollections.uoe();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> List<E> listCopy(Collection<? extends E> coll) {
        if ((coll instanceof List12) || ((coll instanceof ListN) && !((ListN) coll).allowNulls)) {
            return (List) coll;
        }
        return List.of(coll.toArray());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeVarargs
    public static <E> List<E> listFromArray(E... input) {
        Object[] objArr = new Object[input.length];
        for (int i = 0; i < input.length; i++) {
            objArr[i] = Objects.requireNonNull(input[i]);
        }
        return new ListN(objArr, $assertionsDisabled);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> List<E> listFromTrustedArray(Object... input) {
        boolean z = $assertionsDisabled;
        for (Object o : input) {
            Objects.requireNonNull(o);
        }
        switch (input.length) {
            case 0:
                return EMPTY_LIST;
            case 1:
                return new List12(input[0]);
            case 2:
                return new List12(input[0], input[1]);
            default:
                return new ListN(input, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <E> List<E> listFromTrustedArrayNullsAllowed(Object... input) {
        if (input.length == 0) {
            return EMPTY_LIST_NULLS;
        }
        return new ListN(input, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class AbstractImmutableList<E> extends AbstractImmutableCollection<E> implements List<E>, RandomAccess {
        AbstractImmutableList() {
        }

        @Override // java.util.List
        public void add(int index, E element) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.List
        public boolean addAll(int index, Collection<? extends E> c) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.List
        public E remove(int index) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator<E> operator) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.List
        public E set(int index, E element) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.List
        public void sort(Comparator<? super E> c) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.List
        public List<E> subList(int fromIndex, int toIndex) {
            int size = size();
            subListRangeCheck(fromIndex, toIndex, size);
            return SubList.fromList(this, fromIndex, toIndex);
        }

        static void subListRangeCheck(int fromIndex, int toIndex, int size) {
            if (fromIndex < 0) {
                throw new IndexOutOfBoundsException("fromIndex = " + fromIndex);
            }
            if (toIndex > size) {
                throw new IndexOutOfBoundsException("toIndex = " + toIndex);
            }
            if (fromIndex > toIndex) {
                throw new IllegalArgumentException("fromIndex(" + fromIndex + ") > toIndex(" + toIndex + ")");
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new ListItr(this, size());
        }

        @Override // java.util.List
        public ListIterator<E> listIterator() {
            return listIterator(0);
        }

        @Override // java.util.List
        public ListIterator<E> listIterator(int index) {
            int size = size();
            if (index < 0 || index > size) {
                throw outOfBounds(index);
            }
            return new ListItr(this, size, index);
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof List)) {
                return ImmutableCollections.$assertionsDisabled;
            }
            Iterator<E> it = ((List) o).iterator();
            int s = size();
            for (int i = 0; i < s; i++) {
                if (!it.hasNext() || !Objects.equals(get(i), it.next())) {
                    return ImmutableCollections.$assertionsDisabled;
                }
            }
            return true ^ it.hasNext();
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            int hash = 1;
            int s = size();
            for (int i = 0; i < s; i++) {
                hash = (hash * 31) + Objects.hashCode(get(i));
            }
            return hash;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            if (indexOf(o) >= 0) {
                return true;
            }
            return ImmutableCollections.$assertionsDisabled;
        }

        IndexOutOfBoundsException outOfBounds(int index) {
            return new IndexOutOfBoundsException("Index: " + index + " Size: " + size());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class ListItr<E> implements ListIterator<E> {
        private int cursor;
        private final boolean isListIterator;
        private final List<E> list;
        private final int size;

        ListItr(List<E> list, int size) {
            this.list = list;
            this.size = size;
            this.cursor = 0;
            this.isListIterator = ImmutableCollections.$assertionsDisabled;
        }

        ListItr(List<E> list, int size, int index) {
            this.list = list;
            this.size = size;
            this.cursor = index;
            this.isListIterator = true;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            if (this.cursor != this.size) {
                return true;
            }
            return ImmutableCollections.$assertionsDisabled;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            try {
                int i = this.cursor;
                E next = this.list.get(i);
                this.cursor = i + 1;
                return next;
            } catch (IndexOutOfBoundsException e) {
                throw new NoSuchElementException();
            }
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            if (!this.isListIterator) {
                throw ImmutableCollections.uoe();
            }
            if (this.cursor != 0) {
                return true;
            }
            return ImmutableCollections.$assertionsDisabled;
        }

        @Override // java.util.ListIterator
        public E previous() {
            if (!this.isListIterator) {
                throw ImmutableCollections.uoe();
            }
            try {
                int i = this.cursor - 1;
                E previous = this.list.get(i);
                this.cursor = i;
                return previous;
            } catch (IndexOutOfBoundsException e) {
                throw new NoSuchElementException();
            }
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            if (!this.isListIterator) {
                throw ImmutableCollections.uoe();
            }
            return this.cursor;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            if (!this.isListIterator) {
                throw ImmutableCollections.uoe();
            }
            return this.cursor - 1;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            throw ImmutableCollections.uoe();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class SubList<E> extends AbstractImmutableList<E> implements RandomAccess {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final int offset;
        private final AbstractImmutableList<E> root;
        private final int size;

        private SubList(AbstractImmutableList<E> root, int offset, int size) {
            this.root = root;
            this.offset = offset;
            this.size = size;
        }

        static <E> SubList<E> fromSubList(SubList<E> parent, int fromIndex, int toIndex) {
            return new SubList<>(((SubList) parent).root, ((SubList) parent).offset + fromIndex, toIndex - fromIndex);
        }

        static <E> SubList<E> fromList(AbstractImmutableList<E> list, int fromIndex, int toIndex) {
            return new SubList<>(list, fromIndex, toIndex - fromIndex);
        }

        @Override // java.util.List
        public E get(int index) {
            Objects.checkIndex(index, this.size);
            return this.root.get(this.offset + index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.size;
        }

        @Override // java.util.ImmutableCollections.AbstractImmutableList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new ListItr(this, size());
        }

        @Override // java.util.ImmutableCollections.AbstractImmutableList, java.util.List
        public ListIterator<E> listIterator(int index) {
            rangeCheck(index);
            return new ListItr(this, size(), index);
        }

        @Override // java.util.ImmutableCollections.AbstractImmutableList, java.util.List
        public List<E> subList(int fromIndex, int toIndex) {
            subListRangeCheck(fromIndex, toIndex, this.size);
            return fromSubList(this, fromIndex, toIndex);
        }

        private void rangeCheck(int index) {
            if (index < 0 || index > this.size) {
                throw outOfBounds(index);
            }
        }

        private boolean allowNulls() {
            if ((this.root instanceof ListN) && ((ListN) this.root).allowNulls) {
                return true;
            }
            return ImmutableCollections.$assertionsDisabled;
        }

        @Override // java.util.List
        public int indexOf(Object o) {
            if (!allowNulls() && o == null) {
                throw new NullPointerException();
            }
            int s = size();
            for (int i = 0; i < s; i++) {
                if (Objects.equals(o, get(i))) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.List
        public int lastIndexOf(Object o) {
            if (!allowNulls() && o == null) {
                throw new NullPointerException();
            }
            for (int i = size() - 1; i >= 0; i--) {
                if (Objects.equals(o, get(i))) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            Object[] array = new Object[this.size];
            for (int i = 0; i < this.size; i++) {
                array[i] = get(i);
            }
            return array;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            Object[] objArr = tArr.length >= this.size ? tArr : (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.size));
            for (int i = 0; i < this.size; i++) {
                objArr[i] = get(i);
            }
            if (objArr.length > this.size) {
                objArr[this.size] = null;
            }
            return (T[]) objArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class List12<E> extends AbstractImmutableList<E> implements Serializable {
        private final E e0;
        private final Object e1;

        /* JADX INFO: Access modifiers changed from: package-private */
        public List12(E e) {
            this.e0 = (E) Objects.requireNonNull(e);
            this.e1 = ImmutableCollections.EMPTY;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public List12(E e, E e2) {
            this.e0 = (E) Objects.requireNonNull(e);
            this.e1 = Objects.requireNonNull(e2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.e1 != ImmutableCollections.EMPTY ? 2 : 1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return ImmutableCollections.$assertionsDisabled;
        }

        @Override // java.util.List
        public E get(int i) {
            if (i == 0) {
                return this.e0;
            }
            if (i == 1 && this.e1 != ImmutableCollections.EMPTY) {
                return (E) this.e1;
            }
            throw outOfBounds(i);
        }

        @Override // java.util.List
        public int indexOf(Object o) {
            Objects.requireNonNull(o);
            if (o.equals(this.e0)) {
                return 0;
            }
            if (this.e1 != ImmutableCollections.EMPTY && o.equals(this.e1)) {
                return 1;
            }
            return -1;
        }

        @Override // java.util.List
        public int lastIndexOf(Object o) {
            Objects.requireNonNull(o);
            if (this.e1 != ImmutableCollections.EMPTY && o.equals(this.e1)) {
                return 1;
            }
            if (o.equals(this.e0)) {
                return 0;
            }
            return -1;
        }

        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            throw new InvalidObjectException("not serial proxy");
        }

        private Object writeReplace() {
            if (this.e1 == ImmutableCollections.EMPTY) {
                return new CollSer(1, this.e0);
            }
            return new CollSer(1, this.e0, this.e1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            if (this.e1 == ImmutableCollections.EMPTY) {
                return new Object[]{this.e0};
            }
            return new Object[]{this.e0, this.e1};
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            int size = size();
            Object[] objArr = tArr.length >= size ? tArr : (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            objArr[0] = this.e0;
            if (size == 2) {
                objArr[1] = this.e1;
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return (T[]) objArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class ListN<E> extends AbstractImmutableList<E> implements Serializable {
        private final boolean allowNulls;
        private final E[] elements;

        private ListN(E[] elements, boolean allowNulls) {
            this.elements = elements;
            this.allowNulls = allowNulls;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            if (this.elements.length == 0) {
                return true;
            }
            return ImmutableCollections.$assertionsDisabled;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.elements.length;
        }

        @Override // java.util.List
        public E get(int index) {
            return this.elements[index];
        }

        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            throw new InvalidObjectException("not serial proxy");
        }

        private Object writeReplace() {
            return new CollSer(this.allowNulls ? 4 : 1, this.elements);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return Arrays.copyOf(this.elements, this.elements.length);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            int length = this.elements.length;
            if (tArr.length < length) {
                return (T[]) Arrays.copyOf(this.elements, length, tArr.getClass());
            }
            System.arraycopy(this.elements, 0, tArr, 0, length);
            if (tArr.length > length) {
                tArr[length] = null;
            }
            return tArr;
        }

        @Override // java.util.List
        public int indexOf(Object o) {
            if (!this.allowNulls && o == null) {
                throw new NullPointerException();
            }
            Object[] es = this.elements;
            for (int i = 0; i < es.length; i++) {
                if (Objects.equals(o, es[i])) {
                    return i;
                }
            }
            return -1;
        }

        @Override // java.util.List
        public int lastIndexOf(Object o) {
            if (!this.allowNulls && o == null) {
                throw new NullPointerException();
            }
            Object[] es = this.elements;
            for (int i = es.length - 1; i >= 0; i--) {
                if (Objects.equals(o, es[i])) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class AbstractImmutableSet<E> extends AbstractImmutableCollection<E> implements Set<E> {
        @Override // java.util.Collection, java.util.Set
        public abstract int hashCode();

        AbstractImmutableSet() {
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Set)) {
                return ImmutableCollections.$assertionsDisabled;
            }
            Collection<?> c = (Collection) o;
            if (c.size() != size()) {
                return ImmutableCollections.$assertionsDisabled;
            }
            for (Object e : c) {
                if (e == null || !contains(e)) {
                    return ImmutableCollections.$assertionsDisabled;
                }
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Set12<E> extends AbstractImmutableSet<E> implements Serializable {
        private final E e0;
        private final Object e1;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Set12(E e) {
            this.e0 = (E) Objects.requireNonNull(e);
            this.e1 = ImmutableCollections.EMPTY;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public Set12(E e0, E e1) {
            if (e0.equals(Objects.requireNonNull(e1))) {
                throw new IllegalArgumentException("duplicate element: " + ((Object) e0));
            }
            this.e0 = e0;
            this.e1 = e1;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.e1 == ImmutableCollections.EMPTY ? 1 : 2;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return ImmutableCollections.$assertionsDisabled;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            if (o.equals(this.e0) || this.e1.equals(o)) {
                return true;
            }
            return ImmutableCollections.$assertionsDisabled;
        }

        @Override // java.util.ImmutableCollections.AbstractImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.e0.hashCode() + (this.e1 == ImmutableCollections.EMPTY ? 0 : this.e1.hashCode());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new Iterator<E>() { // from class: java.util.ImmutableCollections.Set12.1
                private int idx;

                {
                    this.idx = Set12.this.e1 == ImmutableCollections.EMPTY ? 1 : 2;
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.idx > 0) {
                        return true;
                    }
                    return ImmutableCollections.$assertionsDisabled;
                }

                @Override // java.util.Iterator
                public E next() {
                    if (this.idx == 1) {
                        this.idx = 0;
                        return (ImmutableCollections.REVERSE || Set12.this.e1 == ImmutableCollections.EMPTY) ? (E) Set12.this.e0 : (E) Set12.this.e1;
                    }
                    if (this.idx == 2) {
                        this.idx = 1;
                        return ImmutableCollections.REVERSE ? (E) Set12.this.e1 : (E) Set12.this.e0;
                    }
                    throw new NoSuchElementException();
                }
            };
        }

        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            throw new InvalidObjectException("not serial proxy");
        }

        private Object writeReplace() {
            if (this.e1 == ImmutableCollections.EMPTY) {
                return new CollSer(2, this.e0);
            }
            return new CollSer(2, this.e0, this.e1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            if (this.e1 == ImmutableCollections.EMPTY) {
                return new Object[]{this.e0};
            }
            if (ImmutableCollections.REVERSE) {
                return new Object[]{this.e1, this.e0};
            }
            return new Object[]{this.e0, this.e1};
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            int size = size();
            Object[] objArr = tArr.length >= size ? tArr : (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), size));
            if (size == 1) {
                objArr[0] = this.e0;
            } else if (ImmutableCollections.REVERSE) {
                objArr[0] = this.e1;
                objArr[1] = this.e0;
            } else {
                objArr[0] = this.e0;
                objArr[1] = this.e1;
            }
            if (objArr.length > size) {
                objArr[size] = null;
            }
            return (T[]) objArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class SetN<E> extends AbstractImmutableSet<E> implements Serializable {
        final E[] elements;
        final int size;

        /* JADX INFO: Access modifiers changed from: package-private */
        @SafeVarargs
        public SetN(E... eArr) {
            this.size = eArr.length;
            this.elements = (E[]) new Object[eArr.length * 2];
            for (E e : eArr) {
                int probe = probe(e);
                if (probe >= 0) {
                    throw new IllegalArgumentException("duplicate element: " + ((Object) e));
                }
                this.elements[-(probe + 1)] = e;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            if (this.size == 0) {
                return true;
            }
            return ImmutableCollections.$assertionsDisabled;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            Objects.requireNonNull(o);
            if (this.size <= 0 || probe(o) < 0) {
                return ImmutableCollections.$assertionsDisabled;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public final class SetNIterator implements Iterator<E> {
            private int idx;
            private int remaining;

            SetNIterator() {
                this.remaining = SetN.this.size;
                this.idx = (int) ((ImmutableCollections.SALT32L * SetN.this.elements.length) >>> 32);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.remaining > 0) {
                    return true;
                }
                return ImmutableCollections.$assertionsDisabled;
            }

            @Override // java.util.Iterator
            public E next() {
                E element;
                if (this.remaining > 0) {
                    int idx = this.idx;
                    int len = SetN.this.elements.length;
                    do {
                        if (ImmutableCollections.REVERSE) {
                            idx++;
                            if (idx >= len) {
                                idx = 0;
                            }
                        } else {
                            idx--;
                            if (idx < 0) {
                                idx = len - 1;
                            }
                        }
                        element = SetN.this.elements[idx];
                    } while (element == null);
                    this.idx = idx;
                    this.remaining--;
                    return element;
                }
                throw new NoSuchElementException();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new SetNIterator();
        }

        @Override // java.util.ImmutableCollections.AbstractImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            int h = 0;
            for (E e : this.elements) {
                if (e != null) {
                    h += e.hashCode();
                }
            }
            return h;
        }

        private int probe(Object pe) {
            int idx = Math.floorMod(pe.hashCode(), this.elements.length);
            while (true) {
                E ee = this.elements[idx];
                if (ee == null) {
                    return (-idx) - 1;
                }
                if (pe.equals(ee)) {
                    return idx;
                }
                idx++;
                if (idx == this.elements.length) {
                    idx = 0;
                }
            }
        }

        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            throw new InvalidObjectException("not serial proxy");
        }

        private Object writeReplace() {
            Object[] array = new Object[this.size];
            int dest = 0;
            for (Object o : this.elements) {
                if (o != null) {
                    array[dest] = o;
                    dest++;
                }
            }
            return new CollSer(2, array);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            Object[] array = new Object[this.size];
            Iterator<E> it = iterator();
            for (int i = 0; i < this.size; i++) {
                array[i] = it.next();
            }
            return array;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            Object[] objArr = tArr.length >= this.size ? tArr : (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.size));
            Iterator<E> it = iterator();
            for (int i = 0; i < this.size; i++) {
                objArr[i] = it.next();
            }
            if (objArr.length > this.size) {
                objArr[this.size] = null;
            }
            return (T[]) objArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class AbstractImmutableMap<K, V> extends AbstractMap<K, V> implements Serializable {
        AbstractImmutableMap() {
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Map
        public V compute(K key, BiFunction<? super K, ? super V, ? extends V> rf) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Map
        public V computeIfAbsent(K key, Function<? super K, ? extends V> mf) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Map
        public V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> rf) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Map
        public V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> rf) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K key, V value) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<? extends K, ? extends V> m) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Map
        public V putIfAbsent(K key, V value) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object key) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Map
        public boolean remove(Object key, Object value) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Map
        public V replace(K key, V value) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Map
        public boolean replace(K key, V oldValue, V newValue) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super K, ? super V, ? extends V> f) {
            throw ImmutableCollections.uoe();
        }

        @Override // java.util.Map
        public V getOrDefault(Object key, V defaultValue) {
            V v = get(key);
            if (v != null) {
                return v;
            }
            return defaultValue;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Map1<K, V> extends AbstractImmutableMap<K, V> {
        private final K k0;
        private final V v0;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Map1(K k, V v) {
            this.k0 = (K) Objects.requireNonNull(k);
            this.v0 = (V) Objects.requireNonNull(v);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return Set.of(new KeyValueHolder(this.k0, this.v0));
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object o) {
            if (o.equals(this.k0)) {
                return this.v0;
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object o) {
            return o.equals(this.k0);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object o) {
            return o.equals(this.v0);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return 1;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return ImmutableCollections.$assertionsDisabled;
        }

        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            throw new InvalidObjectException("not serial proxy");
        }

        private Object writeReplace() {
            return new CollSer(3, this.k0, this.v0);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.k0.hashCode() ^ this.v0.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class MapN<K, V> extends AbstractImmutableMap<K, V> {
        final int size;
        final Object[] table;

        /* JADX INFO: Access modifiers changed from: package-private */
        public MapN(Object... input) {
            if ((input.length & 1) != 0) {
                throw new InternalError("length is odd");
            }
            this.size = input.length >> 1;
            int len = input.length * 2;
            this.table = new Object[(len + 1) & (-2)];
            for (int i = 0; i < input.length; i += 2) {
                Object requireNonNull = Objects.requireNonNull(input[i]);
                Object requireNonNull2 = Objects.requireNonNull(input[i + 1]);
                int idx = probe(requireNonNull);
                if (idx >= 0) {
                    throw new IllegalArgumentException("duplicate key: " + requireNonNull);
                }
                int dest = -(idx + 1);
                this.table[dest] = requireNonNull;
                this.table[dest + 1] = requireNonNull2;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object o) {
            Objects.requireNonNull(o);
            if (this.size <= 0 || probe(o) < 0) {
                return ImmutableCollections.$assertionsDisabled;
            }
            return true;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object o) {
            Objects.requireNonNull(o);
            for (int i = 1; i < this.table.length; i += 2) {
                Object v = this.table[i];
                if (v != null && o.equals(v)) {
                    return true;
                }
            }
            return ImmutableCollections.$assertionsDisabled;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            int hash = 0;
            for (int i = 0; i < this.table.length; i += 2) {
                Object k = this.table[i];
                if (k != null) {
                    hash += k.hashCode() ^ this.table[i + 1].hashCode();
                }
            }
            return hash;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object obj) {
            if (this.size == 0) {
                Objects.requireNonNull(obj);
                return null;
            }
            int probe = probe(obj);
            if (probe >= 0) {
                return (V) this.table[probe + 1];
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.size;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            if (this.size == 0) {
                return true;
            }
            return ImmutableCollections.$assertionsDisabled;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        class MapNIterator implements Iterator<Map.Entry<K, V>> {
            private int idx;
            private int remaining;

            MapNIterator() {
                this.remaining = MapN.this.size;
                this.idx = ((int) ((ImmutableCollections.SALT32L * (MapN.this.table.length >> 1)) >>> 32)) << 1;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.remaining > 0) {
                    return true;
                }
                return ImmutableCollections.$assertionsDisabled;
            }

            private int nextIndex() {
                int idx;
                int idx2 = this.idx;
                if (ImmutableCollections.REVERSE) {
                    idx = idx2 + 2;
                    if (idx >= MapN.this.table.length) {
                        idx = 0;
                    }
                } else {
                    idx = idx2 - 2;
                    if (idx < 0) {
                        idx = MapN.this.table.length - 2;
                    }
                }
                this.idx = idx;
                return idx;
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                Object[] objArr;
                int idx;
                if (this.remaining <= 0) {
                    throw new NoSuchElementException();
                }
                do {
                    objArr = MapN.this.table;
                    idx = nextIndex();
                } while (objArr[idx] == null);
                Map.Entry<K, V> e = new KeyValueHolder<>(MapN.this.table[idx], MapN.this.table[idx + 1]);
                this.remaining--;
                return e;
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new AbstractSet<Map.Entry<K, V>>() { // from class: java.util.ImmutableCollections.MapN.1
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    return MapN.this.size;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<Map.Entry<K, V>> iterator() {
                    return new MapNIterator();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public void clear() {
                    throw ImmutableCollections.uoe();
                }
            };
        }

        private int probe(Object pk) {
            int idx = Math.floorMod(pk.hashCode(), this.table.length >> 1) << 1;
            while (true) {
                Object obj = this.table[idx];
                if (obj == null) {
                    return (-idx) - 1;
                }
                if (pk.equals(obj)) {
                    return idx;
                }
                idx += 2;
                if (idx == this.table.length) {
                    idx = 0;
                }
            }
        }

        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            throw new InvalidObjectException("not serial proxy");
        }

        private Object writeReplace() {
            Object[] array = new Object[this.size * 2];
            int len = this.table.length;
            int dest = 0;
            for (int i = 0; i < len; i += 2) {
                if (this.table[i] != null) {
                    int dest2 = dest + 1;
                    array[dest] = this.table[i];
                    dest = dest2 + 1;
                    array[dest2] = this.table[i + 1];
                }
            }
            return new CollSer(3, array);
        }
    }
}
