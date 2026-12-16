package java.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractQueue;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Spliterator;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class LinkedBlockingDeque<E> extends AbstractQueue<E> implements BlockingDeque<E>, Serializable {
    private static final long serialVersionUID = -387911632671998426L;
    private final int capacity;
    private transient int count;
    transient Node<E> first;
    transient Node<E> last;
    final ReentrantLock lock;
    private final Condition notEmpty;
    private final Condition notFull;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Node<E> {
        E item;
        Node<E> next;
        Node<E> prev;

        Node(E x) {
            this.item = x;
        }
    }

    public LinkedBlockingDeque() {
        this(Integer.MAX_VALUE);
    }

    public LinkedBlockingDeque(int capacity) {
        this.lock = new ReentrantLock();
        this.notEmpty = this.lock.newCondition();
        this.notFull = this.lock.newCondition();
        if (capacity <= 0) {
            throw new IllegalArgumentException();
        }
        this.capacity = capacity;
    }

    public LinkedBlockingDeque(Collection<? extends E> c) {
        this(Integer.MAX_VALUE);
        addAll(c);
    }

    private boolean linkFirst(Node<E> node) {
        if (this.count >= this.capacity) {
            return false;
        }
        Node<E> f = this.first;
        node.next = f;
        this.first = node;
        if (this.last == null) {
            this.last = node;
        } else {
            f.prev = node;
        }
        this.count++;
        this.notEmpty.signal();
        return true;
    }

    private boolean linkLast(Node<E> node) {
        if (this.count >= this.capacity) {
            return false;
        }
        Node<E> l = this.last;
        node.prev = l;
        this.last = node;
        if (this.first == null) {
            this.first = node;
        } else {
            l.next = node;
        }
        this.count++;
        this.notEmpty.signal();
        return true;
    }

    private E unlinkFirst() {
        Node<E> f = this.first;
        if (f == null) {
            return null;
        }
        Node<E> n = f.next;
        E item = f.item;
        f.item = null;
        f.next = f;
        this.first = n;
        if (n == null) {
            this.last = null;
        } else {
            n.prev = null;
        }
        this.count--;
        this.notFull.signal();
        return item;
    }

    private E unlinkLast() {
        Node<E> l = this.last;
        if (l == null) {
            return null;
        }
        Node<E> p = l.prev;
        E item = l.item;
        l.item = null;
        l.prev = l;
        this.last = p;
        if (p == null) {
            this.first = null;
        } else {
            p.next = null;
        }
        this.count--;
        this.notFull.signal();
        return item;
    }

    void unlink(Node<E> x) {
        Node<E> p = x.prev;
        Node<E> n = x.next;
        if (p == null) {
            unlinkFirst();
            return;
        }
        if (n == null) {
            unlinkLast();
            return;
        }
        p.next = n;
        n.prev = p;
        x.item = null;
        this.count--;
        this.notFull.signal();
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.Deque, java.util.SequencedCollection
    public void addFirst(E e) {
        if (!offerFirst(e)) {
            throw new IllegalStateException("Deque full");
        }
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.Deque, java.util.SequencedCollection
    public void addLast(E e) {
        if (!offerLast(e)) {
            throw new IllegalStateException("Deque full");
        }
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.Deque
    public boolean offerFirst(E e) {
        if (e == null) {
            throw new NullPointerException();
        }
        Node<E> node = new Node<>(e);
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return linkFirst(node);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.Deque
    public boolean offerLast(E e) {
        if (e == null) {
            throw new NullPointerException();
        }
        Node<E> node = new Node<>(e);
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return linkLast(node);
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingDeque
    public void putFirst(E e) throws InterruptedException {
        if (e == null) {
            throw new NullPointerException();
        }
        Node<E> node = new Node<>(e);
        ReentrantLock lock = this.lock;
        lock.lock();
        while (!linkFirst(node)) {
            try {
                this.notFull.await();
            } finally {
                lock.unlock();
            }
        }
    }

    @Override // java.util.concurrent.BlockingDeque
    public void putLast(E e) throws InterruptedException {
        if (e == null) {
            throw new NullPointerException();
        }
        Node<E> node = new Node<>(e);
        ReentrantLock lock = this.lock;
        lock.lock();
        while (!linkLast(node)) {
            try {
                this.notFull.await();
            } finally {
                lock.unlock();
            }
        }
    }

    @Override // java.util.concurrent.BlockingDeque
    public boolean offerFirst(E e, long timeout, TimeUnit unit) throws InterruptedException {
        if (e == null) {
            throw new NullPointerException();
        }
        Node<E> node = new Node<>(e);
        long nanos = unit.toNanos(timeout);
        ReentrantLock lock = this.lock;
        lock.lockInterruptibly();
        while (!linkFirst(node)) {
            try {
                if (nanos > 0) {
                    nanos = this.notFull.awaitNanos(nanos);
                } else {
                    lock.unlock();
                    return false;
                }
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        }
        lock.unlock();
        return true;
    }

    @Override // java.util.concurrent.BlockingDeque
    public boolean offerLast(E e, long timeout, TimeUnit unit) throws InterruptedException {
        if (e == null) {
            throw new NullPointerException();
        }
        Node<E> node = new Node<>(e);
        long nanos = unit.toNanos(timeout);
        ReentrantLock lock = this.lock;
        lock.lockInterruptibly();
        while (!linkLast(node)) {
            try {
                if (nanos > 0) {
                    nanos = this.notFull.awaitNanos(nanos);
                } else {
                    lock.unlock();
                    return false;
                }
            } catch (Throwable th) {
                lock.unlock();
                throw th;
            }
        }
        lock.unlock();
        return true;
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E removeFirst() {
        E x = pollFirst();
        if (x == null) {
            throw new NoSuchElementException();
        }
        return x;
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E removeLast() {
        E x = pollLast();
        if (x == null) {
            throw new NoSuchElementException();
        }
        return x;
    }

    @Override // java.util.Deque
    public E pollFirst() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return unlinkFirst();
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Deque
    public E pollLast() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return unlinkLast();
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingDeque
    public E takeFirst() throws InterruptedException {
        ReentrantLock lock = this.lock;
        lock.lock();
        while (true) {
            try {
                E x = unlinkFirst();
                if (x != null) {
                    return x;
                }
                this.notEmpty.await();
            } finally {
                lock.unlock();
            }
        }
    }

    @Override // java.util.concurrent.BlockingDeque
    public E takeLast() throws InterruptedException {
        ReentrantLock lock = this.lock;
        lock.lock();
        while (true) {
            try {
                E x = unlinkLast();
                if (x != null) {
                    return x;
                }
                this.notEmpty.await();
            } finally {
                lock.unlock();
            }
        }
    }

    @Override // java.util.concurrent.BlockingDeque
    public E pollFirst(long timeout, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(timeout);
        ReentrantLock lock = this.lock;
        lock.lockInterruptibly();
        while (true) {
            try {
                E x = unlinkFirst();
                if (x != null) {
                    return x;
                }
                if (nanos > 0) {
                    nanos = this.notEmpty.awaitNanos(nanos);
                } else {
                    lock.unlock();
                    return null;
                }
            } finally {
                lock.unlock();
            }
        }
    }

    @Override // java.util.concurrent.BlockingDeque
    public E pollLast(long timeout, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(timeout);
        ReentrantLock lock = this.lock;
        lock.lockInterruptibly();
        while (true) {
            try {
                E x = unlinkLast();
                if (x != null) {
                    return x;
                }
                if (nanos > 0) {
                    nanos = this.notEmpty.awaitNanos(nanos);
                } else {
                    lock.unlock();
                    return null;
                }
            } finally {
                lock.unlock();
            }
        }
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E getFirst() {
        E x = peekFirst();
        if (x == null) {
            throw new NoSuchElementException();
        }
        return x;
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E getLast() {
        E x = peekLast();
        if (x == null) {
            throw new NoSuchElementException();
        }
        return x;
    }

    @Override // java.util.Deque
    public E peekFirst() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return this.first == null ? null : this.first.item;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.Deque
    public E peekLast() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return this.last == null ? null : this.last.item;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.Deque
    public boolean removeFirstOccurrence(Object o) {
        if (o == null) {
            return false;
        }
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            for (Node<E> p = this.first; p != null; p = p.next) {
                if (o.equals(p.item)) {
                    unlink(p);
                    lock.unlock();
                    return true;
                }
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.Deque
    public boolean removeLastOccurrence(Object o) {
        if (o == null) {
            return false;
        }
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            for (Node<E> p = this.last; p != null; p = p.prev) {
                if (o.equals(p.item)) {
                    unlink(p);
                    lock.unlock();
                    return true;
                }
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean add(E e) {
        addLast(e);
        return true;
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        return offerLast(e);
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public void put(E e) throws InterruptedException {
        putLast(e);
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public boolean offer(E e, long timeout, TimeUnit unit) throws InterruptedException {
        return offerLast(e, timeout, unit);
    }

    @Override // java.util.AbstractQueue, java.util.Queue
    public E remove() {
        return removeFirst();
    }

    @Override // java.util.Queue
    public E poll() {
        return pollFirst();
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        return takeFirst();
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.concurrent.BlockingQueue
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        return pollFirst(timeout, unit);
    }

    @Override // java.util.AbstractQueue, java.util.Queue
    public E element() {
        return getFirst();
    }

    @Override // java.util.Queue
    public E peek() {
        return peekFirst();
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return this.capacity - this.count;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c) {
        return drainTo(c, Integer.MAX_VALUE);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> collection, int i) {
        Objects.requireNonNull(collection);
        if (collection == this) {
            throw new IllegalArgumentException();
        }
        if (i <= 0) {
            return 0;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            int min = Math.min(i, this.count);
            for (int i2 = 0; i2 < min; i2++) {
                collection.add(this.first.item);
                unlinkFirst();
            }
            return min;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.concurrent.BlockingDeque, java.util.Deque
    public void push(E e) {
        addFirst(e);
    }

    @Override // java.util.Deque
    public E pop() {
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        return removeFirstOccurrence(o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            return this.count;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (o == null) {
            return false;
        }
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            for (Node<E> p = this.first; p != null; p = p.next) {
                if (o.equals(p.item)) {
                    lock.unlock();
                    return true;
                }
            }
            return false;
        } finally {
            lock.unlock();
        }
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        if (c == this) {
            throw new IllegalArgumentException();
        }
        Node<E> beg = null;
        Node<E> end = null;
        int n = 0;
        for (E e : c) {
            Objects.requireNonNull(e);
            n++;
            Node<E> newNode = new Node<>(e);
            if (beg == null) {
                end = newNode;
                beg = newNode;
            } else {
                end.next = newNode;
                newNode.prev = end;
                end = newNode;
            }
        }
        if (beg == null) {
            return false;
        }
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            if (this.count + n <= this.capacity) {
                beg.prev = this.last;
                if (this.first == null) {
                    this.first = beg;
                } else {
                    this.last.next = beg;
                }
                this.last = end;
                this.count += n;
                this.notEmpty.signalAll();
                lock.unlock();
                return true;
            }
            lock.unlock();
            return super.addAll(c);
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public Object[] toArray() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            Object[] a = new Object[this.count];
            int k = 0;
            Node<E> p = this.first;
            while (p != null) {
                int k2 = k + 1;
                a[k] = p.item;
                p = p.next;
                k = k2;
            }
            return a;
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // java.util.AbstractCollection, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        try {
            if (tArr.length < this.count) {
                tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.count);
            }
            int i = 0;
            Node<E> node = this.first;
            while (node != null) {
                tArr[i] = node.item;
                node = node.next;
                i++;
            }
            if (tArr.length > i) {
                tArr[i] = 0;
            }
            return tArr;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return Helpers.collectionToString(this);
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            Node<E> f = this.first;
            while (f != null) {
                f.item = null;
                Node<E> n = f.next;
                f.prev = null;
                f.next = null;
                f = n;
            }
            this.last = null;
            this.first = null;
            this.count = 0;
            this.notFull.signalAll();
        } finally {
            lock.unlock();
        }
    }

    Node<E> succ(Node<E> p) {
        Node<E> p2 = p.next;
        return p == p2 ? this.first : p2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new Itr();
    }

    @Override // java.util.Deque
    public Iterator<E> descendingIterator() {
        return new DescendingItr();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private abstract class AbstractItr implements Iterator<E> {
        private Node<E> lastRet;
        Node<E> next;
        E nextItem;

        abstract Node<E> firstNode();

        abstract Node<E> nextNode(Node<E> node);

        private Node<E> succ(Node<E> p) {
            Node<E> p2 = nextNode(p);
            return p == p2 ? firstNode() : p2;
        }

        AbstractItr() {
            ReentrantLock lock = LinkedBlockingDeque.this.lock;
            lock.lock();
            try {
                Node<E> firstNode = firstNode();
                this.next = firstNode;
                if (firstNode != null) {
                    this.nextItem = this.next.item;
                }
            } finally {
                lock.unlock();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.next != null;
        }

        @Override // java.util.Iterator
        public E next() {
            Node<E> p = this.next;
            if (p == null) {
                throw new NoSuchElementException();
            }
            this.lastRet = p;
            E x = this.nextItem;
            ReentrantLock lock = LinkedBlockingDeque.this.lock;
            lock.lock();
            E e = null;
            try {
                Node<E> p2 = nextNode(p);
                while (p2 != null) {
                    E e2 = p2.item;
                    e = e2;
                    if (e2 != null) {
                        break;
                    }
                    p2 = succ(p2);
                }
                this.next = p2;
                this.nextItem = e;
                return x;
            } finally {
                lock.unlock();
            }
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> action) {
            int n;
            Objects.requireNonNull(action);
            Node<E> node = this.next;
            Node<E> p = node;
            if (node == null) {
                return;
            }
            this.lastRet = p;
            this.next = null;
            ReentrantLock lock = LinkedBlockingDeque.this.lock;
            Object[] es = null;
            int len = 1;
            do {
                lock.lock();
                if (es == null) {
                    try {
                        Node<E> q = nextNode(p);
                        p = q;
                        while (q != null && (q.item == null || (len = len + 1) != 64)) {
                            q = succ(q);
                        }
                        es = new Object[len];
                        es[0] = this.nextItem;
                        this.nextItem = null;
                        n = 1;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                } else {
                    n = 0;
                }
                while (p != null && n < len) {
                    E e = p.item;
                    es[n] = e;
                    if (e != null) {
                        this.lastRet = p;
                        n++;
                    }
                    p = succ(p);
                }
                lock.unlock();
                for (int i = 0; i < n; i++) {
                    action.accept(es[i]);
                }
                if (n <= 0) {
                    return;
                }
            } while (p != null);
        }

        @Override // java.util.Iterator
        public void remove() {
            Node<E> n = this.lastRet;
            if (n == null) {
                throw new IllegalStateException();
            }
            this.lastRet = null;
            ReentrantLock lock = LinkedBlockingDeque.this.lock;
            lock.lock();
            try {
                if (n.item != null) {
                    LinkedBlockingDeque.this.unlink(n);
                }
            } finally {
                lock.unlock();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class Itr extends LinkedBlockingDeque<E>.AbstractItr {
        Itr() {
            super();
        }

        @Override // java.util.concurrent.LinkedBlockingDeque.AbstractItr
        Node<E> firstNode() {
            return LinkedBlockingDeque.this.first;
        }

        @Override // java.util.concurrent.LinkedBlockingDeque.AbstractItr
        Node<E> nextNode(Node<E> n) {
            return n.next;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class DescendingItr extends LinkedBlockingDeque<E>.AbstractItr {
        DescendingItr() {
            super();
        }

        @Override // java.util.concurrent.LinkedBlockingDeque.AbstractItr
        Node<E> firstNode() {
            return LinkedBlockingDeque.this.last;
        }

        @Override // java.util.concurrent.LinkedBlockingDeque.AbstractItr
        Node<E> nextNode(Node<E> n) {
            return n.prev;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private final class LBDSpliterator implements Spliterator<E> {
        static final int MAX_BATCH = 33554432;
        int batch;
        Node<E> current;
        long est;
        boolean exhausted;

        LBDSpliterator() {
            this.est = LinkedBlockingDeque.this.size();
        }

        @Override // java.util.Spliterator
        public long estimateSize() {
            return this.est;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
        @Override // java.util.Spliterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.util.Spliterator<E> trySplit() {
            /*
                r13 = this;
                boolean r0 = r13.exhausted
                if (r0 != 0) goto L76
                java.util.concurrent.LinkedBlockingDeque$Node<E> r0 = r13.current
                r1 = r0
                if (r0 != 0) goto L10
                java.util.concurrent.LinkedBlockingDeque r0 = java.util.concurrent.LinkedBlockingDeque.this
                java.util.concurrent.LinkedBlockingDeque$Node<E> r0 = r0.first
                r1 = r0
                if (r0 == 0) goto L76
            L10:
                java.util.concurrent.LinkedBlockingDeque$Node<E> r0 = r1.next
                if (r0 == 0) goto L76
                int r0 = r13.batch
                r2 = 1
                int r0 = r0 + r2
                r3 = 33554432(0x2000000, float:9.403955E-38)
                int r0 = java.lang.Math.min(r0, r3)
                r13.batch = r0
                java.lang.Object[] r3 = new java.lang.Object[r0]
                java.util.concurrent.LinkedBlockingDeque r4 = java.util.concurrent.LinkedBlockingDeque.this
                java.util.concurrent.locks.ReentrantLock r4 = r4.lock
                r5 = 0
                java.util.concurrent.LinkedBlockingDeque$Node<E> r6 = r13.current
                r4.lock()
                if (r6 != 0) goto L38
                java.util.concurrent.LinkedBlockingDeque r7 = java.util.concurrent.LinkedBlockingDeque.this     // Catch: java.lang.Throwable -> L36
                java.util.concurrent.LinkedBlockingDeque$Node<E> r7 = r7.first     // Catch: java.lang.Throwable -> L36
                r6 = r7
                if (r7 == 0) goto L50
                goto L38
            L36:
                r2 = move-exception
                goto L4c
            L38:
                if (r6 == 0) goto L50
                if (r5 >= r0) goto L50
                E r7 = r6.item     // Catch: java.lang.Throwable -> L36
                r3[r5] = r7     // Catch: java.lang.Throwable -> L36
                if (r7 == 0) goto L44
                int r5 = r5 + 1
            L44:
                java.util.concurrent.LinkedBlockingDeque r7 = java.util.concurrent.LinkedBlockingDeque.this     // Catch: java.lang.Throwable -> L36
                java.util.concurrent.LinkedBlockingDeque$Node r7 = r7.succ(r6)     // Catch: java.lang.Throwable -> L36
                r6 = r7
                goto L38
            L4c:
                r4.unlock()
                throw r2
            L50:
                r4.unlock()
                r13.current = r6
                r7 = 0
                if (r6 != 0) goto L5f
                r13.est = r7
                r13.exhausted = r2
                goto L6b
            L5f:
                long r9 = r13.est
                long r11 = (long) r5
                long r9 = r9 - r11
                r13.est = r9
                int r2 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                if (r2 >= 0) goto L6b
                r13.est = r7
            L6b:
                if (r5 <= 0) goto L76
            L6e:
                r2 = 0
                r7 = 4368(0x1110, float:6.121E-42)
                java.util.Spliterator r2 = java.util.Spliterators.spliterator(r3, r2, r5, r7)
                return r2
            L76:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.LinkedBlockingDeque.LBDSpliterator.trySplit():java.util.Spliterator");
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        
            if (r2 != null) goto L28;
         */
        @Override // java.util.Spliterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean tryAdvance(java.util.function.Consumer<? super E> r5) {
            /*
                r4 = this;
                java.util.Objects.requireNonNull(r5)
                boolean r0 = r4.exhausted
                if (r0 != 0) goto L3f
                r0 = 0
                java.util.concurrent.LinkedBlockingDeque r1 = java.util.concurrent.LinkedBlockingDeque.this
                java.util.concurrent.locks.ReentrantLock r1 = r1.lock
                r1.lock()
                java.util.concurrent.LinkedBlockingDeque$Node<E> r2 = r4.current     // Catch: java.lang.Throwable -> L3a
                r3 = r2
                if (r2 != 0) goto L1b
                java.util.concurrent.LinkedBlockingDeque r2 = java.util.concurrent.LinkedBlockingDeque.this     // Catch: java.lang.Throwable -> L3a
                java.util.concurrent.LinkedBlockingDeque$Node<E> r2 = r2.first     // Catch: java.lang.Throwable -> L3a
                r3 = r2
                if (r2 == 0) goto L29
            L1b:
                E r2 = r3.item     // Catch: java.lang.Throwable -> L3a
                r0 = r2
                java.util.concurrent.LinkedBlockingDeque r2 = java.util.concurrent.LinkedBlockingDeque.this     // Catch: java.lang.Throwable -> L3a
                java.util.concurrent.LinkedBlockingDeque$Node r2 = r2.succ(r3)     // Catch: java.lang.Throwable -> L3a
                r3 = r2
                if (r0 != 0) goto L29
                if (r3 != 0) goto L1b
            L29:
                r4.current = r3     // Catch: java.lang.Throwable -> L3a
                r2 = 1
                if (r3 != 0) goto L30
                r4.exhausted = r2     // Catch: java.lang.Throwable -> L3a
            L30:
                r1.unlock()
                if (r0 == 0) goto L3f
                r5.accept(r0)
                return r2
            L3a:
                r2 = move-exception
                r1.unlock()
                throw r2
            L3f:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.LinkedBlockingDeque.LBDSpliterator.tryAdvance(java.util.function.Consumer):boolean");
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super E> action) {
            Objects.requireNonNull(action);
            if (!this.exhausted) {
                this.exhausted = true;
                Node<E> p = this.current;
                this.current = null;
                LinkedBlockingDeque.this.forEachFrom(action, p);
            }
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 4368;
        }
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Spliterator<E> spliterator() {
        return new LBDSpliterator();
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> action) {
        Objects.requireNonNull(action);
        forEachFrom(action, null);
    }

    void forEachFrom(Consumer<? super E> action, Node<E> p) {
        ReentrantLock lock = this.lock;
        Object[] es = null;
        int len = 0;
        do {
            lock.lock();
            if (es == null) {
                if (p == null) {
                    try {
                        p = this.first;
                    } catch (Throwable th) {
                        lock.unlock();
                        throw th;
                    }
                }
                Node<E> q = p;
                while (q != null && (q.item == null || (len = len + 1) != 64)) {
                    q = succ(q);
                }
                es = new Object[len];
            }
            int n = 0;
            while (p != null && n < len) {
                E e = p.item;
                es[n] = e;
                if (e != null) {
                    n++;
                }
                p = succ(p);
            }
            lock.unlock();
            for (int i = 0; i < n; i++) {
                action.accept(es[i]);
            }
            if (n <= 0) {
                return;
            }
        } while (p != null);
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        return bulkRemove(filter);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.LinkedBlockingDeque$$ExternalSyntheticLambda0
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
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.LinkedBlockingDeque$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LinkedBlockingDeque.lambda$retainAll$1(Collection.this, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$retainAll$1(Collection c, Object e) {
        return !c.contains(e);
    }

    private boolean bulkRemove(Predicate<? super E> predicate) {
        ReentrantLock reentrantLock = this.lock;
        int i = 0;
        Node<E>[] nodeArr = null;
        Node<E> node = null;
        boolean z = false;
        while (true) {
            reentrantLock.lock();
            if (nodeArr == null) {
                try {
                    Node<E> node2 = this.first;
                    node = node2;
                    while (node2 != null && (node2.item == null || (i = i + 1) != 64)) {
                        node2 = succ(node2);
                    }
                    nodeArr = new Node[i];
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            }
            Node<E> node3 = node;
            int i2 = 0;
            while (node3 != null && i2 < i) {
                int i3 = i2 + 1;
                try {
                    nodeArr[i2] = node3;
                    node3 = succ(node3);
                    i2 = i3;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
            }
            reentrantLock.unlock();
            long j = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                E e = nodeArr[i4].item;
                if (e != null && predicate.test(e)) {
                    j |= 1 << i4;
                }
            }
            if (j != 0) {
                reentrantLock.lock();
                for (int i5 = 0; i5 < i2; i5++) {
                    if (((1 << i5) & j) != 0) {
                        try {
                            Node<E> node4 = nodeArr[i5];
                            if (node4.item != null) {
                                unlink(node4);
                                z = true;
                            }
                        } finally {
                            reentrantLock.unlock();
                        }
                    }
                    nodeArr[i5] = null;
                }
            }
            if (i2 <= 0 || node3 == null) {
                break;
            }
            node = node3;
        }
        return z;
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        ReentrantLock lock = this.lock;
        lock.lock();
        try {
            s.defaultWriteObject();
            for (Node<E> p = this.first; p != null; p = p.next) {
                s.writeObject(p.item);
            }
            s.writeObject(null);
        } finally {
            lock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        this.count = 0;
        this.first = null;
        this.last = null;
        while (true) {
            Object readObject = s.readObject();
            if (readObject != null) {
                add(readObject);
            } else {
                return;
            }
        }
    }

    void checkInvariants() {
        for (Node<E> p = this.first; p != null; p = p.next) {
        }
    }
}
