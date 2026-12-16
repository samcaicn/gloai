package java.util;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.Stream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class LinkedList<E> extends AbstractSequentialList<E> implements List<E>, Deque<E>, Cloneable, Serializable {
    private static final long serialVersionUID = 876323262645176354L;
    transient Node<E> first;
    transient Node<E> last;
    transient int size;

    public LinkedList() {
        this.size = 0;
    }

    public LinkedList(Collection<? extends E> c) {
        this();
        addAll(c);
    }

    private void linkFirst(E e) {
        Node<E> f = this.first;
        Node<E> newNode = new Node<>(null, e, f);
        this.first = newNode;
        if (f == null) {
            this.last = newNode;
        } else {
            f.prev = newNode;
        }
        this.size++;
        this.modCount++;
    }

    void linkLast(E e) {
        Node<E> l = this.last;
        Node<E> newNode = new Node<>(l, e, null);
        this.last = newNode;
        if (l == null) {
            this.first = newNode;
        } else {
            l.next = newNode;
        }
        this.size++;
        this.modCount++;
    }

    void linkBefore(E e, Node<E> succ) {
        Node<E> pred = succ.prev;
        Node<E> newNode = new Node<>(pred, e, succ);
        succ.prev = newNode;
        if (pred == null) {
            this.first = newNode;
        } else {
            pred.next = newNode;
        }
        this.size++;
        this.modCount++;
    }

    private E unlinkFirst(Node<E> f) {
        E element = f.item;
        Node<E> next = f.next;
        f.item = null;
        f.next = null;
        this.first = next;
        if (next == null) {
            this.last = null;
        } else {
            next.prev = null;
        }
        this.size--;
        this.modCount++;
        return element;
    }

    private E unlinkLast(Node<E> l) {
        E element = l.item;
        Node<E> prev = l.prev;
        l.item = null;
        l.prev = null;
        this.last = prev;
        if (prev == null) {
            this.first = null;
        } else {
            prev.next = null;
        }
        this.size--;
        this.modCount++;
        return element;
    }

    E unlink(Node<E> x) {
        E element = x.item;
        Node<E> next = x.next;
        Node<E> prev = x.prev;
        if (prev == null) {
            this.first = next;
        } else {
            prev.next = next;
            x.prev = null;
        }
        if (next == null) {
            this.last = prev;
        } else {
            next.prev = prev;
            x.next = null;
        }
        x.item = null;
        this.size--;
        this.modCount++;
        return element;
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E getFirst() {
        Node<E> f = this.first;
        if (f == null) {
            throw new NoSuchElementException();
        }
        return f.item;
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E getLast() {
        Node<E> l = this.last;
        if (l == null) {
            throw new NoSuchElementException();
        }
        return l.item;
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E removeFirst() {
        Node<E> f = this.first;
        if (f == null) {
            throw new NoSuchElementException();
        }
        return unlinkFirst(f);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public E removeLast() {
        Node<E> l = this.last;
        if (l == null) {
            throw new NoSuchElementException();
        }
        return unlinkLast(l);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public void addFirst(E e) {
        linkFirst(e);
    }

    @Override // java.util.List, java.util.SequencedCollection
    public void addLast(E e) {
        linkLast(e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection
    public boolean add(E e) {
        linkLast(e);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        if (o == null) {
            for (Node<E> x = this.first; x != null; x = x.next) {
                if (x.item == null) {
                    unlink(x);
                    return true;
                }
            }
            return false;
        }
        for (Node<E> x2 = this.first; x2 != null; x2 = x2.next) {
            if (o.equals(x2.item)) {
                unlink(x2);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        return addAll(this.size, c);
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends E> c) {
        Node<E> succ;
        Node<E> pred;
        checkPositionIndex(index);
        Object[] a = c.toArray();
        int numNew = a.length;
        if (numNew == 0) {
            return false;
        }
        if (index == this.size) {
            succ = null;
            pred = this.last;
        } else {
            succ = node(index);
            pred = succ.prev;
        }
        for (Object o : a) {
            Node<E> newNode = new Node<>(pred, o, null);
            if (pred == null) {
                this.first = newNode;
            } else {
                pred.next = newNode;
            }
            pred = newNode;
        }
        if (succ == null) {
            this.last = pred;
        } else {
            pred.next = succ;
            succ.prev = pred;
        }
        this.size += numNew;
        this.modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        Node<E> x = this.first;
        while (x != null) {
            Node<E> next = x.next;
            x.item = null;
            x.next = null;
            x.prev = null;
            x = next;
        }
        this.last = null;
        this.first = null;
        this.size = 0;
        this.modCount++;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public E get(int index) {
        checkElementIndex(index);
        return node(index).item;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        checkElementIndex(index);
        Node<E> x = node(index);
        E oldVal = x.item;
        x.item = element;
        return oldVal;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        checkPositionIndex(index);
        if (index == this.size) {
            linkLast(element);
        } else {
            linkBefore(element, node(index));
        }
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public E remove(int index) {
        checkElementIndex(index);
        return unlink(node(index));
    }

    private boolean isElementIndex(int index) {
        return index >= 0 && index < this.size;
    }

    private boolean isPositionIndex(int index) {
        return index >= 0 && index <= this.size;
    }

    private String outOfBoundsMsg(int index) {
        return "Index: " + index + ", Size: " + this.size;
    }

    private void checkElementIndex(int index) {
        if (!isElementIndex(index)) {
            throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
        }
    }

    private void checkPositionIndex(int index) {
        if (!isPositionIndex(index)) {
            throw new IndexOutOfBoundsException(outOfBoundsMsg(index));
        }
    }

    Node<E> node(int index) {
        if (index < (this.size >> 1)) {
            Node<E> x = this.first;
            for (int i = 0; i < index; i++) {
                x = x.next;
            }
            return x;
        }
        Node<E> x2 = this.last;
        for (int i2 = this.size - 1; i2 > index; i2--) {
            x2 = x2.prev;
        }
        return x2;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object o) {
        int index = 0;
        if (o == null) {
            for (Node<E> x = this.first; x != null; x = x.next) {
                if (x.item == null) {
                    return index;
                }
                index++;
            }
            return -1;
        }
        for (Node<E> x2 = this.first; x2 != null; x2 = x2.next) {
            if (o.equals(x2.item)) {
                return index;
            }
            index++;
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object o) {
        int index = this.size;
        if (o == null) {
            for (Node<E> x = this.last; x != null; x = x.prev) {
                index--;
                if (x.item == null) {
                    return index;
                }
            }
            return -1;
        }
        for (Node<E> x2 = this.last; x2 != null; x2 = x2.prev) {
            index--;
            if (o.equals(x2.item)) {
                return index;
            }
        }
        return -1;
    }

    @Override // java.util.Deque, java.util.Queue
    public E peek() {
        Node<E> f = this.first;
        if (f == null) {
            return null;
        }
        return f.item;
    }

    @Override // java.util.Deque, java.util.Queue
    public E element() {
        return getFirst();
    }

    @Override // java.util.Deque, java.util.Queue
    public E poll() {
        Node<E> f = this.first;
        if (f == null) {
            return null;
        }
        return unlinkFirst(f);
    }

    @Override // java.util.Deque, java.util.Queue
    public E remove() {
        return removeFirst();
    }

    @Override // java.util.Deque, java.util.Queue
    public boolean offer(E e) {
        return add(e);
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

    @Override // java.util.Deque
    public E peekFirst() {
        Node<E> f = this.first;
        if (f == null) {
            return null;
        }
        return f.item;
    }

    @Override // java.util.Deque
    public E peekLast() {
        Node<E> l = this.last;
        if (l == null) {
            return null;
        }
        return l.item;
    }

    @Override // java.util.Deque
    public E pollFirst() {
        Node<E> f = this.first;
        if (f == null) {
            return null;
        }
        return unlinkFirst(f);
    }

    @Override // java.util.Deque
    public E pollLast() {
        Node<E> l = this.last;
        if (l == null) {
            return null;
        }
        return unlinkLast(l);
    }

    @Override // java.util.Deque
    public void push(E e) {
        addFirst(e);
    }

    @Override // java.util.Deque
    public E pop() {
        return removeFirst();
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object o) {
        return remove(o);
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object o) {
        if (o == null) {
            for (Node<E> x = this.last; x != null; x = x.prev) {
                if (x.item == null) {
                    unlink(x);
                    return true;
                }
            }
            return false;
        }
        for (Node<E> x2 = this.last; x2 != null; x2 = x2.prev) {
            if (o.equals(x2.item)) {
                unlink(x2);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
    public ListIterator<E> listIterator(int index) {
        checkPositionIndex(index);
        return new ListItr(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class ListItr implements ListIterator<E> {
        private int expectedModCount;
        private Node<E> lastReturned;
        private Node<E> next;
        private int nextIndex;

        ListItr(int index) {
            this.expectedModCount = LinkedList.this.modCount;
            this.next = index == LinkedList.this.size ? null : LinkedList.this.node(index);
            this.nextIndex = index;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.nextIndex < LinkedList.this.size;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public E next() {
            checkForComodification();
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            this.lastReturned = this.next;
            this.next = this.next.next;
            this.nextIndex++;
            return this.lastReturned.item;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.nextIndex > 0;
        }

        @Override // java.util.ListIterator
        public E previous() {
            checkForComodification();
            if (!hasPrevious()) {
                throw new NoSuchElementException();
            }
            Node<E> node = this.next == null ? LinkedList.this.last : this.next.prev;
            this.next = node;
            this.lastReturned = node;
            this.nextIndex--;
            return this.lastReturned.item;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.nextIndex;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.nextIndex - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            checkForComodification();
            if (this.lastReturned == null) {
                throw new IllegalStateException();
            }
            Node<E> lastNext = this.lastReturned.next;
            LinkedList.this.unlink(this.lastReturned);
            if (this.next == this.lastReturned) {
                this.next = lastNext;
            } else {
                this.nextIndex--;
            }
            this.lastReturned = null;
            this.expectedModCount++;
        }

        @Override // java.util.ListIterator
        public void set(E e) {
            if (this.lastReturned == null) {
                throw new IllegalStateException();
            }
            checkForComodification();
            this.lastReturned.item = e;
        }

        @Override // java.util.ListIterator
        public void add(E e) {
            checkForComodification();
            this.lastReturned = null;
            if (this.next == null) {
                LinkedList.this.linkLast(e);
            } else {
                LinkedList.this.linkBefore(e, this.next);
            }
            this.nextIndex++;
            this.expectedModCount++;
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            while (LinkedList.this.modCount == this.expectedModCount && this.nextIndex < LinkedList.this.size) {
                consumer.accept(this.next.item);
                this.lastReturned = this.next;
                this.next = this.next.next;
                this.nextIndex++;
            }
            checkForComodification();
        }

        final void checkForComodification() {
            if (LinkedList.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Node<E> {
        E item;
        Node<E> next;
        Node<E> prev;

        Node(Node<E> prev, E element, Node<E> next) {
            this.item = element;
            this.next = next;
            this.prev = prev;
        }
    }

    @Override // java.util.Deque
    public Iterator<E> descendingIterator() {
        return new DescendingIterator();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class DescendingIterator implements Iterator<E> {
        private final LinkedList<E>.ListItr itr;

        private DescendingIterator() {
            this.itr = new ListItr(LinkedList.this.size());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.itr.hasPrevious();
        }

        @Override // java.util.Iterator
        public E next() {
            return this.itr.previous();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.itr.remove();
        }
    }

    private LinkedList<E> superClone() {
        try {
            return (LinkedList) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    public Object clone() {
        LinkedList<E> clone = superClone();
        clone.last = null;
        clone.first = null;
        clone.size = 0;
        clone.modCount = 0;
        for (Node<E> x = this.first; x != null; x = x.next) {
            clone.add(x.item);
        }
        return clone;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        Object[] result = new Object[this.size];
        int i = 0;
        Node<E> x = this.first;
        while (x != null) {
            result[i] = x.item;
            x = x.next;
            i++;
        }
        return result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.size) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.size));
        }
        int i = 0;
        ?? r1 = tArr;
        Node<E> node = this.first;
        while (node != null) {
            r1[i] = node.item;
            node = node.next;
            i++;
        }
        if (tArr.length > this.size) {
            tArr[this.size] = 0;
        }
        return tArr;
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        s.writeInt(this.size);
        for (Node<E> x = this.first; x != null; x = x.next) {
            s.writeObject(x.item);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        int size = s.readInt();
        for (int i = 0; i < size; i++) {
            linkLast(s.readObject());
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return new LLSpliterator(this, -1, 0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class LLSpliterator<E> implements Spliterator<E> {
        static final int BATCH_UNIT = 1024;
        static final int MAX_BATCH = 33554432;
        int batch;
        Node<E> current;
        int est;
        int expectedModCount;
        final LinkedList<E> list;

        LLSpliterator(LinkedList<E> list, int est, int expectedModCount) {
            this.list = list;
            this.est = est;
            this.expectedModCount = expectedModCount;
        }

        final int getEst() {
            int s = this.est;
            if (s >= 0) {
                return s;
            }
            LinkedList<E> lst = this.list;
            if (lst == null) {
                this.est = 0;
                return 0;
            }
            this.expectedModCount = lst.modCount;
            this.current = lst.first;
            int s2 = lst.size;
            this.est = s2;
            return s2;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return getEst();
        }

        @Override // java.util.Spliterator
        public Spliterator<E> trySplit() {
            int j;
            int s = getEst();
            if (s <= 1) {
                return null;
            }
            Node<E> node = this.current;
            Node<E> p = node;
            if (node != null) {
                int n = this.batch + 1024;
                if (n > s) {
                    n = s;
                }
                if (n > MAX_BATCH) {
                    n = MAX_BATCH;
                }
                Object[] a = new Object[n];
                int j2 = 0;
                while (true) {
                    j = j2 + 1;
                    a[j2] = p.item;
                    Node<E> node2 = p.next;
                    p = node2;
                    if (node2 == null || j >= n) {
                        break;
                    }
                    j2 = j;
                }
                this.current = p;
                this.batch = j;
                this.est = s - j;
                return Spliterators.spliterator(a, 0, j, 16);
            }
            return null;
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            int est = getEst();
            int i = est;
            if (est > 0) {
                Node<E> node = this.current;
                Node<E> node2 = node;
                if (node != null) {
                    this.current = null;
                    this.est = 0;
                    do {
                        E e = node2.item;
                        node2 = node2.next;
                        consumer.accept(e);
                        if (node2 == null) {
                            break;
                        } else {
                            i--;
                        }
                    } while (i > 0);
                }
            }
            if (this.list.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super E> consumer) {
            Node<E> node;
            if (consumer == null) {
                throw new NullPointerException();
            }
            if (getEst() > 0 && (node = this.current) != null) {
                this.est--;
                E e = node.item;
                this.current = node.next;
                consumer.accept(e);
                if (this.list.modCount == this.expectedModCount) {
                    return true;
                }
                throw new ConcurrentModificationException();
            }
            return false;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 16464;
        }
    }

    @Override // java.util.List, java.util.SequencedCollection
    public LinkedList<E> reversed() {
        return new ReverseOrderLinkedListView(this, super.reversed(), super.reversed());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class ReverseOrderLinkedListView<E> extends LinkedList<E> implements Externalizable {
        final LinkedList<E> list;
        final Deque<E> rdeque;
        final List<E> rlist;

        ReverseOrderLinkedListView(LinkedList<E> list, List<E> rlist, Deque<E> rdeque) {
            this.list = list;
            this.rlist = rlist;
            this.rdeque = rdeque;
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return this.rlist.toString();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection<?> c) {
            return this.rlist.retainAll(c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection<?> c) {
            return this.rlist.removeAll(c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection<?> c) {
            return this.rlist.containsAll(c);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.rlist.isEmpty();
        }

        @Override // java.util.Collection
        public Stream<E> parallelStream() {
            return this.rlist.parallelStream();
        }

        @Override // java.util.Collection
        public Stream<E> stream() {
            return this.rlist.stream();
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate<? super E> filter) {
            return this.rlist.removeIf(filter);
        }

        @Override // java.util.Collection
        public <T> T[] toArray(IntFunction<T[]> intFunction) {
            return (T[]) this.rlist.toArray(intFunction);
        }

        @Override // java.lang.Iterable
        public void forEach(Consumer<? super E> action) {
            this.rlist.forEach(action);
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            return this.rlist.iterator();
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.Set
        public int hashCode() {
            return this.rlist.hashCode();
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.Set
        public boolean equals(Object o) {
            return this.rlist.equals(o);
        }

        @Override // java.util.AbstractList, java.util.List
        public List<E> subList(int fromIndex, int toIndex) {
            return this.rlist.subList(fromIndex, toIndex);
        }

        @Override // java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator() {
            return this.rlist.listIterator();
        }

        @Override // java.util.List
        public void sort(Comparator<? super E> c) {
            this.rlist.sort(c);
        }

        @Override // java.util.List
        public void replaceAll(UnaryOperator<E> operator) {
            this.rlist.replaceAll(operator);
        }

        @Override // java.util.LinkedList, java.util.List, java.util.SequencedCollection
        public LinkedList<E> reversed() {
            return this.list;
        }

        @Override // java.util.LinkedList, java.util.Collection, java.lang.Iterable
        public Spliterator<E> spliterator() {
            return this.rlist.spliterator();
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) this.rlist.toArray(tArr);
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return this.rlist.toArray();
        }

        @Override // java.util.LinkedList, java.util.Deque
        public Iterator<E> descendingIterator() {
            return this.rdeque.descendingIterator();
        }

        @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<E> listIterator(int index) {
            return this.rlist.listIterator(index);
        }

        @Override // java.util.LinkedList, java.util.Deque
        public boolean removeLastOccurrence(Object o) {
            return this.rdeque.removeLastOccurrence(o);
        }

        @Override // java.util.LinkedList, java.util.Deque
        public boolean removeFirstOccurrence(Object o) {
            return this.rdeque.removeFirstOccurrence(o);
        }

        @Override // java.util.LinkedList, java.util.Deque
        public E pop() {
            return this.rdeque.pop();
        }

        @Override // java.util.LinkedList, java.util.Deque
        public void push(E e) {
            this.rdeque.push(e);
        }

        @Override // java.util.LinkedList, java.util.Deque
        public E pollLast() {
            return this.rdeque.pollLast();
        }

        @Override // java.util.LinkedList, java.util.Deque
        public E pollFirst() {
            return this.rdeque.pollFirst();
        }

        @Override // java.util.LinkedList, java.util.Deque
        public E peekLast() {
            return this.rdeque.peekLast();
        }

        @Override // java.util.LinkedList, java.util.Deque
        public E peekFirst() {
            return this.rdeque.peekFirst();
        }

        @Override // java.util.LinkedList, java.util.Deque
        public boolean offerLast(E e) {
            return this.rdeque.offerLast(e);
        }

        @Override // java.util.LinkedList, java.util.Deque
        public boolean offerFirst(E e) {
            return this.rdeque.offerFirst(e);
        }

        @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
        public boolean offer(E e) {
            return this.rdeque.offer(e);
        }

        @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
        public E remove() {
            return this.rdeque.remove();
        }

        @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
        public E poll() {
            return this.rdeque.poll();
        }

        @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
        public E element() {
            return this.rdeque.element();
        }

        @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
        public E peek() {
            return this.rdeque.peek();
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
        public int lastIndexOf(Object o) {
            return this.rlist.lastIndexOf(o);
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
        public int indexOf(Object o) {
            return this.rlist.indexOf(o);
        }

        @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public E remove(int index) {
            return this.rlist.remove(index);
        }

        @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public void add(int index, E element) {
            this.rlist.add(index, element);
        }

        @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public E set(int index, E element) {
            return this.rlist.set(index, element);
        }

        @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public E get(int index) {
            return this.rlist.get(index);
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.rlist.clear();
        }

        @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public boolean addAll(int index, Collection<? extends E> c) {
            return this.rlist.addAll(index, c);
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection<? extends E> c) {
            return this.rlist.addAll(c);
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            return this.rlist.remove(o);
        }

        @Override // java.util.LinkedList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection
        public boolean add(E e) {
            return this.rlist.add(e);
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.rlist.size();
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return this.rlist.contains(o);
        }

        @Override // java.util.LinkedList, java.util.List, java.util.SequencedCollection
        public void addLast(E e) {
            this.rdeque.addLast(e);
        }

        @Override // java.util.LinkedList, java.util.List, java.util.SequencedCollection
        public void addFirst(E e) {
            this.rdeque.addFirst(e);
        }

        @Override // java.util.LinkedList, java.util.List, java.util.SequencedCollection
        public E removeLast() {
            return this.rdeque.removeLast();
        }

        @Override // java.util.LinkedList, java.util.List, java.util.SequencedCollection
        public E removeFirst() {
            return this.rdeque.removeFirst();
        }

        @Override // java.util.LinkedList, java.util.List, java.util.SequencedCollection
        public E getLast() {
            return this.rdeque.getLast();
        }

        @Override // java.util.LinkedList, java.util.List, java.util.SequencedCollection
        public E getFirst() {
            return this.rdeque.getFirst();
        }

        @Override // java.io.Externalizable
        public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
            throw new InvalidObjectException("not serializable");
        }

        @Override // java.io.Externalizable
        public void writeExternal(ObjectOutput out) throws IOException {
            throw new InvalidObjectException("not serializable");
        }
    }
}
