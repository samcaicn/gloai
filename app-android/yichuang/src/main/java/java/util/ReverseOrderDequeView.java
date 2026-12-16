package java.util;

import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import jdk.internal.util.ArraysSupport;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
class ReverseOrderDequeView<E> implements Deque<E> {
    final Deque<E> base;

    private ReverseOrderDequeView(Deque<E> deque) {
        this.base = deque;
    }

    public static <T> Deque<T> of(Deque<T> deque) {
        if (deque instanceof ReverseOrderDequeView) {
            return (Deque<T>) ((ReverseOrderDequeView) deque).base;
        }
        return new ReverseOrderDequeView(deque);
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> action) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E e = it.next();
            action.accept(e);
        }
    }

    @Override // java.util.Deque, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return this.base.descendingIterator();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(this, 16);
    }

    @Override // java.util.Deque, java.util.Queue, java.util.Collection
    public boolean add(E e) {
        this.base.addFirst(e);
        return true;
    }

    @Override // java.util.Deque, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        boolean modified = false;
        for (E e : c) {
            this.base.addFirst(e);
            modified = true;
        }
        return modified;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        this.base.clear();
    }

    @Override // java.util.Deque, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        return this.base.contains(o);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<?> c) {
        return this.base.containsAll(c);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.base.isEmpty();
    }

    @Override // java.util.Collection
    public Stream<E> parallelStream() {
        return StreamSupport.stream(spliterator(), true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001b, code lost:
    
        if (r0.hasNext() == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0025, code lost:
    
        if (r4.equals(r0.next()) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0027, code lost:
    
        r0.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x002a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0005, code lost:
    
        if (r4 == null) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
    
        if (r0.hasNext() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        if (r0.next() != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0013, code lost:
    
        r0.remove();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        return true;
     */
    @Override // java.util.Deque, java.util.Collection, java.util.Set
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean remove(java.lang.Object r4) {
        /*
            r3 = this;
            java.util.Iterator r0 = r3.iterator()
            r1 = 1
            if (r4 != 0) goto L17
        L7:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r0.next()
            if (r2 != 0) goto L7
            r0.remove()
            return r1
        L17:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L2b
            java.lang.Object r2 = r0.next()
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L17
            r0.remove()
            return r1
        L2b:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.ReverseOrderDequeView.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<?> c) {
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

    @Override // java.util.Collection
    public boolean retainAll(Collection<?> c) {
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

    @Override // java.util.Deque, java.util.Collection, java.util.Set
    public int size() {
        return this.base.size();
    }

    @Override // java.util.Collection
    public Stream<E> stream() {
        return StreamSupport.stream(spliterator(), false);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return ArraysSupport.reverse(this.base.toArray());
    }

    @Override // java.util.Collection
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

    @Override // java.util.Deque, java.util.SequencedCollection
    public void addFirst(E e) {
        this.base.addLast(e);
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public void addLast(E e) {
        this.base.addFirst(e);
    }

    @Override // java.util.Deque
    public Iterator<E> descendingIterator() {
        return this.base.iterator();
    }

    @Override // java.util.Deque, java.util.Queue
    public E element() {
        return this.base.getLast();
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E getFirst() {
        return this.base.getLast();
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E getLast() {
        return this.base.getFirst();
    }

    @Override // java.util.Deque, java.util.Queue
    public boolean offer(E e) {
        return this.base.offerFirst(e);
    }

    @Override // java.util.Deque
    public boolean offerFirst(E e) {
        return this.base.offerLast(e);
    }

    @Override // java.util.Deque
    public boolean offerLast(E e) {
        return this.base.offerFirst(e);
    }

    @Override // java.util.Deque, java.util.Queue
    public E peek() {
        return this.base.peekLast();
    }

    @Override // java.util.Deque
    public E peekFirst() {
        return this.base.peekLast();
    }

    @Override // java.util.Deque
    public E peekLast() {
        return this.base.peekFirst();
    }

    @Override // java.util.Deque, java.util.Queue
    public E poll() {
        return this.base.pollLast();
    }

    @Override // java.util.Deque
    public E pollFirst() {
        return this.base.pollLast();
    }

    @Override // java.util.Deque
    public E pollLast() {
        return this.base.pollFirst();
    }

    @Override // java.util.Deque
    public E pop() {
        return this.base.removeLast();
    }

    @Override // java.util.Deque
    public void push(E e) {
        this.base.addLast(e);
    }

    @Override // java.util.Deque, java.util.Queue
    public E remove() {
        return this.base.removeLast();
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E removeFirst() {
        return this.base.removeLast();
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E removeLast() {
        return this.base.removeFirst();
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object o) {
        return this.base.removeLastOccurrence(o);
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object o) {
        return this.base.removeFirstOccurrence(o);
    }
}
