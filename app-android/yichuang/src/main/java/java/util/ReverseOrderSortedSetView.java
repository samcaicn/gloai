package java.util;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import jdk.internal.util.ArraysSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class ReverseOrderSortedSetView<E> implements SortedSet<E> {
    final SortedSet<E> base;
    final Comparator<? super E> comp;

    private ReverseOrderSortedSetView(SortedSet<E> set) {
        this.base = set;
        this.comp = Collections.reverseOrder(set.comparator());
    }

    public static <T> SortedSet<T> of(SortedSet<T> sortedSet) {
        if (sortedSet instanceof ReverseOrderSortedSetView) {
            return (SortedSet<T>) ((ReverseOrderSortedSetView) sortedSet).base;
        }
        return new ReverseOrderSortedSetView(sortedSet);
    }

    @Override // java.util.Set
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Set)) {
            return false;
        }
        Collection<?> c = (Collection) o;
        if (c.size() != size()) {
            return false;
        }
        try {
            return containsAll(c);
        } catch (ClassCastException | NullPointerException e) {
            return false;
        }
    }

    @Override // java.util.Set
    public int hashCode() {
        int h = 0;
        Iterator<E> i = iterator();
        while (i.hasNext()) {
            E obj = i.next();
            if (obj != null) {
                h += obj.hashCode();
            }
        }
        return h;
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

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> action) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E e = it.next();
            action.accept(e);
        }
    }

    @Override // java.util.Set
    public Iterator<E> iterator() {
        return descendingIterator(this.base);
    }

    @Override // java.util.SortedSet, java.util.Set, java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, 16);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean add(E e) {
        this.base.add(e);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        return this.base.addAll(c);
    }

    @Override // java.util.Set
    public void clear() {
        this.base.clear();
    }

    @Override // java.util.Set
    public boolean contains(Object o) {
        return this.base.contains(o);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection<?> c) {
        return this.base.containsAll(c);
    }

    @Override // java.util.Set
    public boolean isEmpty() {
        return this.base.isEmpty();
    }

    @Override // java.util.Collection
    public Stream<E> parallelStream() {
        return StreamSupport.stream(spliterator(), true);
    }

    @Override // java.util.Set
    public boolean remove(Object o) {
        return this.base.remove(o);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(Collection<?> c) {
        return this.base.removeAll(c);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(Collection<?> c) {
        return this.base.retainAll(c);
    }

    @Override // java.util.Set
    public int size() {
        return this.base.size();
    }

    @Override // java.util.Collection
    public Stream<E> stream() {
        return StreamSupport.stream(spliterator(), false);
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return ArraysSupport.reverse(this.base.toArray());
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) ArraysSupport.toArrayReversed(this.base, tArr);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(IntFunction<T[]> intFunction) {
        return (T[]) ArraysSupport.reverse(this.base.toArray(intFunction));
    }

    @Override // java.util.SortedSet
    public Comparator<? super E> comparator() {
        return this.comp;
    }

    @Override // java.util.SortedSet
    public E first() {
        return this.base.last();
    }

    @Override // java.util.SortedSet
    public E last() {
        return this.base.first();
    }

    @Override // java.util.SortedSet, java.util.NavigableSet
    public SortedSet<E> headSet(E to) {
        return new Subset(null, to);
    }

    @Override // java.util.SortedSet, java.util.NavigableSet
    public SortedSet<E> subSet(E from, E to) {
        return new Subset(from, to);
    }

    @Override // java.util.SortedSet, java.util.NavigableSet
    public SortedSet<E> tailSet(E from) {
        return new Subset(from, null);
    }

    static <T> Iterator<T> descendingIterator(final SortedSet<T> set) {
        return new Iterator<T>() { // from class: java.util.ReverseOrderSortedSetView.1
            T prev = null;
            SortedSet<T> root;
            SortedSet<T> view;

            {
                this.root = SortedSet.this;
                this.view = SortedSet.this;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.view.isEmpty();
            }

            @Override // java.util.Iterator
            public T next() {
                if (this.view.isEmpty()) {
                    throw new NoSuchElementException();
                }
                T t = this.view.last();
                this.prev = t;
                this.view = this.root.headSet(t);
                return t;
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.prev == null) {
                    throw new IllegalStateException();
                }
                this.root.remove(this.prev);
                this.prev = null;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class Subset extends AbstractSet<E> implements SortedSet<E> {
        final Comparator<E> cmp;
        final E head;
        final E tail;

        Subset(E head, E tail) {
            this.head = head;
            this.tail = tail;
            Comparator<E> c = ReverseOrderSortedSetView.this.comparator();
            this.cmp = c == null ? Comparator.naturalOrder() : c;
        }

        boolean aboveHead(E e) {
            return this.head == null || this.cmp.compare(e, this.head) >= 0;
        }

        boolean belowTail(E e) {
            return this.tail == null || this.cmp.compare(e, this.tail) < 0;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return new Iterator<E>() { // from class: java.util.ReverseOrderSortedSetView.Subset.1
                E cache = null;
                boolean dead = false;
                Iterator<E> it;

                {
                    this.it = ReverseOrderSortedSetView.descendingIterator(ReverseOrderSortedSetView.this.base);
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.dead) {
                        return false;
                    }
                    if (this.cache != null) {
                        return true;
                    }
                    while (this.it.hasNext()) {
                        E e = this.it.next();
                        if (Subset.this.aboveHead(e)) {
                            if (!Subset.this.belowTail(e)) {
                                this.dead = true;
                                return false;
                            }
                            this.cache = e;
                            return true;
                        }
                    }
                    return false;
                }

                @Override // java.util.Iterator
                public E next() {
                    if (hasNext()) {
                        E e = this.cache;
                        this.cache = null;
                        return e;
                    }
                    throw new NoSuchElementException();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(E e) {
            if (aboveHead(e) && belowTail(e)) {
                return ReverseOrderSortedSetView.this.base.add(e);
            }
            throw new IllegalArgumentException();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            if (aboveHead(o) && belowTail(o)) {
                return ReverseOrderSortedSetView.this.base.remove(o);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            int sz = 0;
            Iterator<E> it = iterator();
            while (it.hasNext()) {
                it.next();
                sz++;
            }
            return sz;
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return ReverseOrderSortedSetView.this.comparator();
        }

        @Override // java.util.SortedSet
        public E first() {
            return iterator().next();
        }

        @Override // java.util.SortedSet
        public E last() {
            Iterator<E> it = iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            E last = it.next();
            while (it.hasNext()) {
                last = it.next();
            }
            return last;
        }

        @Override // java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> subSet(E from, E to) {
            if (aboveHead(from) && belowTail(from) && aboveHead(to) && belowTail(to) && this.cmp.compare(from, to) <= 0) {
                ReverseOrderSortedSetView reverseOrderSortedSetView = ReverseOrderSortedSetView.this;
                Objects.requireNonNull(reverseOrderSortedSetView);
                return new Subset(from, to);
            }
            throw new IllegalArgumentException();
        }

        @Override // java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> headSet(E to) {
            if (aboveHead(to) && belowTail(to)) {
                ReverseOrderSortedSetView reverseOrderSortedSetView = ReverseOrderSortedSetView.this;
                Objects.requireNonNull(reverseOrderSortedSetView);
                return new Subset(this.head, to);
            }
            throw new IllegalArgumentException();
        }

        @Override // java.util.SortedSet, java.util.NavigableSet
        public SortedSet<E> tailSet(E from) {
            if (aboveHead(from) && belowTail(from)) {
                ReverseOrderSortedSetView reverseOrderSortedSetView = ReverseOrderSortedSetView.this;
                Objects.requireNonNull(reverseOrderSortedSetView);
                return new Subset(null, this.tail);
            }
            throw new IllegalArgumentException();
        }
    }
}
