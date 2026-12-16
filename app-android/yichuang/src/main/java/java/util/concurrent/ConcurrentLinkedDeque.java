package java.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ConcurrentLinkedDeque<E> extends AbstractCollection<E> implements Deque<E>, Serializable {
    private static final VarHandle HEAD;
    private static final int HOPS = 2;
    private static final VarHandle ITEM;
    private static final VarHandle NEXT;
    private static final Node<Object> NEXT_TERMINATOR;
    private static final VarHandle PREV;
    private static final Node<Object> PREV_TERMINATOR = new Node<>();
    private static final VarHandle TAIL;
    private static final long serialVersionUID = 876323262645176354L;
    private volatile transient Node<E> head;
    private volatile transient Node<E> tail;

    Node<E> prevTerminator() {
        return (Node<E>) PREV_TERMINATOR;
    }

    Node<E> nextTerminator() {
        return (Node<E>) NEXT_TERMINATOR;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Node<E> {
        volatile E item;
        volatile Node<E> next;
        volatile Node<E> prev;

        Node() {
        }
    }

    static <E> Node<E> newNode(E item) {
        Node<E> node = new Node<>();
        (void) ITEM.set(node, item);
        return node;
    }

    private void linkFirst(E e) {
        Node<E> h;
        Node<E> p;
        Node<E> newNode = newNode(Objects.requireNonNull(e));
        loop0: while (true) {
            h = this.head;
            p = h;
            while (true) {
                Node<E> q = p.prev;
                if (q != null) {
                    p = q;
                    Node<E> q2 = q.prev;
                    if (q2 != null) {
                        Node<E> h2 = this.head;
                        p = h != h2 ? h2 : q2;
                        h = h2;
                    }
                }
                if (p.next == p) {
                    break;
                }
                (void) NEXT.set(newNode, p);
                if ((boolean) PREV.compareAndSet(p, null, newNode)) {
                    break loop0;
                }
            }
        }
        if (p != h) {
            (boolean) HEAD.weakCompareAndSet(this, h, newNode);
        }
    }

    private void linkLast(E e) {
        Node<E> t;
        Node<E> p;
        Node<E> newNode = newNode(Objects.requireNonNull(e));
        loop0: while (true) {
            t = this.tail;
            p = t;
            while (true) {
                Node<E> q = p.next;
                if (q != null) {
                    p = q;
                    Node<E> q2 = q.next;
                    if (q2 != null) {
                        Node<E> t2 = this.tail;
                        p = t != t2 ? t2 : q2;
                        t = t2;
                    }
                }
                if (p.prev == p) {
                    break;
                }
                (void) PREV.set(newNode, p);
                if ((boolean) NEXT.compareAndSet(p, null, newNode)) {
                    break loop0;
                }
            }
        }
        if (p != t) {
            (boolean) TAIL.weakCompareAndSet(this, t, newNode);
        }
    }

    void unlink(Node<E> x) {
        boolean isFirst;
        Node<E> activePred;
        Node<E> q;
        boolean isLast;
        Node<E> prev = x.prev;
        Node<E> next = x.next;
        if (prev == null) {
            unlinkFirst(x, next);
            return;
        }
        if (next == null) {
            unlinkLast(x, prev);
            return;
        }
        int hops = 1;
        Node<E> p = prev;
        while (true) {
            if (p.item != null) {
                Node<E> activePred2 = p;
                isFirst = false;
                activePred = activePred2;
                break;
            }
            Node<E> activePred3 = p.prev;
            if (activePred3 == null) {
                if (p.next == p) {
                    return;
                }
                activePred = p;
                isFirst = true;
            } else {
                if (p == activePred3) {
                    return;
                }
                p = activePred3;
                hops++;
            }
        }
        Node<E> p2 = next;
        while (true) {
            if (p2.item != null) {
                q = p2;
                isLast = false;
                break;
            }
            Node<E> activeSucc = p2.next;
            if (activeSucc == null) {
                if (p2.prev == p2) {
                    return;
                }
                q = p2;
                isLast = true;
            } else {
                if (p2 == activeSucc) {
                    return;
                }
                p2 = activeSucc;
                hops++;
            }
        }
        if (hops < 2 && (isFirst | isLast)) {
            return;
        }
        skipDeletedSuccessors(activePred);
        skipDeletedPredecessors(q);
        if ((isFirst | isLast) && activePred.next == q && q.prev == activePred) {
            if (isFirst) {
                if (activePred.prev != null) {
                    return;
                }
            } else if (activePred.item == null) {
                return;
            }
            if (isLast) {
                if (q.next != null) {
                    return;
                }
            } else if (q.item == null) {
                return;
            }
            updateHead();
            updateTail();
            (void) PREV.setRelease(x, isFirst ? prevTerminator() : x);
            (void) NEXT.setRelease(x, isLast ? nextTerminator() : x);
        }
    }

    private void unlinkFirst(Node<E> first, Node<E> next) {
        Node<E> q;
        Node<E> o = null;
        Node<E> p = next;
        while (p.item == null && (q = p.next) != null) {
            if (p == q) {
                return;
            }
            o = p;
            p = q;
        }
        if (o != null && p.prev != p && (boolean) NEXT.compareAndSet(first, next, p)) {
            skipDeletedPredecessors(p);
            if (first.prev == null) {
                if ((p.next == null || p.item != null) && p.prev == first) {
                    updateHead();
                    updateTail();
                    (void) NEXT.setRelease(o, o);
                    (void) PREV.setRelease(o, prevTerminator());
                }
            }
        }
    }

    private void unlinkLast(Node<E> last, Node<E> prev) {
        Node<E> q;
        Node<E> o = null;
        Node<E> p = prev;
        while (p.item == null && (q = p.prev) != null) {
            if (p == q) {
                return;
            }
            o = p;
            p = q;
        }
        if (o != null && p.next != p && (boolean) PREV.compareAndSet(last, prev, p)) {
            skipDeletedSuccessors(p);
            if (last.next == null) {
                if ((p.prev == null || p.item != null) && p.next == last) {
                    updateHead();
                    updateTail();
                    (void) PREV.setRelease(o, o);
                    (void) NEXT.setRelease(o, nextTerminator());
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        if ((boolean) java.util.concurrent.ConcurrentLinkedDeque.HEAD.compareAndSet(r4, r0, r2) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateHead() {
        /*
            r4 = this;
        L1:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r4.head
            r1 = r0
            E r0 = r0.item
            if (r0 != 0) goto L2a
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r1.prev
            r2 = r0
            if (r0 == 0) goto L2a
        Ld:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r2.prev
            r3 = r0
            if (r0 == 0) goto L20
            r2 = r3
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r3.prev
            r3 = r0
            if (r0 != 0) goto L19
            goto L20
        L19:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r4.head
            if (r1 == r0) goto L1e
            goto L1
        L1e:
            r2 = r3
            goto Ld
        L20:
            java.lang.invoke.VarHandle r0 = java.util.concurrent.ConcurrentLinkedDeque.HEAD
            boolean r0 = (boolean) r0.compareAndSet(r4, r1, r2)
            if (r0 == 0) goto L1
            return
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentLinkedDeque.updateHead():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0027, code lost:
    
        if ((boolean) java.util.concurrent.ConcurrentLinkedDeque.TAIL.compareAndSet(r4, r0, r2) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0029, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateTail() {
        /*
            r4 = this;
        L1:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r4.tail
            r1 = r0
            E r0 = r0.item
            if (r0 != 0) goto L2a
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r1.next
            r2 = r0
            if (r0 == 0) goto L2a
        Ld:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r2.next
            r3 = r0
            if (r0 == 0) goto L20
            r2 = r3
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r3.next
            r3 = r0
            if (r0 != 0) goto L19
            goto L20
        L19:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r4.tail
            if (r1 == r0) goto L1e
            goto L1
        L1e:
            r2 = r3
            goto Ld
        L20:
            java.lang.invoke.VarHandle r0 = java.util.concurrent.ConcurrentLinkedDeque.TAIL
            boolean r0 = (boolean) r0.compareAndSet(r4, r1, r2)
            if (r0 == 0) goto L1
            return
        L2a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentLinkedDeque.updateTail():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x000f, code lost:
    
        if (r1.next == r1) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0012, code lost:
    
        if (r0 == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x001b, code lost:
    
        if ((boolean) java.util.concurrent.ConcurrentLinkedDeque.PREV.compareAndSet(r5, r0, r1) == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x001d, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void skipDeletedPredecessors(java.util.concurrent.ConcurrentLinkedDeque.Node<E> r5) {
        /*
            r4 = this;
        L1:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r5.prev
            r1 = r0
        L4:
            E r2 = r1.item
            if (r2 == 0) goto L9
            goto L12
        L9:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r2 = r1.prev
            if (r2 != 0) goto L1e
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r3 = r1.next
            if (r3 != r1) goto L12
            goto L21
        L12:
            if (r0 == r1) goto L1d
            java.lang.invoke.VarHandle r2 = java.util.concurrent.ConcurrentLinkedDeque.PREV
            boolean r2 = (boolean) r2.compareAndSet(r5, r0, r1)
            if (r2 == 0) goto L21
        L1d:
            return
        L1e:
            if (r1 != r2) goto L2a
        L21:
            E r0 = r5.item
            if (r0 != 0) goto L1
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r5.next
            if (r0 == 0) goto L1
            return
        L2a:
            r1 = r2
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentLinkedDeque.skipDeletedPredecessors(java.util.concurrent.ConcurrentLinkedDeque$Node):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x000f, code lost:
    
        if (r1.prev == r1) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0012, code lost:
    
        if (r0 == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x001b, code lost:
    
        if ((boolean) java.util.concurrent.ConcurrentLinkedDeque.NEXT.compareAndSet(r5, r0, r1) == false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x001d, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void skipDeletedSuccessors(java.util.concurrent.ConcurrentLinkedDeque.Node<E> r5) {
        /*
            r4 = this;
        L1:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r5.next
            r1 = r0
        L4:
            E r2 = r1.item
            if (r2 == 0) goto L9
            goto L12
        L9:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r2 = r1.next
            if (r2 != 0) goto L1e
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r3 = r1.prev
            if (r3 != r1) goto L12
            goto L21
        L12:
            if (r0 == r1) goto L1d
            java.lang.invoke.VarHandle r2 = java.util.concurrent.ConcurrentLinkedDeque.NEXT
            boolean r2 = (boolean) r2.compareAndSet(r5, r0, r1)
            if (r2 == 0) goto L21
        L1d:
            return
        L1e:
            if (r1 != r2) goto L2a
        L21:
            E r0 = r5.item
            if (r0 != 0) goto L1
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r0 = r5.prev
            if (r0 == 0) goto L1
            return
        L2a:
            r1 = r2
            goto L4
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentLinkedDeque.skipDeletedSuccessors(java.util.concurrent.ConcurrentLinkedDeque$Node):void");
    }

    final Node<E> succ(Node<E> p) {
        Node<E> p2 = p.next;
        return p == p2 ? first() : p2;
    }

    final Node<E> pred(Node<E> p) {
        Node<E> p2 = p.prev;
        return p == p2 ? last() : p2;
    }

    Node<E> first() {
        Node<E> h;
        Node<E> p;
        do {
            h = this.head;
            p = h;
            while (true) {
                Node<E> q = p.prev;
                if (q == null) {
                    break;
                }
                p = q;
                Node<E> q2 = q.prev;
                if (q2 == null) {
                    break;
                }
                Node<E> h2 = this.head;
                p = h != h2 ? h2 : q2;
                h = h2;
            }
            if (p == h) {
                break;
            }
        } while (!(boolean) HEAD.compareAndSet(this, h, p));
        return p;
    }

    Node<E> last() {
        Node<E> t;
        Node<E> p;
        do {
            t = this.tail;
            p = t;
            while (true) {
                Node<E> q = p.next;
                if (q == null) {
                    break;
                }
                p = q;
                Node<E> q2 = q.next;
                if (q2 == null) {
                    break;
                }
                Node<E> t2 = this.tail;
                p = t != t2 ? t2 : q2;
                t = t2;
            }
            if (p == t) {
                break;
            }
        } while (!(boolean) TAIL.compareAndSet(this, t, p));
        return p;
    }

    private E screenNullResult(E v) {
        if (v == null) {
            throw new NoSuchElementException();
        }
        return v;
    }

    public ConcurrentLinkedDeque() {
        Node<E> node = new Node<>();
        this.tail = node;
        this.head = node;
    }

    public ConcurrentLinkedDeque(Collection<? extends E> c) {
        Node<E> h = null;
        Node<E> t = null;
        for (E e : c) {
            Node<E> newNode = newNode(Objects.requireNonNull(e));
            if (h == null) {
                t = newNode;
                h = newNode;
            } else {
                (void) NEXT.set(t, newNode);
                (void) PREV.set(newNode, t);
                t = newNode;
            }
        }
        initHeadTail(h, t);
    }

    private void initHeadTail(Node<E> h, Node<E> t) {
        if (h == t) {
            if (h == null) {
                Node<E> node = new Node<>();
                t = node;
                h = node;
            } else {
                Node<E> newNode = new Node<>();
                (void) NEXT.set(t, newNode);
                (void) PREV.set(newNode, t);
                t = newNode;
            }
        }
        this.head = h;
        this.tail = t;
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public void addFirst(E e) {
        linkFirst(e);
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public void addLast(E e) {
        linkLast(e);
    }

    @Override // java.util.Deque
    public boolean offerFirst(E e) {
        linkFirst(e);
        return true;
    }

    @Override // java.util.Deque
    public boolean offerLast(E e) {
        linkLast(e);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        if (r0.prev == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0001, code lost:
    
        continue;
     */
    @Override // java.util.Deque
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public E peekFirst() {
        /*
            r5 = this;
        L1:
            java.util.concurrent.ConcurrentLinkedDeque$Node r0 = r5.first()
            r1 = r0
        L6:
            E r2 = r1.item
            r3 = r2
            if (r2 != 0) goto L17
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r2 = r1.next
            r4 = r2
            if (r1 != r2) goto L11
            goto L1
        L11:
            if (r4 != 0) goto L15
            r1 = r4
            goto L17
        L15:
            r1 = r4
            goto L6
        L17:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r2 = r0.prev
            if (r2 == 0) goto L1c
            goto L1
        L1c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentLinkedDeque.peekFirst():java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        if (r0.next == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0001, code lost:
    
        continue;
     */
    @Override // java.util.Deque
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public E peekLast() {
        /*
            r5 = this;
        L1:
            java.util.concurrent.ConcurrentLinkedDeque$Node r0 = r5.last()
            r1 = r0
        L6:
            E r2 = r1.item
            r3 = r2
            if (r2 != 0) goto L17
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r2 = r1.prev
            r4 = r2
            if (r1 != r2) goto L11
            goto L1
        L11:
            if (r4 != 0) goto L15
            r1 = r4
            goto L17
        L15:
            r1 = r4
            goto L6
        L17:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r2 = r0.next
            if (r2 == 0) goto L1c
            goto L1
        L1c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentLinkedDeque.peekLast():java.lang.Object");
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E getFirst() {
        return screenNullResult(peekFirst());
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E getLast() {
        return screenNullResult(peekLast());
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0001, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0001, code lost:
    
        continue;
     */
    @Override // java.util.Deque
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public E pollFirst() {
        /*
            r6 = this;
        L1:
            java.util.concurrent.ConcurrentLinkedDeque$Node r0 = r6.first()
            r1 = r0
        L6:
            E r2 = r1.item
            r3 = r2
            r4 = 0
            if (r2 == 0) goto L1e
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r2 = r0.prev
            if (r2 == 0) goto L11
            goto L1
        L11:
            java.lang.invoke.VarHandle r2 = java.util.concurrent.ConcurrentLinkedDeque.ITEM
            boolean r2 = (boolean) r2.compareAndSet(r1, r3, r4)
            if (r2 == 0) goto L1e
            r6.unlink(r1)
            return r3
        L1e:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r2 = r1.next
            r5 = r2
            if (r1 != r2) goto L24
            goto L1
        L24:
            if (r5 != 0) goto L2c
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r1 = r0.prev
            if (r1 == 0) goto L2b
            goto L1
        L2b:
            return r4
        L2c:
            r1 = r5
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentLinkedDeque.pollFirst():java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0001, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0001, code lost:
    
        continue;
     */
    @Override // java.util.Deque
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public E pollLast() {
        /*
            r6 = this;
        L1:
            java.util.concurrent.ConcurrentLinkedDeque$Node r0 = r6.last()
            r1 = r0
        L6:
            E r2 = r1.item
            r3 = r2
            r4 = 0
            if (r2 == 0) goto L1e
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r2 = r0.next
            if (r2 == 0) goto L11
            goto L1
        L11:
            java.lang.invoke.VarHandle r2 = java.util.concurrent.ConcurrentLinkedDeque.ITEM
            boolean r2 = (boolean) r2.compareAndSet(r1, r3, r4)
            if (r2 == 0) goto L1e
            r6.unlink(r1)
            return r3
        L1e:
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r2 = r1.prev
            r5 = r2
            if (r1 != r2) goto L24
            goto L1
        L24:
            if (r5 != 0) goto L2c
            java.util.concurrent.ConcurrentLinkedDeque$Node<E> r1 = r0.next
            if (r1 == 0) goto L2b
            goto L1
        L2b:
            return r4
        L2c:
            r1 = r5
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentLinkedDeque.pollLast():java.lang.Object");
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E removeFirst() {
        return screenNullResult(pollFirst());
    }

    @Override // java.util.Deque, java.util.SequencedCollection
    public E removeLast() {
        return screenNullResult(pollLast());
    }

    @Override // java.util.Deque, java.util.Queue
    public boolean offer(E e) {
        return offerLast(e);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(E e) {
        return offerLast(e);
    }

    @Override // java.util.Deque, java.util.Queue
    public E poll() {
        return pollFirst();
    }

    @Override // java.util.Deque, java.util.Queue
    public E peek() {
        return peekFirst();
    }

    @Override // java.util.Deque, java.util.Queue
    public E remove() {
        return removeFirst();
    }

    @Override // java.util.Deque
    public E pop() {
        return removeFirst();
    }

    @Override // java.util.Deque, java.util.Queue
    public E element() {
        return getFirst();
    }

    @Override // java.util.Deque
    public void push(E e) {
        addFirst(e);
    }

    @Override // java.util.Deque
    public boolean removeFirstOccurrence(Object o) {
        Objects.requireNonNull(o);
        Node<E> p = first();
        while (p != null) {
            E item = p.item;
            if (item == null || !o.equals(item) || !(boolean) ITEM.compareAndSet(p, item, null)) {
                p = succ(p);
            } else {
                unlink(p);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Deque
    public boolean removeLastOccurrence(Object o) {
        Objects.requireNonNull(o);
        Node<E> p = last();
        while (p != null) {
            E item = p.item;
            if (item == null || !o.equals(item) || !(boolean) ITEM.compareAndSet(p, item, null)) {
                p = pred(p);
            } else {
                unlink(p);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object o) {
        if (o != null) {
            Node<E> p = first();
            while (p != null) {
                E item = p.item;
                if (item == null || !o.equals(item)) {
                    p = succ(p);
                } else {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return peekFirst() == null;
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
    public boolean remove(Object o) {
        return removeFirstOccurrence(o);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection<? extends E> c) {
        Node<E> t;
        if (c == this) {
            throw new IllegalArgumentException();
        }
        Node<E> beginningOfTheEnd = null;
        Node<E> last = null;
        for (E e : c) {
            Node<E> newNode = newNode(Objects.requireNonNull(e));
            if (beginningOfTheEnd == null) {
                last = newNode;
                beginningOfTheEnd = newNode;
            } else {
                (void) NEXT.set(last, newNode);
                (void) PREV.set(newNode, last);
                last = newNode;
            }
        }
        if (beginningOfTheEnd == null) {
            return false;
        }
        loop1: while (true) {
            t = this.tail;
            Node<E> p = t;
            while (true) {
                Node<E> q = p.next;
                if (q != null) {
                    p = q;
                    Node<E> q2 = q.next;
                    if (q2 != null) {
                        Node<E> t2 = this.tail;
                        p = t != t2 ? t2 : q2;
                        t = t2;
                    }
                }
                if (p.prev == p) {
                    break;
                }
                (void) PREV.set(beginningOfTheEnd, p);
                if ((boolean) NEXT.compareAndSet(p, null, beginningOfTheEnd)) {
                    break loop1;
                }
            }
        }
        if (!(boolean) TAIL.weakCompareAndSet(this, t, last)) {
            Node<E> t3 = this.tail;
            if (last.next == null) {
                (boolean) TAIL.weakCompareAndSet(this, t3, last);
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        do {
        } while (pollFirst() != null);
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
        if (tArr == null) {
            throw new NullPointerException();
        }
        return (T[]) toArrayInternal(tArr);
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
        private E nextItem;
        private Node<E> nextNode;

        abstract Node<E> nextNode(Node<E> node);

        abstract Node<E> startNode();

        AbstractItr() {
            advance();
        }

        private void advance() {
            this.lastRet = this.nextNode;
            Node<E> p = this.nextNode == null ? startNode() : nextNode(this.nextNode);
            while (p != null) {
                E item = p.item;
                if (item == null) {
                    p = nextNode(p);
                } else {
                    this.nextNode = p;
                    this.nextItem = item;
                    return;
                }
            }
            this.nextNode = null;
            this.nextItem = null;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.nextItem != null;
        }

        @Override // java.util.Iterator
        public E next() {
            E item = this.nextItem;
            if (item == null) {
                throw new NoSuchElementException();
            }
            advance();
            return item;
        }

        @Override // java.util.Iterator
        public void remove() {
            Node<E> l = this.lastRet;
            if (l == null) {
                throw new IllegalStateException();
            }
            l.item = null;
            ConcurrentLinkedDeque.this.unlink(l);
            this.lastRet = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class Itr extends ConcurrentLinkedDeque<E>.AbstractItr {
        Itr() {
            super();
        }

        @Override // java.util.concurrent.ConcurrentLinkedDeque.AbstractItr
        Node<E> startNode() {
            return ConcurrentLinkedDeque.this.first();
        }

        @Override // java.util.concurrent.ConcurrentLinkedDeque.AbstractItr
        Node<E> nextNode(Node<E> p) {
            return ConcurrentLinkedDeque.this.succ(p);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class DescendingItr extends ConcurrentLinkedDeque<E>.AbstractItr {
        DescendingItr() {
            super();
        }

        @Override // java.util.concurrent.ConcurrentLinkedDeque.AbstractItr
        Node<E> startNode() {
            return ConcurrentLinkedDeque.this.last();
        }

        @Override // java.util.concurrent.ConcurrentLinkedDeque.AbstractItr
        Node<E> nextNode(Node<E> p) {
            return ConcurrentLinkedDeque.this.pred(p);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class CLDSpliterator implements Spliterator<E> {
        static final int MAX_BATCH = 33554432;
        int batch;
        Node<E> current;
        boolean exhausted;

        CLDSpliterator() {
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
                            p = ConcurrentLinkedDeque.this.first();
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
        public void forEachRemaining(Consumer<? super E> consumer) {
            Objects.requireNonNull(consumer);
            Node<E> current = current();
            Node<E> node = current;
            if (current != null) {
                this.current = null;
                this.exhausted = true;
                do {
                    E e = node.item;
                    if (e != null) {
                        consumer.accept(e);
                    }
                    Node<E> node2 = node.next;
                    if (node != node2) {
                        node = node2;
                    } else {
                        node = ConcurrentLinkedDeque.this.first();
                    }
                } while (node != null);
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
                    node = ConcurrentLinkedDeque.this.first();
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
            Node<E> p2 = ConcurrentLinkedDeque.this.first();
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
        return new CLDSpliterator();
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
            if (item != null) {
                Node<E> newNode = newNode(item);
                if (h == null) {
                    t = newNode;
                    h = newNode;
                } else {
                    (void) NEXT.set(t, newNode);
                    (void) PREV.set(newNode, t);
                    t = newNode;
                }
            } else {
                initHeadTail(h, t);
                return;
            }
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
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.ConcurrentLinkedDeque$$ExternalSyntheticLambda0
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
        return bulkRemove(new Predicate() { // from class: java.util.concurrent.ConcurrentLinkedDeque$$ExternalSyntheticLambda1
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ConcurrentLinkedDeque.lambda$retainAll$1(Collection.this, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ boolean lambda$retainAll$1(Collection c, Object e) {
        return !c.contains(e);
    }

    private boolean bulkRemove(Predicate<? super E> filter) {
        boolean removed = false;
        Node<E> p = first();
        while (p != null) {
            Node<E> succ = succ(p);
            Object obj = p.item;
            if (obj != null && filter.test(obj) && (boolean) ITEM.compareAndSet(p, obj, null)) {
                unlink(p);
                removed = true;
            }
            p = succ;
        }
        return removed;
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super E> consumer) {
        Objects.requireNonNull(consumer);
        Node<E> first = first();
        while (first != null) {
            E e = first.item;
            if (e != null) {
                consumer.accept(e);
            }
            first = succ(first);
        }
    }

    static {
        PREV_TERMINATOR.next = (Node<E>) PREV_TERMINATOR;
        NEXT_TERMINATOR = new Node<>();
        NEXT_TERMINATOR.prev = (Node<E>) NEXT_TERMINATOR;
        try {
            MethodHandles.Lookup lookup = MethodHandles.lookup();
            HEAD = lookup.findVarHandle(ConcurrentLinkedDeque.class, "head", Node.class);
            TAIL = lookup.findVarHandle(ConcurrentLinkedDeque.class, "tail", Node.class);
            PREV = lookup.findVarHandle(Node.class, "prev", Node.class);
            NEXT = lookup.findVarHandle(Node.class, "next", Node.class);
            ITEM = lookup.findVarHandle(Node.class, "item", Object.class);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
