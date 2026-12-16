package java.util;

import android.R;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.function.Consumer;
import java.util.function.Predicate;
import jdk.internal.access.SharedSecrets;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ArrayDeque<E> extends AbstractCollection<E> implements Deque<E>, Cloneable, Serializable {
    private static final int MAX_ARRAY_SIZE = 2147483639;
    private static final long serialVersionUID = 2340985798034038923L;
    transient Object[] elements;
    transient int head;
    transient int tail;

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if ((r2 - 2147483639) > 0) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void grow(int r11) {
        /*
            r10 = this;
            java.lang.Object[] r0 = r10.elements
            int r0 = r0.length
            r1 = 64
            if (r0 >= r1) goto La
            int r1 = r0 + 2
            goto Lc
        La:
            int r1 = r0 >> 1
        Lc:
            if (r1 < r11) goto L17
            int r2 = r0 + r1
            r3 = r2
            r4 = 2147483639(0x7ffffff7, float:NaN)
            int r2 = r2 - r4
            if (r2 <= 0) goto L1b
        L17:
            int r3 = r10.newCapacity(r11, r1)
        L1b:
            java.lang.Object[] r2 = r10.elements
            java.lang.Object[] r4 = r10.elements
            java.lang.Object[] r4 = java.util.Arrays.copyOf(r4, r3)
            r10.elements = r4
            int r5 = r10.tail
            int r6 = r10.head
            r7 = 0
            if (r5 < r6) goto L38
            int r5 = r10.tail
            int r6 = r10.head
            if (r5 != r6) goto L54
            int r5 = r10.head
            r5 = r4[r5]
            if (r5 == 0) goto L54
        L38:
            int r5 = r3 - r0
            int r6 = r10.head
            int r8 = r10.head
            int r8 = r8 + r5
            int r9 = r10.head
            int r9 = r0 - r9
            java.lang.System.arraycopy(r4, r6, r4, r8, r9)
            int r6 = r10.head
            int r8 = r10.head
            int r8 = r8 + r5
            r10.head = r8
        L4d:
            if (r6 >= r8) goto L54
            r4[r6] = r7
            int r6 = r6 + 1
            goto L4d
        L54:
            java.util.Arrays.fill(r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.ArrayDeque.grow(int):void");
    }

    private int newCapacity(int needed, int jump) {
        int oldCapacity = this.elements.length;
        int minCapacity = oldCapacity + needed;
        if (minCapacity - 2147483639 > 0) {
            if (minCapacity < 0) {
                throw new IllegalStateException("Sorry, deque too big");
            }
            return Integer.MAX_VALUE;
        }
        if (needed > jump) {
            return minCapacity;
        }
        if ((oldCapacity + jump) - 2147483639 < 0) {
            return oldCapacity + jump;
        }
        return 2147483639;
    }

    public ArrayDeque() {
        this.elements = new Object[17];
    }

    public ArrayDeque(int numElements) {
        int i = 1;
        if (numElements >= 1) {
            i = Integer.MAX_VALUE;
            if (numElements != Integer.MAX_VALUE) {
                i = numElements + 1;
            }
        }
        this.elements = new Object[i];
    }

    public ArrayDeque(Collection<? extends E> c) {
        this(c.size());
        copyElements(c);
    }

    static final int inc(int i, int modulus) {
        int i2 = i + 1;
        if (i2 >= modulus) {
            return 0;
        }
        return i2;
    }

    static final int dec(int i, int modulus) {
        int i2 = i - 1;
        if (i2 < 0) {
            int i3 = modulus - 1;
            return i3;
        }
        return i2;
    }

    static final int inc(int i, int distance, int modulus) {
        int i2 = i + distance;
        return i2 - modulus >= 0 ? i2 - modulus : i2;
    }

    static final int sub(int i, int j, int modulus) {
        int i2 = i - j;
        return i2 < 0 ? i2 + modulus : i2;
    }

    static final <E> E elementAt(Object[] objArr, int i) {
        return (E) objArr[i];
    }

    static final <E> E nonNullElementAt(Object[] objArr, int i) {
        E e = (E) objArr[i];
        if (e == null) {
            throw new ConcurrentModificationException();
        }
        return e;
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public void addFirst(E e) {
        if (e == null) {
            throw new NullPointerException();
        }
        Object[] es = this.elements;
        int dec = dec(this.head, es.length);
        this.head = dec;
        es[dec] = e;
        if (this.head == this.tail) {
            grow(1);
        }
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public void addLast(E e) {
        if (e == null) {
            throw new NullPointerException();
        }
        Object[] es = this.elements;
        es[this.tail] = e;
        int i = this.head;
        int inc = inc(this.tail, es.length);
        this.tail = inc;
        if (i == inc) {
            grow(1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        int s = size();
        int needed = ((s + c.size()) + 1) - this.elements.length;
        if (needed > 0) {
            grow(needed);
        }
        copyElements(c);
        return size() > s;
    }

    private void copyElements(Collection<? extends E> c) {
        c.forEach(new Consumer() { // from class: java.util.ArrayDeque$$ExternalSyntheticLambda1
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ArrayDeque.this.addLast(obj);
            }
        });
    }

    @Override // java.util.Deque
    public boolean offerFirst(E e) {
        addFirst(e);
        return true;
    }

    @Override // java.util.Deque
    public boolean offerLast(E e) {
        addLast(e);
        return true;
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E removeFirst() {
        E e = pollFirst();
        if (e == null) {
            throw new NoSuchElementException();
        }
        return e;
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E removeLast() {
        E e = pollLast();
        if (e == null) {
            throw new NoSuchElementException();
        }
        return e;
    }

    @Override // java.util.Deque
    public E pollFirst() {
        Object[] objArr = this.elements;
        int i = this.head;
        E e = (E) elementAt(objArr, i);
        if (e != null) {
            objArr[i] = null;
            this.head = inc(i, objArr.length);
        }
        return e;
    }

    @Override // java.util.Deque
    public E pollLast() {
        Object[] objArr = this.elements;
        int dec = dec(this.tail, objArr.length);
        E e = (E) elementAt(objArr, dec);
        if (e != null) {
            this.tail = dec;
            objArr[dec] = null;
        }
        return e;
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E getFirst() {
        E e = (E) elementAt(this.elements, this.head);
        if (e == null) {
            throw new NoSuchElementException();
        }
        return e;
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E getLast() {
        Object[] objArr = this.elements;
        E e = (E) elementAt(objArr, dec(this.tail, objArr.length));
        if (e == null) {
            throw new NoSuchElementException();
        }
        return e;
    }

    @Override // java.util.Deque
    public E peekFirst() {
        return (E) elementAt(this.elements, this.head);
    }

    @Override // java.util.Deque
    public E peekLast() {
        Object[] objArr = this.elements;
        return (E) elementAt(objArr, dec(this.tail, objArr.length));
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object o) {
        if (o != null) {
            Object[] es = this.elements;
            int i = this.head;
            int end = this.tail;
            int to = i <= end ? end : es.length;
            while (true) {
                if (i < to) {
                    if (!o.equals(es[i])) {
                        i++;
                    } else {
                        delete(i);
                        return true;
                    }
                } else if (to != end) {
                    i = 0;
                    to = end;
                } else {
                    return false;
                }
            }
        } else {
            return false;
        }
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object o) {
        if (o != null) {
            Object[] es = this.elements;
            int i = this.tail;
            int end = this.head;
            int to = i >= end ? end : 0;
            while (true) {
                i--;
                if (i > to - 1) {
                    if (o.equals(es[i])) {
                        delete(i);
                        return true;
                    }
                } else {
                    if (to == end) {
                        break;
                    }
                    i = es.length;
                    to = end;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(E e) {
        addLast(e);
        return true;
    }

    @Override // java.util.Deque, java.util.Queue
    public boolean offer(E e) {
        return offerLast(e);
    }

    @Override // java.util.Deque, java.util.Queue
    public E remove() {
        return removeFirst();
    }

    @Override // java.util.Deque, java.util.Queue
    public E poll() {
        return pollFirst();
    }

    @Override // java.util.Deque, java.util.Queue
    public E element() {
        return getFirst();
    }

    @Override // java.util.Deque, java.util.Queue
    public E peek() {
        return peekFirst();
    }

    @Override // java.util.Deque
    public void push(E e) {
        addFirst(e);
    }

    @Override // java.util.Deque
    public E pop() {
        return removeFirst();
    }

    boolean delete(int i) {
        Object[] es = this.elements;
        int capacity = es.length;
        int h = this.head;
        int front = sub(i, h, capacity);
        int t = this.tail;
        int back = sub(t, i, capacity) - 1;
        if (front < back) {
            if (h <= i) {
                System.arraycopy(es, h, es, h + 1, front);
            } else {
                System.arraycopy(es, 0, es, 1, i);
                es[0] = es[capacity - 1];
                System.arraycopy(es, h, es, h + 1, front - (i + 1));
            }
            es[h] = null;
            this.head = inc(h, capacity);
            return false;
        }
        this.tail = dec(t, capacity);
        if (i <= this.tail) {
            System.arraycopy(es, i + 1, es, i, back);
        } else {
            System.arraycopy(es, i + 1, es, i, capacity - (i + 1));
            es[capacity - 1] = es[0];
            System.arraycopy(es, 1, es, 0, t - 1);
        }
        es[this.tail] = null;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return sub(this.tail, this.head, this.elements.length);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.head == this.tail;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new DeqIterator();
    }

    @Override // java.util.Deque
    public Iterator<E> descendingIterator() {
        return new DescendingIterator();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class DeqIterator implements Iterator<E> {
        int cursor;
        int lastRet = -1;
        int remaining;

        DeqIterator() {
            this.remaining = ArrayDeque.this.size();
            this.cursor = ArrayDeque.this.head;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.remaining > 0;
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.remaining <= 0) {
                throw new NoSuchElementException();
            }
            Object[] objArr = ArrayDeque.this.elements;
            E e = (E) ArrayDeque.nonNullElementAt(objArr, this.cursor);
            int i = this.cursor;
            this.lastRet = i;
            this.cursor = ArrayDeque.inc(i, objArr.length);
            this.remaining--;
            return e;
        }

        void postDelete(boolean leftShifted) {
            if (leftShifted) {
                this.cursor = ArrayDeque.dec(this.cursor, ArrayDeque.this.elements.length);
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            if (this.lastRet < 0) {
                throw new IllegalStateException();
            }
            postDelete(ArrayDeque.this.delete(this.lastRet));
            this.lastRet = -1;
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            int i = this.remaining;
            if (i <= 0) {
                return;
            }
            this.remaining = 0;
            Object[] objArr = ArrayDeque.this.elements;
            if (objArr[this.cursor] == null || ArrayDeque.sub(ArrayDeque.this.tail, this.cursor, objArr.length) != i) {
                throw new ConcurrentModificationException();
            }
            int i2 = this.cursor;
            int i3 = ArrayDeque.this.tail;
            int length = i2 <= i3 ? i3 : objArr.length;
            while (true) {
                if (i2 < length) {
                    consumer.accept((Object) ArrayDeque.elementAt(objArr, i2));
                    i2++;
                } else {
                    if (length == i3) {
                        break;
                    }
                    i2 = 0;
                    length = i3;
                }
            }
            if (i3 != ArrayDeque.this.tail) {
                throw new ConcurrentModificationException();
            }
            this.lastRet = ArrayDeque.dec(i3, objArr.length);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class DescendingIterator extends ArrayDeque<E>.DeqIterator {
        DescendingIterator() {
            super();
            this.cursor = ArrayDeque.dec(ArrayDeque.this.tail, ArrayDeque.this.elements.length);
        }

        @Override // java.util.ArrayDeque.DeqIterator, java.util.Iterator
        public final E next() {
            if (this.remaining <= 0) {
                throw new NoSuchElementException();
            }
            Object[] objArr = ArrayDeque.this.elements;
            E e = (E) ArrayDeque.nonNullElementAt(objArr, this.cursor);
            int i = this.cursor;
            this.lastRet = i;
            this.cursor = ArrayDeque.dec(i, objArr.length);
            this.remaining--;
            return e;
        }

        @Override // java.util.ArrayDeque.DeqIterator
        void postDelete(boolean leftShifted) {
            if (!leftShifted) {
                this.cursor = ArrayDeque.inc(this.cursor, ArrayDeque.this.elements.length);
            }
        }

        @Override // java.util.ArrayDeque.DeqIterator, java.util.Iterator
        public final void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            int i = this.remaining;
            if (i <= 0) {
                return;
            }
            this.remaining = 0;
            Object[] objArr = ArrayDeque.this.elements;
            if (objArr[this.cursor] == null || ArrayDeque.sub(this.cursor, ArrayDeque.this.head, objArr.length) + 1 != i) {
                throw new ConcurrentModificationException();
            }
            int i2 = this.cursor;
            int i3 = ArrayDeque.this.head;
            int i4 = i2 >= i3 ? i3 : 0;
            while (true) {
                if (i2 > i4 - 1) {
                    consumer.accept((Object) ArrayDeque.elementAt(objArr, i2));
                    i2--;
                } else {
                    if (i4 == i3) {
                        break;
                    }
                    i2 = objArr.length - 1;
                    i4 = i3;
                }
            }
            if (i3 != ArrayDeque.this.head) {
                throw new ConcurrentModificationException();
            }
            this.lastRet = i3;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return new DeqSpliterator();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class DeqSpliterator implements Spliterator<E> {
        private int cursor;
        private int fence;

        DeqSpliterator() {
            this.fence = -1;
        }

        DeqSpliterator(int origin, int fence) {
            this.cursor = origin;
            this.fence = fence;
        }

        private int getFence() {
            int t = this.fence;
            if (t >= 0) {
                return t;
            }
            int t2 = ArrayDeque.this.tail;
            this.fence = t2;
            this.cursor = ArrayDeque.this.head;
            return t2;
        }

        @Override // java.util.Spliterator
        public ArrayDeque<E>.DeqSpliterator trySplit() {
            Object[] es = ArrayDeque.this.elements;
            int fence = getFence();
            int i = this.cursor;
            int n = ArrayDeque.sub(fence, i, es.length) >> 1;
            if (n <= 0) {
                return null;
            }
            ArrayDeque arrayDeque = ArrayDeque.this;
            int inc = ArrayDeque.inc(i, n, es.length);
            this.cursor = inc;
            return new DeqSpliterator(i, inc);
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            int fence = getFence();
            int i = this.cursor;
            Object[] objArr = ArrayDeque.this.elements;
            if (i != fence) {
                this.cursor = fence;
                if (objArr[i] == null || objArr[ArrayDeque.dec(fence, objArr.length)] == null) {
                    throw new ConcurrentModificationException();
                }
                int i2 = i;
                int length = i2 <= fence ? fence : objArr.length;
                while (true) {
                    if (i2 < length) {
                        consumer.accept((Object) ArrayDeque.elementAt(objArr, i2));
                        i2++;
                    } else if (length != fence) {
                        i2 = 0;
                        length = fence;
                    } else {
                        return;
                    }
                }
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            Object[] objArr = ArrayDeque.this.elements;
            if (this.fence < 0) {
                this.fence = ArrayDeque.this.tail;
                this.cursor = ArrayDeque.this.head;
            }
            int i = this.cursor;
            if (i == this.fence) {
                return false;
            }
            R.color colorVar = (Object) ArrayDeque.nonNullElementAt(objArr, i);
            this.cursor = ArrayDeque.inc(i, objArr.length);
            consumer.accept(colorVar);
            return true;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return ArrayDeque.sub(getFence(), this.cursor, ArrayDeque.this.elements.length);
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 16720;
        }
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> consumer) {
        Objects.requireNonNull(consumer);
        Object[] objArr = this.elements;
        int i = this.head;
        int i2 = this.tail;
        int length = i <= i2 ? i2 : objArr.length;
        while (true) {
            if (i < length) {
                consumer.accept((Object) elementAt(objArr, i));
                i++;
            } else {
                if (length == i2) {
                    break;
                }
                i = 0;
                length = i2;
            }
        }
        if (i2 != this.tail) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        return bulkRemove(filter);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.ArrayDeque$$ExternalSyntheticLambda2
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
        return bulkRemove(new Predicate() { // from class: java.util.ArrayDeque$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ArrayDeque.lambda$retainAll$1(Collection.this, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$retainAll$1(Collection c, Object e) {
        return !c.contains(e);
    }

    private boolean bulkRemove(Predicate<? super E> predicate) {
        Object[] objArr = this.elements;
        int i = this.head;
        int i2 = this.tail;
        int length = i <= i2 ? i2 : objArr.length;
        while (true) {
            if (i < length) {
                if (!predicate.test((Object) elementAt(objArr, i))) {
                    i++;
                } else {
                    return bulkRemoveModified(predicate, i);
                }
            } else if (length != i2) {
                i = 0;
                length = i2;
            } else {
                if (i2 != this.tail) {
                    throw new ConcurrentModificationException();
                }
                return false;
            }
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

    private boolean bulkRemoveModified(Predicate<? super E> predicate, int i) {
        Object[] objArr = this.elements;
        int length = objArr.length;
        int i2 = this.tail;
        long[] nBits = nBits(sub(i2, i, length));
        nBits[0] = 1;
        int i3 = i + 1;
        int length2 = i3 <= i2 ? i2 : objArr.length;
        int i4 = i;
        while (true) {
            if (i3 < length2) {
                if (predicate.test((Object) elementAt(objArr, i3))) {
                    setBit(nBits, i3 - i4);
                }
                i3++;
            } else {
                if (length2 == i2) {
                    break;
                }
                i3 = 0;
                length2 = i2;
                i4 -= length;
            }
        }
        int i5 = i;
        int i6 = i + 1;
        int length3 = i6 <= i2 ? i2 : objArr.length;
        int i7 = i;
        while (true) {
            if (i6 < length3) {
                if (isClear(nBits, i6 - i7)) {
                    objArr[i5] = objArr[i6];
                    i5++;
                }
                i6++;
            } else {
                if (length3 == i2) {
                    break;
                }
                i6 = 0;
                length3 = i2;
                i7 -= length;
                while (i6 < length3 && i5 < length) {
                    if (isClear(nBits, i6 - i7)) {
                        objArr[i5] = objArr[i6];
                        i5++;
                    }
                    i6++;
                }
                if (i6 < length3) {
                    i5 = 0;
                } else if (i5 == length) {
                    i5 = 0;
                }
            }
        }
        if (i2 != this.tail) {
            throw new ConcurrentModificationException();
        }
        this.tail = i5;
        circularClear(objArr, i5, i2);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (o != null) {
            Object[] es = this.elements;
            int i = this.head;
            int end = this.tail;
            int to = i <= end ? end : es.length;
            while (true) {
                if (i < to) {
                    if (!o.equals(es[i])) {
                        i++;
                    } else {
                        return true;
                    }
                } else if (to != end) {
                    i = 0;
                    to = end;
                } else {
                    return false;
                }
            }
        } else {
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        return removeFirstOccurrence(o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        circularClear(this.elements, this.head, this.tail);
        this.tail = 0;
        this.head = 0;
    }

    private static void circularClear(Object[] es, int i, int end) {
        int to = i <= end ? end : es.length;
        while (true) {
            if (i < to) {
                es[i] = null;
                i++;
            } else if (to != end) {
                i = 0;
                to = end;
            } else {
                return;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return toArray(Object[].class);
    }

    private <T> T[] toArray(Class<T[]> cls) {
        T[] tArr;
        Object[] objArr = this.elements;
        int i = this.head;
        int i2 = this.tail;
        int length = (i <= i2 ? 0 : objArr.length) + i2;
        if (length < 0) {
            tArr = (T[]) Arrays.copyOfRange(objArr, 0, length - i, cls);
            System.arraycopy(objArr, i, tArr, 0, objArr.length - i);
        } else {
            tArr = (T[]) Arrays.copyOfRange(objArr, i, length, cls);
        }
        if (length != i2) {
            System.arraycopy(objArr, 0, tArr, objArr.length - i, i2);
        }
        return tArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        int size = size();
        if (size > tArr.length) {
            return (T[]) toArray(tArr.getClass());
        }
        Object[] objArr = this.elements;
        int i = this.head;
        int i2 = 0;
        int min = Math.min(size, objArr.length - i);
        while (true) {
            System.arraycopy(objArr, i, tArr, i2, min);
            int i3 = i2 + min;
            i2 = i3;
            if (i3 == size) {
                break;
            }
            i = 0;
            min = this.tail;
        }
        if (size < tArr.length) {
            tArr[size] = null;
        }
        return tArr;
    }

    public ArrayDeque<E> clone() {
        try {
            ArrayDeque<E> result = (ArrayDeque) super.clone();
            result.elements = Arrays.copyOf(this.elements, this.elements.length);
            return result;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        s.writeInt(size());
        Object[] es = this.elements;
        int i = this.head;
        int end = this.tail;
        int to = i <= end ? end : es.length;
        while (true) {
            if (i < to) {
                s.writeObject(es[i]);
                i++;
            } else if (to != end) {
                i = 0;
                to = end;
            } else {
                return;
            }
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        int size = s.readInt();
        SharedSecrets.getJavaObjectInputStreamAccess().checkArray(s, Object[].class, size + 1);
        this.elements = new Object[size + 1];
        this.tail = size;
        for (int i = 0; i < size; i++) {
            this.elements[i] = s.readObject();
        }
    }

    void checkInvariants() {
        try {
            int length = this.elements.length;
        } catch (Throwable t) {
            System.err.printf("head=%d tail=%d capacity=%d%n", Integer.valueOf(this.head), Integer.valueOf(this.tail), Integer.valueOf(this.elements.length));
            System.err.printf("elements=%s%n", Arrays.toString(this.elements));
            throw t;
        }
    }
}
