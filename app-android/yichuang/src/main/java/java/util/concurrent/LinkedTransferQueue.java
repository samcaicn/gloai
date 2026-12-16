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
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.locks.LockSupport;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class LinkedTransferQueue<E> extends AbstractQueue<E> implements TransferQueue<E>, Serializable {
    private static final int ASYNC = 1;
    private static final VarHandle HEAD;
    static final VarHandle ITEM;
    private static final int MAX_HOPS = 8;
    static final VarHandle NEXT;
    private static final int NOW = 0;
    static final long SPIN_FOR_TIMEOUT_THRESHOLD = 1023;
    static final int SWEEP_THRESHOLD = 32;
    private static final int SYNC = 2;
    private static final VarHandle TAIL;
    private static final int TIMED = 3;
    static final VarHandle WAITER;
    private static final long serialVersionUID = -3223113410248163686L;
    volatile transient Node head;
    private volatile transient boolean needSweep;
    private volatile transient Node tail;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Node implements ForkJoinPool.ManagedBlocker {
        private static final long serialVersionUID = -3375979862319811754L;
        final boolean isData;
        volatile Object item;
        volatile Node next;
        volatile Thread waiter;

        Node(Object item) {
            (void) LinkedTransferQueue.ITEM.set(this, item);
            this.isData = item != null;
        }

        Node() {
            this.isData = true;
        }

        final boolean casNext(Node cmp, Node val) {
            return (boolean) LinkedTransferQueue.NEXT.compareAndSet(this, cmp, val);
        }

        final boolean casItem(Object cmp, Object val) {
            return (boolean) LinkedTransferQueue.ITEM.compareAndSet(this, cmp, val);
        }

        final void selfLink() {
            (void) LinkedTransferQueue.NEXT.setRelease(this, this);
        }

        final void appendRelaxed(Node next) {
            (void) LinkedTransferQueue.NEXT.setOpaque(this, next);
        }

        final boolean isMatched() {
            return this.isData == (this.item == null);
        }

        final boolean tryMatch(Object cmp, Object val) {
            if (casItem(cmp, val)) {
                LockSupport.unpark(this.waiter);
                return true;
            }
            return false;
        }

        final boolean cannotPrecede(boolean haveData) {
            boolean d = this.isData;
            if (d != haveData) {
                return d != (this.item == null);
            }
            return false;
        }

        @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
        public final boolean isReleasable() {
            return this.isData == (this.item == null) || Thread.currentThread().isInterrupted();
        }

        @Override // java.util.concurrent.ForkJoinPool.ManagedBlocker
        public final boolean block() {
            while (!isReleasable()) {
                LockSupport.park();
            }
            return true;
        }
    }

    private boolean casTail(Node cmp, Node val) {
        return (boolean) TAIL.compareAndSet(this, cmp, val);
    }

    private boolean casHead(Node cmp, Node val) {
        return (boolean) HEAD.compareAndSet(this, cmp, val);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean tryCasSuccessor(Node pred, Node c, Node p) {
        if (pred != null) {
            return pred.casNext(c, p);
        }
        if (casHead(c, p)) {
            c.selfLink();
            return true;
        }
        return false;
    }

    private Node skipDeadNodes(Node pred, Node c, Node p, Node q) {
        if (q == null) {
            if (c == p) {
                return pred;
            }
            q = p;
        }
        return (!tryCasSuccessor(pred, c, q) || (pred != null && pred.isMatched())) ? p : pred;
    }

    private void skipDeadNodesNearHead(Node h, Node p) {
        while (true) {
            Node q = p.next;
            if (q == null) {
                break;
            }
            if (!q.isMatched()) {
                p = q;
                break;
            } else if (p == q) {
                return;
            } else {
                p = q;
            }
        }
        if (casHead(h, p)) {
            h.selfLink();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private E xfer(E r17, boolean r18, int r19, long r20) {
        /*
            r16 = this;
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            if (r9 == 0) goto L13
            if (r8 == 0) goto Ld
            goto L13
        Ld:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>()
            throw r0
        L13:
            r0 = 0
            r1 = 0
            r2 = 0
        L16:
            java.util.concurrent.LinkedTransferQueue$Node r3 = r7.tail
            r11 = r3
            if (r1 == r3) goto L21
            boolean r1 = r11.isData
            if (r1 != r9) goto L21
            r1 = r11
            goto L24
        L21:
            java.util.concurrent.LinkedTransferQueue$Node r1 = r7.head
            r2 = r1
        L24:
            r12 = r1
        L25:
            boolean r1 = r12.isData
            r3 = 0
            r4 = 1
            if (r1 == r9) goto L47
            java.lang.Object r1 = r12.item
            r5 = r1
            if (r1 != 0) goto L32
            r1 = r4
            goto L33
        L32:
            r1 = r3
        L33:
            if (r9 != r1) goto L47
            if (r2 != 0) goto L39
            java.util.concurrent.LinkedTransferQueue$Node r2 = r7.head
        L39:
            boolean r1 = r12.tryMatch(r5, r8)
            if (r1 == 0) goto L45
            if (r2 == r12) goto L44
            r7.skipDeadNodesNearHead(r2, r12)
        L44:
            return r5
        L45:
            r13 = r2
            goto L48
        L47:
            r13 = r2
        L48:
            java.util.concurrent.LinkedTransferQueue$Node r1 = r12.next
            r14 = r1
            if (r1 != 0) goto L7d
            if (r10 != 0) goto L50
            return r8
        L50:
            if (r0 != 0) goto L58
            java.util.concurrent.LinkedTransferQueue$Node r1 = new java.util.concurrent.LinkedTransferQueue$Node
            r1.<init>(r8)
            r0 = r1
        L58:
            r15 = r0
            r0 = 0
            boolean r0 = r12.casNext(r0, r15)
            if (r0 != 0) goto L63
            r2 = r13
            r0 = r15
            goto L25
        L63:
            if (r12 == r11) goto L68
            r7.casTail(r11, r15)
        L68:
            if (r10 != r4) goto L6b
            return r8
        L6b:
            r0 = 3
            if (r10 != r0) goto L6f
            goto L70
        L6f:
            r4 = r3
        L70:
            r0 = r16
            r1 = r15
            r2 = r12
            r3 = r17
            r5 = r20
            java.lang.Object r0 = r0.awaitMatch(r1, r2, r3, r4, r5)
            return r0
        L7d:
            r1 = r14
            if (r12 != r14) goto L83
            r1 = r11
            r2 = r13
            goto L16
        L83:
            r12 = r1
            r2 = r13
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.LinkedTransferQueue.xfer(java.lang.Object, boolean, int, long):java.lang.Object");
    }

    private E awaitMatch(Node node, Node node2, E e, boolean z, long j) {
        E e2;
        boolean z2 = node.isData;
        long nanoTime = z ? System.nanoTime() + j : 0L;
        Thread currentThread = Thread.currentThread();
        long j2 = j;
        int i = -1;
        while (true) {
            Object obj = node.item;
            e2 = (E) obj;
            if (obj != e) {
                break;
            }
            if (this.needSweep) {
                sweep();
            } else if ((z && j2 <= 0) || currentThread.isInterrupted()) {
                if (node.casItem(e, e == null ? node : null)) {
                    unsplice(node2, node);
                    return e;
                }
            } else if (i <= 0) {
                if (node2 != null && node2.next == node) {
                    if (i < 0 && (node2.isData != z2 || node2.isMatched())) {
                        i = 0;
                        Thread.yield();
                    } else {
                        i = 1;
                        node.waiter = currentThread;
                    }
                }
            } else {
                Object obj2 = node.item;
                e2 = (E) obj2;
                if (obj2 != e) {
                    break;
                }
                if (!z) {
                    LockSupport.setCurrentBlocker(this);
                    try {
                        ForkJoinPool.managedBlock(node);
                    } catch (InterruptedException e3) {
                    }
                    LockSupport.setCurrentBlocker(null);
                } else {
                    j2 = nanoTime - System.nanoTime();
                    if (j2 > SPIN_FOR_TIMEOUT_THRESHOLD) {
                        LockSupport.parkNanos(this, j2);
                    }
                }
            }
        }
        if (i == 1) {
            (void) WAITER.set(node, null);
        }
        if (!z2) {
            (void) ITEM.set(node, node);
        }
        return e2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0021 A[EDGE_INSN: B:14:0x0021->B:15:0x0021 BREAK  A[LOOP:0: B:2:0x0001->B:13:?, LOOP_LABEL: LOOP:0: B:2:0x0001->B:13:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    final java.util.concurrent.LinkedTransferQueue.Node firstDataNode() {
        /*
            r5 = this;
            r0 = 0
        L1:
            java.util.concurrent.LinkedTransferQueue$Node r1 = r5.head
            r2 = r1
        L4:
            if (r2 == 0) goto L21
            java.lang.Object r3 = r2.item
            if (r3 == 0) goto L10
            boolean r3 = r2.isData
            if (r3 == 0) goto L15
            r0 = r2
            goto L21
        L10:
            boolean r3 = r2.isData
            if (r3 != 0) goto L15
            goto L21
        L15:
            java.util.concurrent.LinkedTransferQueue$Node r3 = r2.next
            r4 = r3
            if (r3 != 0) goto L1b
            goto L21
        L1b:
            r3 = r4
            if (r2 != r4) goto L1f
            goto L1
        L1f:
            r2 = r3
            goto L4
        L21:
            if (r2 == r1) goto L2c
            boolean r3 = r5.casHead(r1, r2)
            if (r3 == 0) goto L2c
            r1.selfLink()
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.LinkedTransferQueue.firstDataNode():java.util.concurrent.LinkedTransferQueue$Node");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int countOfMode(boolean r5) {
        /*
            r4 = this;
        L1:
            r0 = 0
            java.util.concurrent.LinkedTransferQueue$Node r1 = r4.head
        L4:
            if (r1 == 0) goto L22
            boolean r2 = r1.isMatched()
            if (r2 != 0) goto L1a
            boolean r2 = r1.isData
            if (r2 == r5) goto L12
            r2 = 0
            return r2
        L12:
            int r0 = r0 + 1
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r0 != r2) goto L1a
            goto L22
        L1a:
            java.util.concurrent.LinkedTransferQueue$Node r2 = r1.next
            r3 = r2
            if (r1 != r2) goto L20
            goto L1
        L20:
            r1 = r3
            goto L4
        L22:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.LinkedTransferQueue.countOfMode(boolean):int");
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        int charLength;
        int size;
        String[] a = null;
        loop0: while (true) {
            charLength = 0;
            size = 0;
            Node p = this.head;
            while (p != null) {
                Object item = p.item;
                if (p.isData) {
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
                } else if (item == null) {
                    break loop0;
                }
                Node p2 = p.next;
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
            Node p = this.head;
            while (p != null) {
                Object item = p.item;
                if (p.isData) {
                    if (item != null) {
                        if (x == null) {
                            x = new Object[4];
                        } else if (size == x.length) {
                            x = Arrays.copyOf(x, (size + 4) * 2);
                        }
                        x[size] = item;
                        size++;
                    }
                } else if (item == null) {
                    break loop0;
                }
                Node p2 = p.next;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class Itr implements Iterator<E> {
        private Node ancestor;
        private Node lastRet;
        private E nextItem;
        private Node nextNode;

        private void advance(Node node) {
            Node node2 = node == null ? LinkedTransferQueue.this.head : node.next;
            Node node3 = node2;
            while (node2 != null) {
                E e = (E) node2.item;
                if (e != null && node2.isData) {
                    this.nextNode = node2;
                    this.nextItem = e;
                    if (node3 != node2) {
                        LinkedTransferQueue.this.tryCasSuccessor(node, node3, node2);
                        return;
                    }
                    return;
                }
                if (!node2.isData && e == null) {
                    break;
                }
                if (node3 != node2) {
                    Node node4 = node2;
                    if (LinkedTransferQueue.this.tryCasSuccessor(node, node3, node2)) {
                        node3 = node4;
                    } else {
                        node = node2;
                        node3 = node2.next;
                        node2 = node3;
                    }
                }
                Node node5 = node2.next;
                if (node2 != node5) {
                    node2 = node5;
                } else {
                    node = null;
                    node2 = LinkedTransferQueue.this.head;
                    node3 = node2;
                }
            }
            this.nextItem = null;
            this.nextNode = null;
        }

        Itr() {
            advance(null);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.nextNode != null;
        }

        @Override // java.util.Iterator
        public final E next() {
            Node p = this.nextNode;
            if (p == null) {
                throw new NoSuchElementException();
            }
            E e = this.nextItem;
            this.lastRet = p;
            advance(p);
            return e;
        }

        @Override // java.util.Iterator
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            Node node = null;
            while (true) {
                Node node2 = this.nextNode;
                if (node2 == null) {
                    break;
                }
                consumer.accept(this.nextItem);
                node = node2;
                advance(node2);
            }
            if (node != null) {
                this.lastRet = node;
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node lastRet = this.lastRet;
            if (lastRet == null) {
                throw new IllegalStateException();
            }
            this.lastRet = null;
            if (lastRet.item == null) {
                return;
            }
            Node pred = this.ancestor;
            Node p = pred == null ? LinkedTransferQueue.this.head : pred.next;
            Node c = p;
            while (p != null) {
                if (p == lastRet) {
                    Object item = p.item;
                    if (item != null) {
                        p.tryMatch(item, null);
                    }
                    Node node = p.next;
                    Node q = node;
                    if (node == null) {
                        q = p;
                    }
                    if (c != q) {
                        LinkedTransferQueue.this.tryCasSuccessor(pred, c, q);
                    }
                    this.ancestor = pred;
                    return;
                }
                Object item2 = p.item;
                boolean z = item2 != null && p.isData;
                boolean pAlive = z;
                if (z || p.isData || item2 != null) {
                    if (c != p) {
                        Node c2 = p;
                        if (LinkedTransferQueue.this.tryCasSuccessor(pred, c, p)) {
                            c = c2;
                        } else {
                            pred = p;
                            c = p.next;
                            p = c;
                        }
                    }
                    if (pAlive) {
                        pred = p;
                        c = p.next;
                        p = c;
                    } else {
                        Node p2 = p.next;
                        if (p != p2) {
                            p = p2;
                        } else {
                            pred = null;
                            p = LinkedTransferQueue.this.head;
                            c = p;
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class LTQSpliterator implements Spliterator<E> {
        static final int MAX_BATCH = 33554432;
        int batch;
        Node current;
        boolean exhausted;

        LTQSpliterator() {
        }

        @Override // java.util.Spliterator
        public Spliterator<E> trySplit() {
            Node current = current();
            Node p = current;
            if (current != null) {
                Node node = p.next;
                Node q = node;
                if (node != null) {
                    int i = 0;
                    int n = Math.min(this.batch + 1, MAX_BATCH);
                    this.batch = n;
                    Object[] a = null;
                    while (true) {
                        Object item = p.item;
                        if (p.isData) {
                            if (item != null) {
                                if (a == null) {
                                    a = new Object[n];
                                }
                                a[i] = item;
                                i++;
                            }
                        } else if (item == null) {
                            p = null;
                            break;
                        }
                        Node p2 = q;
                        if (p != q) {
                            p = p2;
                        } else {
                            p = LinkedTransferQueue.this.firstDataNode();
                        }
                        if (p == null) {
                            break;
                        }
                        Node node2 = p.next;
                        q = node2;
                        if (node2 == null || i >= n) {
                            break;
                        }
                    }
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
            Node p = current();
            if (p != null) {
                this.current = null;
                this.exhausted = true;
                LinkedTransferQueue.this.forEachFrom(action, p);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0026 A[EDGE_INSN: B:12:0x0026->B:13:0x0026 BREAK  A[LOOP:0: B:4:0x000b->B:19:?], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:19:? A[LOOP:0: B:4:0x000b->B:19:?, LOOP_END, SYNTHETIC] */
        @Override // java.util.Spliterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean tryAdvance(java.util.function.Consumer<? super E> r7) {
            /*
                r6 = this;
                java.util.Objects.requireNonNull(r7)
                java.util.concurrent.LinkedTransferQueue$Node r0 = r6.current()
                r1 = r0
                if (r0 == 0) goto L30
                r0 = 0
            Lb:
                java.lang.Object r2 = r1.item
                boolean r3 = r1.isData
                java.util.concurrent.LinkedTransferQueue$Node r4 = r1.next
                r5 = r4
                if (r1 != r4) goto L18
                java.util.concurrent.LinkedTransferQueue r1 = java.util.concurrent.LinkedTransferQueue.this
                java.util.concurrent.LinkedTransferQueue$Node r5 = r1.head
            L18:
                if (r3 == 0) goto L1f
                if (r2 == 0) goto L23
                r0 = r2
                r1 = r5
                goto L26
            L1f:
                if (r2 != 0) goto L23
                r1 = 0
                goto L24
            L23:
                r1 = r5
            L24:
                if (r1 != 0) goto Lb
            L26:
                r6.setCurrent(r1)
                if (r0 == 0) goto L30
                r7.accept(r0)
                r2 = 1
                return r2
            L30:
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.LinkedTransferQueue.LTQSpliterator.tryAdvance(java.util.function.Consumer):boolean");
        }

        private void setCurrent(Node p) {
            this.current = p;
            if (p == null) {
                this.exhausted = true;
            }
        }

        private Node current() {
            Node p = this.current;
            if (p != null || this.exhausted) {
                return p;
            }
            Node p2 = LinkedTransferQueue.this.firstDataNode();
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
        return new LTQSpliterator();
    }

    final void unsplice(Node pred, Node s) {
        s.waiter = null;
        if (pred != null && pred.next == s) {
            Node n = s.next;
            if (n != null && (n == s || !pred.casNext(s, n) || !pred.isMatched())) {
                return;
            }
            while (true) {
                Node h = this.head;
                if (h == pred || h == s) {
                    return;
                }
                if (h.isMatched()) {
                    Node hn = h.next;
                    if (hn == null) {
                        return;
                    }
                    if (hn != h && casHead(h, hn)) {
                        h.selfLink();
                    }
                } else {
                    if (pred.next != pred && s.next != s) {
                        this.needSweep = true;
                        return;
                    }
                    return;
                }
            }
        }
    }

    private void sweep() {
        this.needSweep = false;
        Node p = this.head;
        while (p != null) {
            Node s = p.next;
            if (s != null) {
                if (!s.isMatched()) {
                    p = s;
                } else {
                    Node n = s.next;
                    if (n != null) {
                        if (s == n) {
                            p = this.head;
                        } else {
                            p.casNext(s, n);
                        }
                    } else {
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    public LinkedTransferQueue() {
        Node node = new Node();
        this.tail = node;
        this.head = node;
    }

    public LinkedTransferQueue(Collection<? extends E> c) {
        Node h = null;
        Node t = null;
        for (E e : c) {
            Node newNode = new Node(Objects.requireNonNull(e));
            if (h == null) {
                t = newNode;
                h = newNode;
            } else {
                t.appendRelaxed(newNode);
                t = newNode;
            }
        }
        if (h == null) {
            Node node = new Node();
            t = node;
            h = node;
        }
        this.head = h;
        this.tail = t;
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(E e) {
        xfer(e, true, 1, 0L);
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(E e, long timeout, TimeUnit unit) {
        xfer(e, true, 1, 0L);
        return true;
    }

    @Override // java.util.Queue
    public boolean offer(E e) {
        xfer(e, true, 1, 0L);
        return true;
    }

    @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection
    public boolean add(E e) {
        xfer(e, true, 1, 0L);
        return true;
    }

    @Override // java.util.concurrent.TransferQueue
    public boolean tryTransfer(E e) {
        return xfer(e, true, 0, 0L) == null;
    }

    @Override // java.util.concurrent.TransferQueue
    public void transfer(E e) throws InterruptedException {
        if (xfer(e, true, 2, 0L) != null) {
            Thread.interrupted();
            throw new InterruptedException();
        }
    }

    @Override // java.util.concurrent.TransferQueue
    public boolean tryTransfer(E e, long timeout, TimeUnit unit) throws InterruptedException {
        if (xfer(e, true, 3, unit.toNanos(timeout)) == null) {
            return true;
        }
        if (!Thread.interrupted()) {
            return false;
        }
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.BlockingQueue
    public E take() throws InterruptedException {
        E e = xfer(null, false, 2, 0L);
        if (e != null) {
            return e;
        }
        Thread.interrupted();
        throw new InterruptedException();
    }

    @Override // java.util.concurrent.BlockingQueue
    public E poll(long timeout, TimeUnit unit) throws InterruptedException {
        E e = xfer(null, false, 3, unit.toNanos(timeout));
        if (e != null || !Thread.interrupted()) {
            return e;
        }
        throw new InterruptedException();
    }

    @Override // java.util.Queue
    public E poll() {
        return xfer(null, false, 0, 0L);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c) {
        Objects.requireNonNull(c);
        if (c == this) {
            throw new IllegalArgumentException();
        }
        int n = 0;
        while (true) {
            E e = poll();
            if (e != null) {
                c.add(e);
                n++;
            } else {
                return n;
            }
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection<? super E> c, int maxElements) {
        Objects.requireNonNull(c);
        if (c == this) {
            throw new IllegalArgumentException();
        }
        int n = 0;
        while (n < maxElements) {
            E e = poll();
            if (e == null) {
                break;
            }
            c.add(e);
            n++;
        }
        return n;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return new Itr();
    }

    @Override // java.util.Queue
    public E peek() {
        while (true) {
            Node node = this.head;
            while (node != null) {
                E e = (E) node.item;
                if (node.isData) {
                    if (e != null) {
                        return e;
                    }
                } else if (e == null) {
                    return null;
                }
                Node node2 = node.next;
                if (node == node2) {
                    break;
                }
                node = node2;
            }
            return null;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return firstDataNode() == null;
    }

    @Override // java.util.concurrent.TransferQueue
    public boolean hasWaitingConsumer() {
        while (true) {
            Node p = this.head;
            while (p != null) {
                Object item = p.item;
                if (p.isData) {
                    if (item != null) {
                        return false;
                    }
                } else if (item == null) {
                    return true;
                }
                Node p2 = p.next;
                if (p == p2) {
                    break;
                }
                p = p2;
            }
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return countOfMode(true);
    }

    @Override // java.util.concurrent.TransferQueue
    public int getWaitingConsumerCount() {
        return countOfMode(false);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object o) {
        if (o == null) {
            return false;
        }
        loop0: while (true) {
            Node p = this.head;
            Node pred = null;
            while (p != null) {
                Node q = p.next;
                Object item = p.item;
                if (item != null) {
                    if (p.isData) {
                        if (o.equals(item) && p.tryMatch(item, null)) {
                            skipDeadNodes(pred, p, p, q);
                            return true;
                        }
                        pred = p;
                        p = q;
                    }
                } else if (!p.isData) {
                    break loop0;
                }
                Node c = p;
                while (q != null && q.isMatched()) {
                    Node p2 = q;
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

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (o == null) {
            return false;
        }
        loop0: while (true) {
            Node p = this.head;
            Node pred = null;
            while (p != null) {
                Node q = p.next;
                Object item = p.item;
                if (item != null) {
                    if (p.isData) {
                        if (o.equals(item)) {
                            return true;
                        }
                        pred = p;
                        p = q;
                    }
                } else if (!p.isData) {
                    break loop0;
                }
                Node c = p;
                while (q != null && q.isMatched()) {
                    Node p2 = q;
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

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return Integer.MAX_VALUE;
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E e = it.next();
            s.writeObject(e);
        }
        s.writeObject(null);
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        Node h = null;
        Node t = null;
        while (true) {
            Object item = s.readObject();
            if (item == null) {
                break;
            }
            Node newNode = new Node(item);
            if (h == null) {
                t = newNode;
                h = newNode;
            } else {
                t.appendRelaxed(newNode);
                t = newNode;
            }
        }
        if (h == null) {
            Node node = new Node();
            t = node;
            h = node;
        }
        this.head = h;
        this.tail = t;
    }

    @Override // java.util.Collection
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        return bulkRemove(filter);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(final Collection<?> c) {
        Objects.requireNonNull(c);
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.LinkedTransferQueue$$ExternalSyntheticLambda1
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
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.LinkedTransferQueue$$ExternalSyntheticLambda2
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LinkedTransferQueue.lambda$retainAll$1(Collection.this, obj);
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
        bulkRemove(new Predicate() { // from class: java.util.concurrent.LinkedTransferQueue$$ExternalSyntheticLambda0
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return LinkedTransferQueue.lambda$clear$2(obj);
            }
        });
    }

    private boolean bulkRemove(Predicate<? super E> filter) {
        boolean removed = false;
        loop0: while (true) {
            int hops = 8;
            Node p = this.head;
            Node c = p;
            Node pred = null;
            while (p != null) {
                Node q = p.next;
                Object item = p.item;
                boolean z = item != null && p.isData;
                boolean pAlive = z;
                if (z) {
                    if (filter.test(item)) {
                        if (p.tryMatch(item, null)) {
                            removed = true;
                        }
                        pAlive = false;
                    }
                } else if (!p.isData && item == null) {
                    break loop0;
                }
                if (pAlive || q == null || hops - 1 == 0) {
                    if (c != p) {
                        Node c2 = p;
                        if (tryCasSuccessor(pred, c, p)) {
                            c = c2;
                        }
                        hops = 8;
                        Node pred2 = p;
                        pred = pred2;
                        c = q;
                    }
                    if (pAlive) {
                        hops = 8;
                        Node pred22 = p;
                        pred = pred22;
                        c = q;
                    }
                } else if (p == q) {
                    break;
                }
                p = q;
            }
        }
        return removed;
    }

    void forEachFrom(Consumer<? super E> action, Node p) {
        Node pred = null;
        while (p != null) {
            Node q = p.next;
            Object item = p.item;
            if (item != null) {
                if (p.isData) {
                    action.accept(item);
                    pred = p;
                    p = q;
                }
            } else if (!p.isData) {
                return;
            }
            Node c = p;
            while (q != null && q.isMatched()) {
                Node p2 = q;
                if (p == q) {
                    Node pred2 = this.head;
                    pred = null;
                    p = pred2;
                    break;
                }
                q = p2.next;
                p = p2;
            }
            pred = skipDeadNodes(pred, c, p, q);
            p = q;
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
            HEAD = l.findVarHandle(LinkedTransferQueue.class, "head", Node.class);
            TAIL = l.findVarHandle(LinkedTransferQueue.class, "tail", Node.class);
            ITEM = l.findVarHandle(Node.class, "item", Object.class);
            NEXT = l.findVarHandle(Node.class, "next", Node.class);
            WAITER = l.findVarHandle(Node.class, "waiter", Thread.class);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
