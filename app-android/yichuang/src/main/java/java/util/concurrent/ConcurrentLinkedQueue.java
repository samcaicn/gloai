package java.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Queue;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ConcurrentLinkedQueue<E> extends AbstractQueue<E> implements Queue<E>, Serializable {
    private static final VarHandle HEAD;
    static final VarHandle ITEM;
    private static final int MAX_HOPS = 8;
    static final VarHandle NEXT;
    private static final VarHandle TAIL;
    private static final long serialVersionUID = 196745693267521676L;
    volatile transient Node<E> head;
    private volatile transient Node<E> tail;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Node<E> {
        volatile E item;
        volatile Node<E> next;

        Node(E item) {
            (void) ConcurrentLinkedQueue.ITEM.set(this, item);
        }

        Node() {
        }

        void appendRelaxed(Node<E> next) {
            (void) ConcurrentLinkedQueue.NEXT.set(this, next);
        }

        boolean casItem(E cmp, E val) {
            return (boolean) ConcurrentLinkedQueue.ITEM.compareAndSet(this, cmp, val);
        }
    }

    public ConcurrentLinkedQueue() {
        Node<E> node = new Node<>();
        this.tail = node;
        this.head = node;
    }

    public ConcurrentLinkedQueue(Collection<? extends E> c) {
        Node<E> h = null;
        Node<E> t = null;
        for (E e : c) {
            Node<E> newNode = new Node<>(Objects.requireNonNull(e));
            if (h == null) {
                t = newNode;
                h = newNode;
            } else {
                t.appendRelaxed(newNode);
                t = newNode;
            }
        }
        if (h == null) {
            Node<E> node = new Node<>();
            t = node;
            h = node;
        }
        this.head = h;
        this.tail = t;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean add(E e) {
        return offer(e);
    }

    final void updateHead(Node<E> h, Node<E> p) {
        if (h != p && (boolean) HEAD.compareAndSet(this, h, p)) {
            (void) NEXT.setRelease(h, h);
        }
    }

    final Node<E> succ(Node<E> p) {
        Node<E> p2 = p.next;
        return p == p2 ? this.head : p2;
    }

    private boolean tryCasSuccessor(Node<E> pred, Node<E> c, Node<E> p) {
        if (pred != null) {
            return (boolean) NEXT.compareAndSet(pred, c, p);
        }
        if ((boolean) HEAD.compareAndSet(this, c, p)) {
            (void) NEXT.setRelease(c, c);
            return true;
        }
        return false;
    }

    private Node<E> skipDeadNodes(Node<E> pred, Node<E> c, Node<E> p, Node<E> q) {
        if (q == null) {
            if (c == p) {
                return pred;
            }
            q = p;
        }
        return (!tryCasSuccessor(pred, c, q) || (pred != null && (Object) ITEM.get(pred) == null)) ? p : pred;
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        Node<E> t;
        Node<E> newNode = new Node<>(Objects.requireNonNull(e));
        Node<E> t2 = this.tail;
        Node<E> p = t2;
        while (true) {
            Node<E> q = p.next;
            if (q == null) {
                if ((boolean) NEXT.compareAndSet(p, null, newNode)) {
                    break;
                }
            } else if (p == q) {
                Node<E> t3 = this.tail;
                p = t2 != t3 ? t3 : this.head;
                t2 = t3;
            } else {
                if (p != t2) {
                    Node<E> node = this.tail;
                    t = node;
                    if (t2 != node) {
                        t2 = t;
                        p = t;
                    } else {
                        t2 = t;
                    }
                }
                t = q;
                p = t;
            }
        }
        if (p != t2) {
            (boolean) TAIL.weakCompareAndSet(this, t2, newNode);
            return true;
        }
        return true;
    }

    @Override // java.util.Queue
    public E poll() {
        while (true) {
            Node<E> h = this.head;
            Node<E> p = h;
            while (true) {
                E item = p.item;
                if (item != null && p.casItem(item, null)) {
                    if (p != h) {
                        Node<E> q = p.next;
                        updateHead(h, q != null ? q : p);
                    }
                    return item;
                }
                Node<E> q2 = p.next;
                if (q2 == null) {
                    updateHead(h, p);
                    return null;
                }
                if (p == q2) {
                    break;
                }
                p = q2;
            }
        }
    }

    @Override // java.util.Queue
    public E peek() {
        Node<E> h;
        Node<E> p;
        E item;
        Node<E> q;
        loop0: while (true) {
            h = this.head;
            p = h;
            while (true) {
                item = p.item;
                if (item != null || (q = p.next) == null) {
                    break loop0;
                }
                if (p == q) {
                    break;
                }
                p = q;
            }
        }
        updateHead(h, p);
        return item;
    }

    Node<E> first() {
        Node<E> h;
        Node<E> p;
        boolean hasItem;
        Node<E> q;
        loop0: while (true) {
            h = this.head;
            p = h;
            while (true) {
                hasItem = p.item != null;
                if (hasItem || (q = p.next) == null) {
                    break loop0;
                }
                if (p == q) {
                    break;
                }
                p = q;
            }
        }
        updateHead(h, p);
        if (hasItem) {
            return p;
        }
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return first() == null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        int count;
        loop0: while (true) {
            count = 0;
            Node<E> p = first();
            while (p != null && (p.item == null || (count = count + 1) != Integer.MAX_VALUE)) {
                Node<E> p2 = p.next;
                if (p == p2) {
                    break;
                }
                p = p2;
            }
        }
        return count;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (o == null) {
            return false;
        }
        while (true) {
            Node<E> p = this.head;
            Node<E> pred = null;
            while (p != null) {
                Node<E> q = p.next;
                E item = p.item;
                if (item != null) {
                    if (o.equals(item)) {
                        return true;
                    }
                    pred = p;
                    p = q;
                } else {
                    Node<E> c = p;
                    while (q != null && q.item == null) {
                        Node<E> p2 = q;
                        if (p == q) {
                            break;
                        }
                        q = p2.next;
                        p = p2;
                    }
                    pred = skipDeadNodes(pred, c, p, q);
                    p = q;
                }
            }
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        if (o == null) {
            return false;
        }
        while (true) {
            Node<E> p = this.head;
            Node<E> pred = null;
            while (p != null) {
                Node<E> q = p.next;
                E item = p.item;
                if (item != null) {
                    if (o.equals(item) && p.casItem(item, null)) {
                        skipDeadNodes(pred, p, p, q);
                        return true;
                    }
                    pred = p;
                    p = q;
                } else {
                    Node<E> c = p;
                    while (q != null && q.item == null) {
                        Node<E> p2 = q;
                        if (p == q) {
                            break;
                        }
                        q = p2.next;
                        p = p2;
                    }
                    pred = skipDeadNodes(pred, c, p, q);
                    p = q;
                }
            }
            return false;
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        Node<E> t;
        if (c == this) {
            throw new IllegalArgumentException();
        }
        Node<E> beginningOfTheEnd = null;
        Node<E> last = null;
        for (E e : c) {
            Node<E> newNode = new Node<>(Objects.requireNonNull(e));
            if (beginningOfTheEnd == null) {
                last = newNode;
                beginningOfTheEnd = newNode;
            } else {
                last.appendRelaxed(newNode);
                last = newNode;
            }
        }
        if (beginningOfTheEnd == null) {
            return false;
        }
        Node<E> t2 = this.tail;
        Node<E> p = t2;
        while (true) {
            Node<E> q = p.next;
            if (q == null) {
                if ((boolean) NEXT.compareAndSet(p, null, beginningOfTheEnd)) {
                    break;
                }
            } else if (p == q) {
                Node<E> t3 = this.tail;
                p = t2 != t3 ? t3 : this.head;
                t2 = t3;
            } else {
                if (p != t2) {
                    Node<E> node = this.tail;
                    t = node;
                    if (t2 != node) {
                        t2 = t;
                        p = t;
                    } else {
                        t2 = t;
                    }
                }
                t = q;
                p = t;
            }
        }
        if (!(boolean) TAIL.weakCompareAndSet(this, t2, last)) {
            Node<E> t4 = this.tail;
            if (last.next == null) {
                (boolean) TAIL.weakCompareAndSet(this, t4, last);
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        int charLength;
        int size;
        String[] a = null;
        loop0: while (true) {
            charLength = 0;
            size = 0;
            Node<E> p = first();
            while (p != null) {
                E item = p.item;
                if (item != null) {
                    if (a == null) {
                        a = new String[4];
                    } else if (size == a.length) {
                        a = (String[]) Arrays.copyOf(a, size * 2);
                    }
                    String s = item.toString();
                    a[size] = s;
                    charLength += s.length();
                    size++;
                }
                Node<E> p2 = p.next;
                if (p == p2) {
                    break;
                }
                p = p2;
            }
        }
        if (size == 0) {
            return "[]";
        }
        return Helpers.toString(a, size, charLength);
    }

    private Object[] toArrayInternal(Object[] a) {
        int size;
        Object[] x = a;
        loop0: while (true) {
            size = 0;
            Node<E> p = first();
            while (p != null) {
                E item = p.item;
                if (item != null) {
                    if (x == null) {
                        x = new Object[4];
                    } else if (size == x.length) {
                        x = Arrays.copyOf(x, (size + 4) * 2);
                    }
                    x[size] = item;
                    size++;
                }
                Node<E> p2 = p.next;
                if (p == p2) {
                    break;
                }
                p = p2;
            }
        }
        if (x == null) {
            return new Object[0];
        }
        if (a == null || size > a.length) {
            return size == x.length ? x : Arrays.copyOf(x, size);
        }
        if (a != x) {
            System.arraycopy(x, 0, a, 0, size);
        }
        if (size < a.length) {
            a[size] = null;
        }
        return a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        return toArrayInternal(null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        Objects.requireNonNull(tArr);
        return (T[]) toArrayInternal(tArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new Itr();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class Itr implements Iterator<E> {
        private Node<E> lastRet;
        private E nextItem;
        private Node<E> nextNode;

        Itr() {
            Node<E> p;
            loop0: while (true) {
                p = ConcurrentLinkedQueue.this.head;
                while (true) {
                    E item = p.item;
                    if (item != null) {
                        this.nextNode = p;
                        this.nextItem = item;
                        break loop0;
                    }
                    Node<E> q = p.next;
                    if (q == null) {
                        break loop0;
                    } else if (p == q) {
                        break;
                    } else {
                        p = q;
                    }
                }
            }
            ConcurrentLinkedQueue.this.updateHead(p, p);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.nextItem != null;
        }

        @Override // java.util.Iterator
        public E next() {
            Node<E> pred = this.nextNode;
            if (pred == null) {
                throw new NoSuchElementException();
            }
            this.lastRet = pred;
            E item = null;
            Node<E> p = ConcurrentLinkedQueue.this.succ(pred);
            while (p != null) {
                E e = p.item;
                item = e;
                if (e != null) {
                    break;
                }
                Node<E> q = ConcurrentLinkedQueue.this.succ(p);
                if (q != null) {
                    (boolean) ConcurrentLinkedQueue.NEXT.compareAndSet(pred, p, q);
                }
                p = q;
            }
            this.nextNode = p;
            E x = this.nextItem;
            this.nextItem = item;
            return x;
        }

        @Override // java.util.Iterator
        public void remove() {
            Node<E> l = this.lastRet;
            if (l == null) {
                throw new IllegalStateException();
            }
            l.item = null;
            this.lastRet = null;
        }
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        Node<E> p = first();
        while (p != null) {
            E item = p.item;
            if (item != null) {
                s.writeObject(item);
            }
            p = succ(p);
        }
        s.writeObject(null);
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        Node<E> h = null;
        Node<E> t = null;
        while (true) {
            Object item = s.readObject();
            if (item == null) {
                break;
            }
            Node<E> newNode = new Node<>(item);
            if (h == null) {
                t = newNode;
                h = newNode;
            } else {
                t.appendRelaxed(newNode);
                t = newNode;
            }
        }
        if (h == null) {
            Node<E> node = new Node<>();
            t = node;
            h = node;
        }
        this.head = h;
        this.tail = t;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class CLQSpliterator implements Spliterator<E> {
        static final int MAX_BATCH = 33554432;
        int batch;
        Node<E> current;
        boolean exhausted;

        CLQSpliterator() {
        }

        @Override // java.util.Spliterator
        public Spliterator<E> trySplit() {
            Node<E> current = current();
            Node<E> p = current;
            if (current != null) {
                Node<E> node = p.next;
                Node<E> q = node;
                if (node != null) {
                    int i = 0;
                    int n = Math.min(this.batch + 1, MAX_BATCH);
                    this.batch = n;
                    Object[] a = null;
                    do {
                        E e = p.item;
                        if (e != null) {
                            if (a == null) {
                                a = new Object[n];
                            }
                            a[i] = e;
                            i++;
                        }
                        Node<E> p2 = q;
                        if (p != q) {
                            p = p2;
                        } else {
                            p = ConcurrentLinkedQueue.this.first();
                        }
                        if (p == null) {
                            break;
                        }
                        Node<E> node2 = p.next;
                        q = node2;
                        if (node2 == null) {
                            break;
                        }
                    } while (i < n);
                    setCurrent(p);
                    if (i == 0) {
                        return null;
                    }
                    return Spliterators.spliterator(a, 0, i, 4368);
                }
            }
            return null;
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> action) {
            Objects.requireNonNull(action);
            Node<E> p = current();
            if (p != null) {
                this.current = null;
                this.exhausted = true;
                ConcurrentLinkedQueue.this.forEachFrom(action, p);
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super E> consumer) {
            E e;
            Objects.requireNonNull(consumer);
            Node<E> current = current();
            Node<E> node = current;
            if (current == null) {
                return false;
            }
            do {
                e = node.item;
                Node<E> node2 = node.next;
                if (node != node2) {
                    node = node2;
                } else {
                    node = ConcurrentLinkedQueue.this.first();
                }
                if (e != null) {
                    break;
                }
            } while (node != null);
            setCurrent(node);
            if (e != null) {
                consumer.accept(e);
                return true;
            }
            return false;
        }

        private void setCurrent(Node<E> p) {
            this.current = p;
            if (p == null) {
                this.exhausted = true;
            }
        }

        private Node<E> current() {
            Node<E> p = this.current;
            if (p != null || this.exhausted) {
                return p;
            }
            Node<E> p2 = ConcurrentLinkedQueue.this.first();
            setCurrent(p2);
            return p2;
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return Long.MAX_VALUE;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 4368;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return new CLQSpliterator();
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        return bulkRemove(filter);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.ConcurrentLinkedQueue$$ExternalSyntheticLambda1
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
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.ConcurrentLinkedQueue$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ConcurrentLinkedQueue.lambda$retainAll$1(Collection.this, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$retainAll$1(Collection c, Object e) {
        return !c.contains(e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$clear$2(Object e) {
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        bulkRemove(new Predicate() { // from class: java.util.concurrent.ConcurrentLinkedQueue$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ConcurrentLinkedQueue.lambda$clear$2(obj);
            }
        });
    }

    private boolean bulkRemove(Predicate<? super E> filter) {
        boolean removed = false;
        while (true) {
            int hops = 8;
            Node<E> p = this.head;
            Node<E> c = p;
            Node<E> pred = null;
            while (p != null) {
                Node<E> q = p.next;
                E item = p.item;
                boolean z = item != null;
                boolean pAlive = z;
                if (z && filter.test(item)) {
                    if (p.casItem(item, null)) {
                        removed = true;
                    }
                    pAlive = false;
                }
                if (pAlive || q == null || hops - 1 == 0) {
                    if (c != p) {
                        Node<E> c2 = p;
                        if (tryCasSuccessor(pred, c, p)) {
                            c = c2;
                        }
                        hops = 8;
                        Node<E> pred2 = p;
                        pred = pred2;
                        c = q;
                    }
                    if (pAlive) {
                        hops = 8;
                        Node<E> pred22 = p;
                        pred = pred22;
                        c = q;
                    }
                } else if (p == q) {
                    break;
                }
                p = q;
            }
            return removed;
        }
    }

    void forEachFrom(Consumer<? super E> consumer, Node<E> node) {
        Node<E> node2 = null;
        while (node != null) {
            Node<E> node3 = node.next;
            E e = node.item;
            if (e != null) {
                consumer.accept(e);
                node2 = node;
                node = node3;
            } else {
                Node<E> node4 = node;
                while (node3 != null && node3.item == null) {
                    Node<E> node5 = node3;
                    if (node == node3) {
                        node2 = null;
                        node = this.head;
                        break;
                    } else {
                        node3 = node5.next;
                        node = node5;
                    }
                }
                node2 = skipDeadNodes(node2, node4, node, node3);
                node = node3;
            }
        }
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> action) {
        Objects.requireNonNull(action);
        forEachFrom(action, this.head);
    }

    static {
        try {
            MethodHandles.Lookup l = MethodHandles.lookup();
            HEAD = l.findVarHandle(ConcurrentLinkedQueue.class, "head", Node.class);
            TAIL = l.findVarHandle(ConcurrentLinkedQueue.class, "tail", Node.class);
            ITEM = l.findVarHandle(Node.class, "item", Object.class);
            NEXT = l.findVarHandle(Node.class, "next", Node.class);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
