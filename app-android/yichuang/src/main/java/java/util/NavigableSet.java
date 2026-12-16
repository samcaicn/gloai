package java.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface NavigableSet<E> extends SortedSet<E> {
    E ceiling(E e);

    Iterator<E> descendingIterator();

    NavigableSet<E> descendingSet();

    E floor(E e);

    NavigableSet<E> headSet(E e, boolean z);

    SortedSet<E> headSet(E e);

    E higher(E e);

    @Override // java.util.Set
    Iterator<E> iterator();

    E lower(E e);

    E pollFirst();

    E pollLast();

    NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2);

    SortedSet<E> subSet(E e, E e2);

    NavigableSet<E> tailSet(E e, boolean z);

    SortedSet<E> tailSet(E e);

    @Override // java.util.SortedSet, java.util.SequencedCollection
    default E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return pollFirst();
    }

    @Override // java.util.SortedSet, java.util.SequencedCollection
    default E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException();
        }
        return pollLast();
    }

    @Override // java.util.SortedSet, java.util.SequencedSet, java.util.SequencedCollection
    default NavigableSet<E> reversed() {
        return descendingSet();
    }
}
