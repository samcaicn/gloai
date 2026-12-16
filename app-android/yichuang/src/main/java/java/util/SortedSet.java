package java.util;

import java.util.Spliterators;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface SortedSet<E> extends Set<E>, SequencedSet<E> {
    Comparator<? super E> comparator();

    E first();

    SortedSet<E> headSet(E e);

    E last();

    SortedSet<E> subSet(E e, E e2);

    SortedSet<E> tailSet(E e);

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    default Spliterator<E> spliterator() {
        return new Spliterators.IteratorSpliterator<E>(this, 21) { // from class: java.util.SortedSet.1
            @Override // java.util.Spliterators.IteratorSpliterator, java.util.Spliterator
            public Comparator<? super E> getComparator() {
                return SortedSet.this.comparator();
            }
        };
    }

    @Override // java.util.SequencedCollection
    default void addFirst(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SequencedCollection
    default void addLast(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SequencedCollection
    default E getFirst() {
        return first();
    }

    @Override // java.util.SequencedCollection
    default E getLast() {
        return last();
    }

    default E removeFirst() {
        E e = first();
        remove(e);
        return e;
    }

    default E removeLast() {
        E e = last();
        remove(e);
        return e;
    }

    @Override // java.util.SequencedSet, java.util.SequencedCollection
    default SortedSet<E> reversed() {
        return ReverseOrderSortedSetView.of((SortedSet) this);
    }
}
