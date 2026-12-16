package java.util;

import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class LinkedHashSet<E> extends HashSet<E> implements SequencedSet<E>, Set<E>, Cloneable, Serializable {
    private static final long serialVersionUID = -2851667679971038690L;

    public LinkedHashSet(int initialCapacity, float loadFactor) {
        super(initialCapacity, loadFactor, true);
    }

    public LinkedHashSet(int initialCapacity) {
        super(initialCapacity, 0.75f, true);
    }

    public LinkedHashSet() {
        super(16, 0.75f, true);
    }

    public LinkedHashSet(Collection<? extends E> c) {
        super(HashMap.calculateHashMapCapacity(Math.max(c.size(), 12)), 0.75f, true);
        addAll(c);
    }

    @Override // java.util.HashSet, java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, 17);
    }

    public static <T> LinkedHashSet<T> newLinkedHashSet(int numElements) {
        if (numElements < 0) {
            throw new IllegalArgumentException("Negative number of elements: " + numElements);
        }
        return new LinkedHashSet<>(HashMap.calculateHashMapCapacity(numElements));
    }

    LinkedHashMap<E, Object> map() {
        return (LinkedHashMap) this.map;
    }

    @Override // java.util.SequencedCollection
    public void addFirst(E e) {
        map().putFirst(e, PRESENT);
    }

    @Override // java.util.SequencedCollection
    public void addLast(E e) {
        map().putLast(e, PRESENT);
    }

    @Override // java.util.SequencedCollection
    public E getFirst() {
        return map().sequencedKeySet().getFirst();
    }

    @Override // java.util.SequencedCollection
    public E getLast() {
        return map().sequencedKeySet().getLast();
    }

    @Override // java.util.SequencedCollection
    public E removeFirst() {
        return map().sequencedKeySet().removeFirst();
    }

    @Override // java.util.SequencedCollection
    public E removeLast() {
        return map().sequencedKeySet().removeLast();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: java.util.LinkedHashSet$1ReverseLinkedHashSetView, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class C1ReverseLinkedHashSetView extends AbstractSet<E> implements SequencedSet<E> {
        C1ReverseLinkedHashSetView() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return LinkedHashSet.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return LinkedHashSet.this.map().sequencedKeySet().reversed().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(E e) {
            return LinkedHashSet.this.add(e);
        }

        @Override // java.util.SequencedCollection
        public void addFirst(E e) {
            LinkedHashSet.this.addLast(e);
        }

        @Override // java.util.SequencedCollection
        public void addLast(E e) {
            LinkedHashSet.this.addFirst(e);
        }

        @Override // java.util.SequencedCollection
        public E getFirst() {
            return (E) LinkedHashSet.this.getLast();
        }

        @Override // java.util.SequencedCollection
        public E getLast() {
            return (E) LinkedHashSet.this.getFirst();
        }

        @Override // java.util.SequencedCollection
        public E removeFirst() {
            return (E) LinkedHashSet.this.removeLast();
        }

        @Override // java.util.SequencedCollection
        public E removeLast() {
            return (E) LinkedHashSet.this.removeFirst();
        }

        @Override // java.util.SequencedSet, java.util.SequencedCollection
        public SequencedSet<E> reversed() {
            return LinkedHashSet.this;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LinkedHashSet.this.map().keysToArray(new Object[LinkedHashSet.this.map.size()], true);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) LinkedHashSet.this.map().keysToArray(LinkedHashSet.this.map.prepareArray(tArr), true);
        }
    }

    @Override // java.util.SequencedSet, java.util.SequencedCollection
    public SequencedSet<E> reversed() {
        return new C1ReverseLinkedHashSetView();
    }
}
