package java.util;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import jdk.internal.util.ArraysSupport;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ReverseOrderListView<E> implements List<E> {
    final List<E> base;
    final boolean modifiable;

    public static <T> List<T> of(List<T> list, boolean z) {
        if (list instanceof ReverseOrderListView) {
            return (List<T>) ((ReverseOrderListView) list).base;
        }
        if (list instanceof RandomAccess) {
            return new Rand(list, z);
        }
        return new ReverseOrderListView(list, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Rand<E> extends ReverseOrderListView<E> implements RandomAccess {
        Rand(List<E> list, boolean modifiable) {
            super(list, modifiable);
        }
    }

    private ReverseOrderListView(List<E> list, boolean modifiable) {
        this.base = list;
        this.modifiable = modifiable;
    }

    void checkModifiable() {
        if (!this.modifiable) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class DescendingIterator implements Iterator<E> {
        final ListIterator<E> it;

        DescendingIterator() {
            this.it = ReverseOrderListView.this.base.listIterator(ReverseOrderListView.this.base.size());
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
            ReverseOrderListView.this.checkModifiable();
            this.it.remove();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class DescendingListIterator implements ListIterator<E> {
        final ListIterator<E> it;

        DescendingListIterator(int size, int pos) {
            if (pos < 0 || pos > size) {
                throw new IndexOutOfBoundsException();
            }
            this.it = ReverseOrderListView.this.base.listIterator(size - pos);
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
            return ReverseOrderListView.this.base.size() - this.it.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return nextIndex() - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            ReverseOrderListView.this.checkModifiable();
            this.it.remove();
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            ReverseOrderListView.this.checkModifiable();
            this.it.set(e);
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            ReverseOrderListView.this.checkModifiable();
            this.it.add(e);
            this.it.previous();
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
        checkModifiable();
        this.base.add(0, e);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        checkModifiable();
        Object[] array = c.toArray();
        if (array.length == 0) {
            return false;
        }
        this.base.addAll(0, Arrays.asList(ArraysSupport.reverse(array)));
        return true;
    }

    @Override // java.util.List, java.util.Collection, java.util.Set
    public void clear() {
        checkModifiable();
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

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if (r0.hasNext() == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0028, code lost:
    
        if (r4.equals(r0.next()) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002a, code lost:
    
        r0.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0008, code lost:
    
        if (r4 == null) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000e, code lost:
    
        if (r0.hasNext() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r0.next() != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        r0.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        return true;
     */
    @Override // java.util.List, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean remove(java.lang.Object r4) {
        /*
            r3 = this;
            r3.checkModifiable()
            java.util.Iterator r0 = r3.iterator()
            r1 = 1
            if (r4 != 0) goto L1a
        La:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r0.next()
            if (r2 != 0) goto La
            r0.remove()
            return r1
        L1a:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r0.next()
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L1a
            r0.remove()
            return r1
        L2e:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.ReverseOrderListView.remove(java.lang.Object):boolean");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> c) {
        checkModifiable();
        Objects.requireNonNull(c);
        boolean modified = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> c) {
        checkModifiable();
        Objects.requireNonNull(c);
        boolean modified = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (!c.contains(it.next())) {
                it.remove();
                modified = true;
            }
        }
        return modified;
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

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) ArraysSupport.toArrayReversed(this.base, tArr);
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
        checkModifiable();
        int size = this.base.size();
        checkClosedRange(index, size);
        this.base.add(size - index, element);
    }

    @Override // java.util.List
    public boolean addAll(int index, Collection<? extends E> c) {
        checkModifiable();
        int size = this.base.size();
        checkClosedRange(index, size);
        Object[] array = c.toArray();
        if (array.length == 0) {
            return false;
        }
        this.base.addAll(size - index, Arrays.asList(ArraysSupport.reverse(array)));
        return true;
    }

    @Override // java.util.List
    public E get(int i) {
        int size = this.base.size();
        Objects.checkIndex(i, size);
        return this.base.get((size - i) - 1);
    }

    @Override // java.util.List
    public int indexOf(Object o) {
        int i = this.base.lastIndexOf(o);
        if (i == -1) {
            return -1;
        }
        return (this.base.size() - i) - 1;
    }

    @Override // java.util.List
    public int lastIndexOf(Object o) {
        int i = this.base.indexOf(o);
        if (i == -1) {
            return -1;
        }
        return (this.base.size() - i) - 1;
    }

    @Override // java.util.List
    public ListIterator<E> listIterator() {
        return new DescendingListIterator(this.base.size(), 0);
    }

    @Override // java.util.List
    public ListIterator<E> listIterator(int index) {
        int size = this.base.size();
        checkClosedRange(index, size);
        return new DescendingListIterator(size, index);
    }

    @Override // java.util.List
    public E remove(int index) {
        checkModifiable();
        int size = this.base.size();
        Objects.checkIndex(index, size);
        return this.base.remove((size - index) - 1);
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        checkModifiable();
        return this.base.removeIf(filter);
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<E> operator) {
        checkModifiable();
        this.base.replaceAll(operator);
    }

    @Override // java.util.List
    public void sort(Comparator<? super E> c) {
        checkModifiable();
        this.base.sort(Collections.reverseOrder(c));
    }

    @Override // java.util.List
    public E set(int index, E element) {
        checkModifiable();
        int size = this.base.size();
        Objects.checkIndex(index, size);
        return this.base.set((size - index) - 1, element);
    }

    @Override // java.util.List
    public List<E> subList(int fromIndex, int toIndex) {
        int size = this.base.size();
        Objects.checkFromToIndex(fromIndex, toIndex, size);
        return new ReverseOrderListView(this.base.subList(size - toIndex, size - fromIndex), this.modifiable);
    }

    static void checkClosedRange(int index, int size) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }
}
