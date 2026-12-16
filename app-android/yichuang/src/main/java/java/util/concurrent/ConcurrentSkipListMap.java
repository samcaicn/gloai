package java.util.concurrent;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.Spliterator;
import java.util.concurrent.atomic.LongAdder;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.zip.ZipUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ConcurrentSkipListMap<K, V> extends AbstractMap<K, V> implements ConcurrentNavigableMap<K, V>, Cloneable, Serializable {
    private static final VarHandle ADDER;
    private static final int EQ = 1;
    private static final int GT = 0;
    private static final VarHandle HEAD;
    private static final int LT = 2;
    private static final VarHandle NEXT;
    private static final VarHandle RIGHT;
    private static final VarHandle VAL;
    private static final long serialVersionUID = -8627078645895051609L;
    private transient LongAdder adder;
    final Comparator<? super K> comparator;
    private transient SubMap<K, V> descendingMap;
    private transient EntrySet<K, V> entrySet;
    private transient Index<K, V> head;
    private transient KeySet<K, V> keySet;
    private transient Values<K, V> values;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap headMap(Object obj, boolean z) {
        return headMap((ConcurrentSkipListMap<K, V>) obj, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public /* bridge */ /* synthetic */ SortedMap headMap(Object obj) {
        return headMap((ConcurrentSkipListMap<K, V>) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
        return subMap((boolean) obj, z, (boolean) obj2, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public /* bridge */ /* synthetic */ NavigableMap tailMap(Object obj, boolean z) {
        return tailMap((ConcurrentSkipListMap<K, V>) obj, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public /* bridge */ /* synthetic */ SortedMap tailMap(Object obj) {
        return tailMap((ConcurrentSkipListMap<K, V>) obj);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Node<K, V> {
        final K key;
        Node<K, V> next;
        V val;

        Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.val = value;
            this.next = next;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Index<K, V> {
        final Index<K, V> down;
        final Node<K, V> node;
        Index<K, V> right;

        Index(Node<K, V> node, Index<K, V> down, Index<K, V> right) {
            this.node = node;
            this.down = down;
            this.right = right;
        }
    }

    static int cpr(Comparator c, Object x, Object y) {
        return c != null ? c.compare(x, y) : ((Comparable) x).compareTo(y);
    }

    final Node<K, V> baseHead() {
        VarHandle.acquireFence();
        Index<K, V> h = this.head;
        if (h == null) {
            return null;
        }
        return h.node;
    }

    static <K, V> void unlinkNode(Node<K, V> b, Node<K, V> n) {
        Node<K, V> p;
        if (b == null || n == null) {
            return;
        }
        while (true) {
            Node<K, V> f = n.next;
            if (f != null && f.key == null) {
                p = f.next;
                break;
            } else if ((boolean) NEXT.compareAndSet(n, f, new Node(null, null, f))) {
                p = f;
                break;
            }
        }
        (boolean) NEXT.compareAndSet(b, n, p);
    }

    private void addCount(long c) {
        LongAdder a;
        VarHandle varHandle;
        LongAdder longAdder;
        do {
            LongAdder longAdder2 = this.adder;
            a = longAdder2;
            if (longAdder2 != null) {
                break;
            }
            varHandle = ADDER;
            longAdder = new LongAdder();
            a = longAdder;
        } while (!(boolean) varHandle.compareAndSet(this, null, longAdder));
        a.add(c);
    }

    final long getAdderCount() {
        LongAdder a;
        VarHandle varHandle;
        LongAdder longAdder;
        do {
            LongAdder longAdder2 = this.adder;
            a = longAdder2;
            if (longAdder2 != null) {
                break;
            }
            varHandle = ADDER;
            longAdder = new LongAdder();
            a = longAdder;
        } while (!(boolean) varHandle.compareAndSet(this, null, longAdder));
        long c = a.sum();
        if (c <= 0) {
            return 0L;
        }
        return c;
    }

    private Node<K, V> findPredecessor(Object key, Comparator<? super K> cmp) {
        K k;
        VarHandle.acquireFence();
        Index<K, V> index = this.head;
        Index<K, V> q = index;
        if (index == null || key == null) {
            return null;
        }
        while (true) {
            Index<K, V> r = q.right;
            if (r != null) {
                Node<K, V> p = r.node;
                if (p == null || (k = p.key) == null || p.val == null) {
                    (boolean) RIGHT.compareAndSet(q, r, r.right);
                } else if (cpr(cmp, key, k) > 0) {
                    q = r;
                }
            }
            Index<K, V> d = q.down;
            if (d != null) {
                q = d;
            } else {
                return q.node;
            }
        }
    }

    private Node<K, V> findNode(Object key) {
        if (key == null) {
            throw new NullPointerException();
        }
        Comparator<? super K> cmp = this.comparator;
        while (true) {
            Node<K, V> findPredecessor = findPredecessor(key, cmp);
            Node<K, V> b = findPredecessor;
            if (findPredecessor == null) {
                return null;
            }
            while (true) {
                Node<K, V> n = b.next;
                if (n != null) {
                    K k = n.key;
                    if (k == null) {
                        break;
                    }
                    if (n.val == null) {
                        unlinkNode(b, n);
                    } else {
                        int c = cpr(cmp, key, k);
                        if (c > 0) {
                            b = n;
                        } else {
                            if (c == 0) {
                                return n;
                            }
                            return null;
                        }
                    }
                } else {
                    return null;
                }
            }
        }
    }

    private V doGet(Object key) {
        int c;
        K k;
        V v;
        VarHandle.acquireFence();
        if (key == null) {
            throw new NullPointerException();
        }
        Comparator<? super K> cmp = this.comparator;
        Index<K, V> index = this.head;
        Index<K, V> q = index;
        if (index == null) {
            return null;
        }
        while (true) {
            Index<K, V> r = q.right;
            if (r != null) {
                Node<K, V> p = r.node;
                if (p == null || (k = p.key) == null || (v = p.val) == null) {
                    (boolean) RIGHT.compareAndSet(q, r, r.right);
                } else {
                    int c2 = cpr(cmp, key, k);
                    if (c2 > 0) {
                        q = r;
                    } else if (c2 == 0) {
                        return v;
                    }
                }
            }
            Index<K, V> d = q.down;
            if (d != null) {
                q = d;
            } else {
                Node<K, V> node = q.node;
                Node<K, V> b = node;
                if (node == null) {
                    return null;
                }
                while (true) {
                    Node<K, V> n = b.next;
                    if (n == null) {
                        return null;
                    }
                    K k2 = n.key;
                    V v2 = n.val;
                    if (v2 == null || k2 == null || (c = cpr(cmp, key, k2)) > 0) {
                        b = n;
                    } else {
                        if (c != 0) {
                            return null;
                        }
                        return v2;
                    }
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0097, code lost:
    
        return r9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private V doPut(K r18, V r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentSkipListMap.doPut(java.lang.Object, java.lang.Object, boolean):java.lang.Object");
    }

    static <K, V> boolean addIndices(Index<K, V> q, int skips, Index<K, V> x, Comparator<? super K> cmp) {
        Node<K, V> z;
        K key;
        int c;
        K k;
        if (x != null && (z = x.node) != null && (key = z.key) != null && q != null) {
            boolean retrying = false;
            while (true) {
                Index<K, V> r = q.right;
                if (r != null) {
                    Node<K, V> p = r.node;
                    if (p == null || (k = p.key) == null || p.val == null) {
                        (boolean) RIGHT.compareAndSet(q, r, r.right);
                        c = 0;
                    } else {
                        int cpr = cpr(cmp, key, k);
                        c = cpr;
                        if (cpr > 0) {
                            q = r;
                        } else if (c == 0) {
                            break;
                        }
                    }
                } else {
                    c = -1;
                }
                if (c < 0) {
                    Index<K, V> d = q.down;
                    if (d != null && skips > 0) {
                        skips--;
                        q = d;
                    } else {
                        if (d != null && !retrying && !addIndices(d, 0, x.down, cmp)) {
                            break;
                        }
                        x.right = r;
                        if ((boolean) RIGHT.compareAndSet(q, r, x)) {
                            return true;
                        }
                        retrying = true;
                    }
                }
            }
        }
        return false;
    }

    final V doRemove(Object key, Object value) {
        if (key == null) {
            throw new NullPointerException();
        }
        Comparator<? super K> cmp = this.comparator;
        V result = null;
        loop0: while (true) {
            Node<K, V> findPredecessor = findPredecessor(key, cmp);
            Node<K, V> b = findPredecessor;
            if (findPredecessor == null || result != null) {
                break;
            }
            while (true) {
                Node<K, V> n = b.next;
                if (n == null) {
                    break loop0;
                }
                K k = n.key;
                if (k != null) {
                    V v = n.val;
                    if (v == null) {
                        unlinkNode(b, n);
                    } else {
                        int c = cpr(cmp, key, k);
                        if (c > 0) {
                            b = n;
                        } else {
                            if (c < 0 || (value != null && !value.equals(v))) {
                                break loop0;
                            }
                            if ((boolean) VAL.compareAndSet(n, v, null)) {
                                result = v;
                                unlinkNode(b, n);
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (result != null) {
            tryReduceLevel();
            addCount(-1L);
        }
        return result;
    }

    private void tryReduceLevel() {
        Index<K, V> d;
        Index<K, V> e;
        Index<K, V> h = this.head;
        if (h != null && h.right == null && (d = h.down) != null && d.right == null && (e = d.down) != null && e.right == null && (boolean) HEAD.compareAndSet(this, h, d) && h.right != null) {
            (boolean) HEAD.compareAndSet(this, d, h);
        }
    }

    final Node<K, V> findFirst() {
        Node<K, V> b = baseHead();
        if (b == null) {
            return null;
        }
        while (true) {
            Node<K, V> n = b.next;
            if (n != null) {
                if (n.val != null) {
                    return n;
                }
                unlinkNode(b, n);
            } else {
                return null;
            }
        }
    }

    final AbstractMap.SimpleImmutableEntry<K, V> findFirstEntry() {
        Node<K, V> b = baseHead();
        if (b == null) {
            return null;
        }
        while (true) {
            Node<K, V> n = b.next;
            if (n != null) {
                V v = n.val;
                if (v == null) {
                    unlinkNode(b, n);
                } else {
                    return new AbstractMap.SimpleImmutableEntry<>(n.key, v);
                }
            } else {
                return null;
            }
        }
    }

    private AbstractMap.SimpleImmutableEntry<K, V> doRemoveFirstEntry() {
        Node<K, V> b = baseHead();
        if (b != null) {
            while (true) {
                Node<K, V> n = b.next;
                if (n == null) {
                    break;
                }
                V v = n.val;
                if (v == null || (boolean) VAL.compareAndSet(n, v, null)) {
                    K k = n.key;
                    unlinkNode(b, n);
                    if (v != null) {
                        tryReduceLevel();
                        findPredecessor(k, this.comparator);
                        addCount(-1L);
                        return new AbstractMap.SimpleImmutableEntry<>(k, v);
                    }
                }
            }
        }
        return null;
    }

    final Node<K, V> findLast() {
        while (true) {
            VarHandle.acquireFence();
            Index<K, V> index = this.head;
            Index<K, V> q = index;
            if (index != null) {
                while (true) {
                    Index<K, V> r = q.right;
                    if (r != null) {
                        Node<K, V> p = r.node;
                        if (p == null || p.val == null) {
                            (boolean) RIGHT.compareAndSet(q, r, r.right);
                        } else {
                            q = r;
                        }
                    } else {
                        Index<K, V> d = q.down;
                        if (d == null) {
                            break;
                        }
                        q = d;
                    }
                }
                Node<K, V> b = q.node;
                if (b != null) {
                    while (true) {
                        Node<K, V> n = b.next;
                        if (n == null) {
                            if (b.key != null) {
                                return b;
                            }
                            return null;
                        }
                        if (n.key == null) {
                            break;
                        }
                        if (n.val == null) {
                            unlinkNode(b, n);
                        } else {
                            b = n;
                        }
                    }
                }
            } else {
                return null;
            }
        }
    }

    final AbstractMap.SimpleImmutableEntry<K, V> findLastEntry() {
        Node<K, V> n;
        V v;
        do {
            n = findLast();
            if (n == null) {
                return null;
            }
            v = n.val;
        } while (v == null);
        return new AbstractMap.SimpleImmutableEntry<>(n.key, v);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0001, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x003f, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.util.Map.Entry<K, V> doRemoveLastEntry() {
        /*
            r7 = this;
        L1:
            java.lang.invoke.VarHandle.acquireFence()
            java.util.concurrent.ConcurrentSkipListMap$Index<K, V> r0 = r7.head
            r1 = r0
            r2 = 0
            if (r0 != 0) goto Lb
            goto L3f
        Lb:
            java.util.concurrent.ConcurrentSkipListMap$Index<K, V> r0 = r1.right
            r3 = r0
            if (r0 == 0) goto L29
            java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r0 = r3.node
            r4 = r0
            if (r0 == 0) goto L20
            V r0 = r4.val
            if (r0 != 0) goto L1a
            goto L20
        L1a:
            java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r0 = r4.next
            if (r0 == 0) goto L29
            r1 = r3
            goto Lb
        L20:
            java.lang.invoke.VarHandle r0 = java.util.concurrent.ConcurrentSkipListMap.RIGHT
            java.util.concurrent.ConcurrentSkipListMap$Index<K, V> r5 = r3.right
            (boolean) r0.compareAndSet(r1, r3, r5)
            goto Lb
        L29:
            java.util.concurrent.ConcurrentSkipListMap$Index<K, V> r0 = r1.down
            r4 = r0
            if (r0 == 0) goto L30
            r1 = r4
            goto Lb
        L30:
            java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r0 = r1.node
            if (r0 == 0) goto L75
        L35:
            java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r3 = r0.next
            r4 = r3
            if (r3 != 0) goto L40
            K r3 = r0.key
            if (r3 != 0) goto L75
        L3f:
            return r2
        L40:
            K r3 = r4.key
            r5 = r3
            if (r3 != 0) goto L46
            goto L75
        L46:
            V r3 = r4.val
            r6 = r3
            if (r3 != 0) goto L4f
            unlinkNode(r0, r4)
            goto L74
        L4f:
            java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r3 = r4.next
            if (r3 == 0) goto L55
            r0 = r4
            goto L74
        L55:
            java.lang.invoke.VarHandle r3 = java.util.concurrent.ConcurrentSkipListMap.VAL
            boolean r3 = (boolean) r3.compareAndSet(r4, r6, r2)
            if (r3 == 0) goto L74
            unlinkNode(r0, r4)
            r7.tryReduceLevel()
            java.util.Comparator<? super K> r2 = r7.comparator
            r7.findPredecessor(r5, r2)
            r2 = -1
            r7.addCount(r2)
            java.util.AbstractMap$SimpleImmutableEntry r2 = new java.util.AbstractMap$SimpleImmutableEntry
            r2.<init>(r5, r6)
            return r2
        L74:
            goto L35
        L75:
            goto L1
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentSkipListMap.doRemoveLastEntry():java.util.Map$Entry");
    }

    final Node<K, V> findNear(K key, int rel, Comparator<? super K> cmp) {
        Node<K, V> result;
        if (key == null) {
            throw new NullPointerException();
        }
        loop0: while (true) {
            Node<K, V> findPredecessor = findPredecessor(key, cmp);
            Node<K, V> b = findPredecessor;
            if (findPredecessor == null) {
                return null;
            }
            while (true) {
                result = b.next;
                if (result == null) {
                    if ((rel & 2) != 0 && b.key != null) {
                        result = b;
                    }
                    return result;
                }
                K k = result.key;
                if (k == null) {
                    break;
                }
                if (result.val == null) {
                    unlinkNode(b, result);
                } else {
                    int c = cpr(cmp, key, k);
                    if ((c != 0 || (rel & 1) == 0) && (c >= 0 || (rel & 2) != 0)) {
                        if (c <= 0 && (rel & 2) != 0) {
                            return b.key != null ? b : null;
                        }
                        b = result;
                    }
                }
            }
        }
        return result;
    }

    final AbstractMap.SimpleImmutableEntry<K, V> findNearEntry(K key, int rel, Comparator<? super K> cmp) {
        Node<K, V> n;
        V v;
        do {
            n = findNear(key, rel, cmp);
            if (n == null) {
                return null;
            }
            v = n.val;
        } while (v == null);
        return new AbstractMap.SimpleImmutableEntry<>(n.key, v);
    }

    public ConcurrentSkipListMap() {
        this.comparator = null;
    }

    public ConcurrentSkipListMap(Comparator<? super K> comparator) {
        this.comparator = comparator;
    }

    public ConcurrentSkipListMap(Map<? extends K, ? extends V> m) {
        this.comparator = null;
        putAll(m);
    }

    public ConcurrentSkipListMap(SortedMap<K, ? extends V> m) {
        this.comparator = m.comparator();
        buildFromSorted(m);
    }

    @Override // java.util.AbstractMap
    public ConcurrentSkipListMap<K, V> clone() {
        try {
            ConcurrentSkipListMap<K, V> clone = (ConcurrentSkipListMap) super.clone();
            clone.keySet = null;
            clone.entrySet = null;
            clone.values = null;
            clone.descendingMap = null;
            clone.adder = null;
            clone.buildFromSorted(this);
            return clone;
        } catch (CloneNotSupportedException e) {
            throw new InternalError();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void buildFromSorted(SortedMap<K, ? extends V> sortedMap) {
        if (sortedMap == null) {
            throw new NullPointerException();
        }
        Index[] indexArr = new Index[64];
        Node node = null;
        Node<K, V> node2 = new Node<>(null, null, null);
        Index<K, V> index = new Index<>(node2, null, null);
        indexArr[0] = index;
        long j = 0;
        for (Map.Entry<K, ? extends V> entry : sortedMap.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if (key == null || value == null) {
                throw new NullPointerException();
            }
            Node<K, V> node3 = new Node<>(key, value, node);
            node2.next = node3;
            node2 = node3;
            long j2 = j + 1;
            j = j2;
            if ((j2 & 3) == 0) {
                long j3 = j >>> 2;
                int i = 0;
                Index<K, V> index2 = null;
                Index index3 = node;
                while (true) {
                    index2 = new Index<>(node3, index2, index3);
                    Index index4 = indexArr[i];
                    if (index4 == null) {
                        Index<K, V> index5 = new Index<>(index.node, index, index2);
                        indexArr[i] = index5;
                        index = index5;
                    } else {
                        index4.right = index2;
                        indexArr[i] = index2;
                    }
                    int i2 = i + 1;
                    if (i2 < indexArr.length) {
                        long j4 = j3 >>> 1;
                        j3 = j4;
                        if ((j4 & 1) == 0) {
                            break;
                        }
                        i = i2;
                        index3 = 0;
                    }
                }
            }
            node = null;
        }
        if (j != 0) {
            VarHandle.releaseFence();
            addCount(j);
            this.head = index;
            VarHandle.fullFence();
        }
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        Node<K, V> baseHead = baseHead();
        Node<K, V> b = baseHead;
        if (baseHead != null) {
            while (true) {
                Node<K, V> n = b.next;
                if (n == null) {
                    break;
                }
                V v = n.val;
                if (v != null) {
                    s.writeObject(n.key);
                    s.writeObject(v);
                }
                b = n;
            }
        }
        s.writeObject(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
        Index[] indexArr = new Index[64];
        Node node = null;
        Node<K, V> node2 = new Node<>(null, null, null);
        Index<K, V> index = new Index<>(node2, null, null);
        indexArr[0] = index;
        Comparator<? super K> comparator = this.comparator;
        Object obj = null;
        long j = 0;
        while (true) {
            Object readObject = objectInputStream.readObject();
            if (readObject == null) {
                if (j != 0) {
                    VarHandle.releaseFence();
                    addCount(j);
                    this.head = index;
                    VarHandle.fullFence();
                    return;
                }
                return;
            }
            Object readObject2 = objectInputStream.readObject();
            if (readObject2 == null) {
                throw new NullPointerException();
            }
            if (obj != null && cpr(comparator, obj, readObject) > 0) {
                throw new IllegalStateException("out of order");
            }
            obj = readObject;
            Node<K, V> node3 = new Node<>(readObject, readObject2, node);
            node2.next = node3;
            node2 = node3;
            long j2 = j + 1;
            j = j2;
            if ((j2 & 3) == 0) {
                long j3 = j >>> 2;
                int i = 0;
                Index<K, V> index2 = null;
                Index index3 = node;
                while (true) {
                    index2 = new Index<>(node3, index2, index3);
                    Index index4 = indexArr[i];
                    if (index4 == null) {
                        Index<K, V> index5 = new Index<>(index.node, index, index2);
                        indexArr[i] = index5;
                        index = index5;
                    } else {
                        index4.right = index2;
                        indexArr[i] = index2;
                    }
                    int i2 = i + 1;
                    if (i2 < indexArr.length) {
                        long j4 = j3 >>> 1;
                        j3 = j4;
                        if ((j4 & 1) == 0) {
                            break;
                        }
                        i = i2;
                        index3 = 0;
                    }
                }
            }
            node = null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return doGet(key) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        return doGet(key);
    }

    @Override // java.util.Map
    public V getOrDefault(Object key, V defaultValue) {
        V v = doGet(key);
        return v == null ? defaultValue : v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        if (value == null) {
            throw new NullPointerException();
        }
        return doPut(key, value, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        return doRemove(key, null);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        if (value == null) {
            throw new NullPointerException();
        }
        Node<K, V> baseHead = baseHead();
        Node<K, V> b = baseHead;
        if (baseHead == null) {
            return false;
        }
        while (true) {
            Node<K, V> n = b.next;
            if (n != null) {
                V v = n.val;
                if (v != null && value.equals(v)) {
                    return true;
                }
                b = n;
            } else {
                return false;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        if (baseHead() == null) {
            return 0;
        }
        long c = getAdderCount();
        if (c >= ZipUtils.UPPER_UNIXTIME_BOUND) {
            return Integer.MAX_VALUE;
        }
        return (int) c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return findFirst() == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        VarHandle.acquireFence();
        while (true) {
            Index<K, V> h = this.head;
            if (h != null) {
                Index<K, V> r = h.right;
                if (r != null) {
                    (boolean) RIGHT.compareAndSet(h, r, null);
                } else {
                    Index<K, V> d = h.down;
                    if (d != null) {
                        (boolean) HEAD.compareAndSet(this, h, d);
                    } else {
                        long count = 0;
                        Node<K, V> b = h.node;
                        if (b != null) {
                            while (true) {
                                Node<K, V> n = b.next;
                                if (n == null) {
                                    break;
                                }
                                V v = n.val;
                                V v2 = v;
                                if (v != null && (boolean) VAL.compareAndSet(n, v2, null)) {
                                    count--;
                                    v2 = null;
                                }
                                if (v2 == null) {
                                    unlinkNode(b, n);
                                }
                            }
                        }
                        if (count != 0) {
                            addCount(count);
                        } else {
                            return;
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // java.util.Map
    public V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) {
        V r;
        if (key == null || mappingFunction == null) {
            throw new NullPointerException();
        }
        V v = doGet(key);
        if (v != null || (r = mappingFunction.apply(key)) == null) {
            return v;
        }
        V p = doPut(key, r, true);
        return p == null ? r : p;
    }

    @Override // java.util.Map
    public V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        if (key == null || remappingFunction == null) {
            throw new NullPointerException();
        }
        while (true) {
            Node<K, V> n = findNode(key);
            if (n != null) {
                Object obj = n.val;
                if (obj != null) {
                    V r = remappingFunction.apply(key, obj);
                    if (r != null) {
                        if ((boolean) VAL.compareAndSet(n, obj, r)) {
                            return r;
                        }
                    } else if (doRemove(key, obj) != null) {
                        return null;
                    }
                }
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        return null;
     */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public V compute(K r6, java.util.function.BiFunction<? super K, ? super V, ? extends V> r7) {
        /*
            r5 = this;
            if (r6 == 0) goto L3b
            if (r7 == 0) goto L3b
        L4:
            java.util.concurrent.ConcurrentSkipListMap$Node r0 = r5.findNode(r6)
            r1 = r0
            r2 = 0
            if (r0 != 0) goto L1c
            java.lang.Object r0 = r7.apply(r6, r2)
            r3 = r0
            if (r0 != 0) goto L14
            goto L39
        L14:
            r0 = 1
            java.lang.Object r0 = r5.doPut(r6, r3, r0)
            if (r0 != 0) goto L3a
            return r3
        L1c:
            V r0 = r1.val
            r3 = r0
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r7.apply(r6, r3)
            r4 = r0
            if (r0 == 0) goto L32
            java.lang.invoke.VarHandle r0 = java.util.concurrent.ConcurrentSkipListMap.VAL
            boolean r0 = (boolean) r0.compareAndSet(r1, r3, r4)
            if (r0 == 0) goto L3a
            return r4
        L32:
            java.lang.Object r0 = r5.doRemove(r6, r3)
            if (r0 == 0) goto L3a
        L39:
            return r2
        L3a:
            goto L4
        L3b:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentSkipListMap.compute(java.lang.Object, java.util.function.BiFunction):java.lang.Object");
    }

    @Override // java.util.Map
    public V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
        if (key == null || value == null || remappingFunction == null) {
            throw new NullPointerException();
        }
        while (true) {
            Node<K, V> n = findNode(key);
            if (n == null) {
                if (doPut(key, value, true) == null) {
                    return value;
                }
            } else {
                Object obj = n.val;
                if (obj == null) {
                    continue;
                } else {
                    V r = remappingFunction.apply(obj, value);
                    if (r != null) {
                        if ((boolean) VAL.compareAndSet(n, obj, r)) {
                            return r;
                        }
                    } else if (doRemove(key, obj) != null) {
                        return null;
                    }
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public NavigableSet<K> keySet() {
        KeySet<K, V> ks = this.keySet;
        if (ks != null) {
            return ks;
        }
        KeySet<K, V> keySet = new KeySet<>(this);
        this.keySet = keySet;
        return keySet;
    }

    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public NavigableSet<K> navigableKeySet() {
        KeySet<K, V> ks = this.keySet;
        if (ks != null) {
            return ks;
        }
        KeySet<K, V> keySet = new KeySet<>(this);
        this.keySet = keySet;
        return keySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Values<K, V> vs = this.values;
        if (vs != null) {
            return vs;
        }
        Values<K, V> values = new Values<>(this);
        this.values = values;
        return values;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        EntrySet<K, V> es = this.entrySet;
        if (es != null) {
            return es;
        }
        EntrySet<K, V> entrySet = new EntrySet<>(this);
        this.entrySet = entrySet;
        return entrySet;
    }

    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public ConcurrentNavigableMap<K, V> descendingMap() {
        ConcurrentNavigableMap<K, V> dm = this.descendingMap;
        if (dm != null) {
            return dm;
        }
        SubMap<K, V> subMap = new SubMap<>(this, null, false, null, false, true);
        this.descendingMap = subMap;
        return subMap;
    }

    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public NavigableSet<K> descendingKeySet() {
        return descendingMap().navigableKeySet();
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0065, code lost:
    
        return false;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r14) {
        /*
            r13 = this;
            r0 = 1
            if (r14 != r13) goto L4
            return r0
        L4:
            boolean r1 = r14 instanceof java.util.Map
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r1 = r14
            java.util.Map r1 = (java.util.Map) r1
            java.util.Comparator<? super K> r3 = r13.comparator     // Catch: java.lang.Throwable -> Lbd
            java.util.Set r4 = r1.entrySet()     // Catch: java.lang.Throwable -> Lbd
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> Lbd
            boolean r5 = r1 instanceof java.util.SortedMap     // Catch: java.lang.Throwable -> Lbd
            if (r5 == 0) goto L6e
            r5 = r1
            java.util.SortedMap r5 = (java.util.SortedMap) r5     // Catch: java.lang.Throwable -> Lbd
            java.util.Comparator r5 = r5.comparator()     // Catch: java.lang.Throwable -> Lbd
            if (r5 != r3) goto L6e
            java.util.concurrent.ConcurrentSkipListMap$Node r5 = r13.baseHead()     // Catch: java.lang.Throwable -> Lbd
            r6 = r5
            if (r5 == 0) goto L68
        L2b:
            java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r5 = r6.next     // Catch: java.lang.Throwable -> Lbd
            r7 = r5
            if (r5 == 0) goto L68
            V r5 = r7.val     // Catch: java.lang.Throwable -> Lbd
            r8 = r5
            if (r5 == 0) goto L66
            K r5 = r7.key     // Catch: java.lang.Throwable -> Lbd
            r9 = r5
            if (r5 == 0) goto L66
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> Lbd
            if (r5 != 0) goto L41
            return r2
        L41:
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> Lbd
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r10 = r5.getKey()     // Catch: java.lang.Throwable -> Lbd
            java.lang.Object r11 = r5.getValue()     // Catch: java.lang.Throwable -> Lbd
            if (r10 == 0) goto L65
            if (r11 != 0) goto L54
            goto L65
        L54:
            int r12 = cpr(r3, r9, r10)     // Catch: java.lang.ClassCastException -> L63 java.lang.Throwable -> Lbd
            if (r12 == 0) goto L5b
            return r2
        L5b:
            boolean r12 = r11.equals(r8)     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            if (r12 != 0) goto L66
            return r2
        L63:
            r0 = move-exception
            return r2
        L65:
            return r2
        L66:
            r6 = r7
            goto L2b
        L68:
            boolean r2 = r4.hasNext()     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            r0 = r0 ^ r2
            return r0
        L6e:
            boolean r5 = r4.hasNext()     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            if (r5 == 0) goto L96
            java.lang.Object r5 = r4.next()     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            java.lang.Object r6 = r5.getKey()     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            java.lang.Object r7 = r5.getValue()     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            if (r6 == 0) goto L95
            if (r7 == 0) goto L95
            java.lang.Object r8 = r13.get(r6)     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            r9 = r8
            if (r8 == 0) goto L95
            boolean r8 = r9.equals(r7)     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            if (r8 != 0) goto L94
            goto L95
        L94:
            goto L6e
        L95:
            return r2
        L96:
            java.util.concurrent.ConcurrentSkipListMap$Node r5 = r13.baseHead()     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            r6 = r5
            if (r5 == 0) goto Lbc
        L9d:
            java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r5 = r6.next     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            r7 = r5
            if (r5 == 0) goto Lbc
            V r5 = r7.val     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            r8 = r5
            if (r5 == 0) goto Lba
            K r5 = r7.key     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            r9 = r5
            if (r5 == 0) goto Lba
            java.lang.Object r5 = r1.get(r9)     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            r10 = r5
            if (r5 == 0) goto Lb9
            boolean r5 = r10.equals(r8)     // Catch: java.lang.Throwable -> Lbd java.lang.Throwable -> Lbd
            if (r5 != 0) goto Lba
        Lb9:
            return r2
        Lba:
            r6 = r7
            goto L9d
        Lbc:
            return r0
        Lbd:
            r0 = move-exception
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentSkipListMap.equals(java.lang.Object):boolean");
    }

    @Override // java.util.Map
    public V putIfAbsent(K key, V value) {
        if (value == null) {
            throw new NullPointerException();
        }
        return doPut(key, value, true);
    }

    @Override // java.util.Map
    public boolean remove(Object key, Object value) {
        if (key != null) {
            return (value == null || doRemove(key, value) == null) ? false : true;
        }
        throw new NullPointerException();
    }

    @Override // java.util.Map
    public boolean replace(K key, V oldValue, V newValue) {
        if (key == null || oldValue == null || newValue == null) {
            throw new NullPointerException();
        }
        while (true) {
            Node<K, V> n = findNode(key);
            if (n == null) {
                return false;
            }
            V v = n.val;
            if (v != null) {
                if (!oldValue.equals(v)) {
                    return false;
                }
                if ((boolean) VAL.compareAndSet(n, v, newValue)) {
                    return true;
                }
            }
        }
    }

    @Override // java.util.Map
    public V replace(K key, V value) {
        if (key == null || value == null) {
            throw new NullPointerException();
        }
        while (true) {
            Node<K, V> n = findNode(key);
            if (n == null) {
                return null;
            }
            V v = n.val;
            if (v != null && (boolean) VAL.compareAndSet(n, v, value)) {
                return v;
            }
        }
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return this.comparator;
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        Node<K, V> n = findFirst();
        if (n == null) {
            throw new NoSuchElementException();
        }
        return n.key;
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        Node<K, V> n = findLast();
        if (n == null) {
            throw new NoSuchElementException();
        }
        return n.key;
    }

    @Override // java.util.SortedMap, java.util.SequencedMap
    public V putFirst(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedMap, java.util.SequencedMap
    public V putLast(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public ConcurrentNavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
        if (fromKey == null || toKey == null) {
            throw new NullPointerException();
        }
        return new SubMap(this, fromKey, fromInclusive, toKey, toInclusive, false);
    }

    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public ConcurrentNavigableMap<K, V> headMap(K toKey, boolean inclusive) {
        if (toKey == null) {
            throw new NullPointerException();
        }
        return new SubMap(this, null, false, toKey, inclusive, false);
    }

    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public ConcurrentNavigableMap<K, V> tailMap(K fromKey, boolean inclusive) {
        if (fromKey == null) {
            throw new NullPointerException();
        }
        return new SubMap(this, fromKey, inclusive, null, false, false);
    }

    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public ConcurrentNavigableMap<K, V> subMap(K fromKey, K toKey) {
        return subMap((boolean) fromKey, true, (boolean) toKey, false);
    }

    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public ConcurrentNavigableMap<K, V> headMap(K toKey) {
        return headMap((ConcurrentSkipListMap<K, V>) toKey, false);
    }

    @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
    public ConcurrentNavigableMap<K, V> tailMap(K fromKey) {
        return tailMap((ConcurrentSkipListMap<K, V>) fromKey, true);
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lowerEntry(K key) {
        return findNearEntry(key, 2, this.comparator);
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K key) {
        Node<K, V> n = findNear(key, 2, this.comparator);
        if (n == null) {
            return null;
        }
        return n.key;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> floorEntry(K key) {
        return findNearEntry(key, 3, this.comparator);
    }

    @Override // java.util.NavigableMap
    public K floorKey(K key) {
        Node<K, V> n = findNear(key, 3, this.comparator);
        if (n == null) {
            return null;
        }
        return n.key;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> ceilingEntry(K key) {
        return findNearEntry(key, 1, this.comparator);
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K key) {
        Node<K, V> n = findNear(key, 1, this.comparator);
        if (n == null) {
            return null;
        }
        return n.key;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> higherEntry(K key) {
        return findNearEntry(key, 0, this.comparator);
    }

    @Override // java.util.NavigableMap
    public K higherKey(K key) {
        Node<K, V> n = findNear(key, 0, this.comparator);
        if (n == null) {
            return null;
        }
        return n.key;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> firstEntry() {
        return findFirstEntry();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lastEntry() {
        return findLastEntry();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> pollFirstEntry() {
        return doRemoveFirstEntry();
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> pollLastEntry() {
        return doRemoveLastEntry();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public abstract class Iter<T> implements Iterator<T> {
        Node<K, V> lastReturned;
        Node<K, V> next;
        V nextValue;

        Iter() {
            advance(ConcurrentSkipListMap.this.baseHead());
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next != null;
        }

        final void advance(Node<K, V> b) {
            Node<K, V> n = null;
            V v = null;
            this.lastReturned = b;
            if (b != null) {
                while (true) {
                    Node<K, V> node = b.next;
                    n = node;
                    if (node == null) {
                        break;
                    }
                    V v2 = n.val;
                    v = v2;
                    if (v2 != null) {
                        break;
                    } else {
                        b = n;
                    }
                }
            }
            this.nextValue = v;
            this.next = n;
        }

        @Override // java.util.Iterator
        public final void remove() {
            K k;
            Node<K, V> n = this.lastReturned;
            if (n == null || (k = n.key) == null) {
                throw new IllegalStateException();
            }
            ConcurrentSkipListMap.this.remove(k);
            this.lastReturned = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class ValueIterator extends ConcurrentSkipListMap<K, V>.Iter<V> {
        ValueIterator() {
            super();
        }

        @Override // java.util.Iterator
        public V next() {
            V v = this.nextValue;
            if (v == null) {
                throw new NoSuchElementException();
            }
            advance(this.next);
            return v;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class KeyIterator extends ConcurrentSkipListMap<K, V>.Iter<K> {
        KeyIterator() {
            super();
        }

        @Override // java.util.Iterator
        public K next() {
            Node<K, V> n = this.next;
            if (n == null) {
                throw new NoSuchElementException();
            }
            K k = n.key;
            advance(n);
            return k;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class EntryIterator extends ConcurrentSkipListMap<K, V>.Iter<Map.Entry<K, V>> {
        EntryIterator() {
            super();
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            Node<K, V> n = this.next;
            if (n == null) {
                throw new NoSuchElementException();
            }
            K k = n.key;
            V v = this.nextValue;
            advance(n);
            return new AbstractMap.SimpleImmutableEntry(k, v);
        }
    }

    static final <E> List<E> toList(Collection<E> c) {
        ArrayList<E> list = new ArrayList<>();
        for (E e : c) {
            list.add(e);
        }
        return list;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class KeySet<K, V> extends AbstractSet<K> implements NavigableSet<K> {
        final ConcurrentNavigableMap<K, V> m;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet headSet(Object obj) {
            return headSet((KeySet<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.NavigableSet
        public /* bridge */ /* synthetic */ SortedSet tailSet(Object obj) {
            return tailSet((KeySet<K, V>) obj);
        }

        KeySet(ConcurrentNavigableMap<K, V> map) {
            this.m = map;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.m.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.m.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return this.m.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            return this.m.remove(o) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.m.clear();
        }

        @Override // java.util.NavigableSet
        public K lower(K e) {
            return this.m.lowerKey(e);
        }

        @Override // java.util.NavigableSet
        public K floor(K e) {
            return this.m.floorKey(e);
        }

        @Override // java.util.NavigableSet
        public K ceiling(K e) {
            return this.m.ceilingKey(e);
        }

        @Override // java.util.NavigableSet
        public K higher(K e) {
            return this.m.higherKey(e);
        }

        @Override // java.util.SortedSet
        public Comparator<? super K> comparator() {
            return this.m.comparator();
        }

        @Override // java.util.SortedSet
        public K first() {
            return this.m.firstKey();
        }

        @Override // java.util.SortedSet
        public K last() {
            return this.m.lastKey();
        }

        @Override // java.util.NavigableSet
        public K pollFirst() {
            Map.Entry<K, V> e = this.m.pollFirstEntry();
            if (e == null) {
                return null;
            }
            return e.getKey();
        }

        @Override // java.util.NavigableSet
        public K pollLast() {
            Map.Entry<K, V> e = this.m.pollLastEntry();
            if (e == null) {
                return null;
            }
            return e.getKey();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            if (this.m instanceof ConcurrentSkipListMap) {
                ConcurrentSkipListMap concurrentSkipListMap = (ConcurrentSkipListMap) this.m;
                Objects.requireNonNull(concurrentSkipListMap);
                return new KeyIterator();
            }
            SubMap subMap = (SubMap) this.m;
            Objects.requireNonNull(subMap);
            return new SubMap.SubMapKeyIterator();
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Set)) {
                return false;
            }
            Collection<?> c = (Collection) o;
            try {
                if (containsAll(c)) {
                    if (c.containsAll(this)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException e) {
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return ConcurrentSkipListMap.toList(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) ConcurrentSkipListMap.toList(this).toArray(tArr);
        }

        @Override // java.util.NavigableSet
        public Iterator<K> descendingIterator() {
            return descendingSet().iterator();
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K fromElement, boolean fromInclusive, K toElement, boolean toInclusive) {
            return new KeySet(this.m.subMap((boolean) fromElement, fromInclusive, (boolean) toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K toElement, boolean inclusive) {
            return new KeySet(this.m.headMap((ConcurrentNavigableMap<K, V>) toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K fromElement, boolean inclusive) {
            return new KeySet(this.m.tailMap((ConcurrentNavigableMap<K, V>) fromElement, inclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> subSet(K fromElement, K toElement) {
            return subSet(fromElement, true, toElement, false);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> headSet(K toElement) {
            return headSet(toElement, false);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> tailSet(K fromElement) {
            return tailSet(fromElement, true);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<K> descendingSet() {
            return new KeySet(this.m.descendingMap());
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Spliterator<K> spliterator() {
            if (this.m instanceof ConcurrentSkipListMap) {
                return ((ConcurrentSkipListMap) this.m).keySpliterator();
            }
            SubMap subMap = (SubMap) this.m;
            Objects.requireNonNull(subMap);
            return new SubMap.SubMapKeyIterator();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class Values<K, V> extends AbstractCollection<V> {
        final ConcurrentNavigableMap<K, V> m;

        Values(ConcurrentNavigableMap<K, V> map) {
            this.m = map;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            if (this.m instanceof ConcurrentSkipListMap) {
                ConcurrentSkipListMap concurrentSkipListMap = (ConcurrentSkipListMap) this.m;
                Objects.requireNonNull(concurrentSkipListMap);
                return new ValueIterator();
            }
            SubMap subMap = (SubMap) this.m;
            Objects.requireNonNull(subMap);
            return new SubMap.SubMapValueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.m.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.m.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return this.m.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.m.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return ConcurrentSkipListMap.toList(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) ConcurrentSkipListMap.toList(this).toArray(tArr);
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Spliterator<V> spliterator() {
            if (this.m instanceof ConcurrentSkipListMap) {
                return ((ConcurrentSkipListMap) this.m).valueSpliterator();
            }
            SubMap subMap = (SubMap) this.m;
            Objects.requireNonNull(subMap);
            return new SubMap.SubMapValueIterator();
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate<? super V> predicate) {
            if (predicate == null) {
                throw new NullPointerException();
            }
            if (this.m instanceof ConcurrentSkipListMap) {
                return ((ConcurrentSkipListMap) this.m).removeValueIf(predicate);
            }
            SubMap subMap = (SubMap) this.m;
            Objects.requireNonNull(subMap);
            SubMap.SubMapEntryIterator subMapEntryIterator = new SubMap.SubMapEntryIterator();
            boolean z = false;
            while (subMapEntryIterator.hasNext()) {
                Map.Entry<K, V> next = subMapEntryIterator.next();
                V value = next.getValue();
                if (predicate.test(value) && this.m.remove(next.getKey(), value)) {
                    z = true;
                }
            }
            return z;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class EntrySet<K, V> extends AbstractSet<Map.Entry<K, V>> {
        final ConcurrentNavigableMap<K, V> m;

        EntrySet(ConcurrentNavigableMap<K, V> map) {
            this.m = map;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            if (this.m instanceof ConcurrentSkipListMap) {
                ConcurrentSkipListMap concurrentSkipListMap = (ConcurrentSkipListMap) this.m;
                Objects.requireNonNull(concurrentSkipListMap);
                return new EntryIterator();
            }
            SubMap subMap = (SubMap) this.m;
            Objects.requireNonNull(subMap);
            return new SubMap.SubMapEntryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry<?, ?> e = (Map.Entry) o;
            V v = this.m.get(e.getKey());
            return v != null && v.equals(e.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry<?, ?> e = (Map.Entry) o;
            return this.m.remove(e.getKey(), e.getValue());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.m.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.m.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.m.clear();
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof Set)) {
                return false;
            }
            Collection<?> c = (Collection) o;
            try {
                if (containsAll(c)) {
                    if (c.containsAll(this)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException e) {
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return ConcurrentSkipListMap.toList(this).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) ConcurrentSkipListMap.toList(this).toArray(tArr);
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Spliterator<Map.Entry<K, V>> spliterator() {
            if (this.m instanceof ConcurrentSkipListMap) {
                return ((ConcurrentSkipListMap) this.m).entrySpliterator();
            }
            SubMap subMap = (SubMap) this.m;
            Objects.requireNonNull(subMap);
            return new SubMap.SubMapEntryIterator();
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate<? super Map.Entry<K, V>> filter) {
            if (filter == null) {
                throw new NullPointerException();
            }
            if (this.m instanceof ConcurrentSkipListMap) {
                return ((ConcurrentSkipListMap) this.m).removeEntryIf(filter);
            }
            SubMap subMap = (SubMap) this.m;
            Objects.requireNonNull(subMap);
            Iterator<Map.Entry<K, V>> it = new SubMap.SubMapEntryIterator();
            boolean removed = false;
            while (it.hasNext()) {
                Map.Entry<K, V> e = it.next();
                if (filter.test(e) && this.m.remove(e.getKey(), e.getValue())) {
                    removed = true;
                }
            }
            return removed;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class SubMap<K, V> extends AbstractMap<K, V> implements ConcurrentNavigableMap<K, V>, Serializable {
        private static final long serialVersionUID = -7647078645895051609L;
        private transient EntrySet<K, V> entrySetView;
        private final K hi;
        private final boolean hiInclusive;
        final boolean isDescending;
        private transient KeySet<K, V> keySetView;
        private final K lo;
        private final boolean loInclusive;
        final ConcurrentSkipListMap<K, V> m;
        private transient Values<K, V> valuesView;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap headMap(Object obj, boolean z) {
            return headMap((SubMap<K, V>) obj, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap headMap(Object obj) {
            return headMap((SubMap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ ConcurrentNavigableMap headMap(Object obj) {
            return headMap((SubMap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ ConcurrentNavigableMap headMap(Object obj, boolean z) {
            return headMap((SubMap<K, V>) obj, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
            return subMap((boolean) obj, z, (boolean) obj2, z2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ ConcurrentNavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
            return subMap((boolean) obj, z, (boolean) obj2, z2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ NavigableMap tailMap(Object obj, boolean z) {
            return tailMap((SubMap<K, V>) obj, z);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ SortedMap tailMap(Object obj) {
            return tailMap((SubMap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ ConcurrentNavigableMap tailMap(Object obj) {
            return tailMap((SubMap<K, V>) obj);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public /* bridge */ /* synthetic */ ConcurrentNavigableMap tailMap(Object obj, boolean z) {
            return tailMap((SubMap<K, V>) obj, z);
        }

        SubMap(ConcurrentSkipListMap<K, V> map, K fromKey, boolean fromInclusive, K toKey, boolean toInclusive, boolean isDescending) {
            Comparator<? super K> cmp = map.comparator;
            if (fromKey != null && toKey != null && ConcurrentSkipListMap.cpr(cmp, fromKey, toKey) > 0) {
                throw new IllegalArgumentException("inconsistent range");
            }
            this.m = map;
            this.lo = fromKey;
            this.hi = toKey;
            this.loInclusive = fromInclusive;
            this.hiInclusive = toInclusive;
            this.isDescending = isDescending;
        }

        boolean tooLow(Object key, Comparator<? super K> cmp) {
            int c;
            return this.lo != null && ((c = ConcurrentSkipListMap.cpr(cmp, key, this.lo)) < 0 || (c == 0 && !this.loInclusive));
        }

        boolean tooHigh(Object key, Comparator<? super K> cmp) {
            int c;
            return this.hi != null && ((c = ConcurrentSkipListMap.cpr(cmp, key, this.hi)) > 0 || (c == 0 && !this.hiInclusive));
        }

        boolean inBounds(Object key, Comparator<? super K> cmp) {
            return (tooLow(key, cmp) || tooHigh(key, cmp)) ? false : true;
        }

        void checkKeyBounds(K key, Comparator<? super K> cmp) {
            if (key == null) {
                throw new NullPointerException();
            }
            if (!inBounds(key, cmp)) {
                throw new IllegalArgumentException("key out of range");
            }
        }

        boolean isBeforeEnd(Node<K, V> n, Comparator<? super K> cmp) {
            K k;
            if (n == null) {
                return false;
            }
            if (this.hi == null || (k = n.key) == null) {
                return true;
            }
            int c = ConcurrentSkipListMap.cpr(cmp, k, this.hi);
            return c < 0 || (c == 0 && this.hiInclusive);
        }

        Node<K, V> loNode(Comparator<? super K> cmp) {
            if (this.lo == null) {
                return this.m.findFirst();
            }
            if (this.loInclusive) {
                return this.m.findNear(this.lo, 1, cmp);
            }
            return this.m.findNear(this.lo, 0, cmp);
        }

        Node<K, V> hiNode(Comparator<? super K> cmp) {
            if (this.hi == null) {
                return this.m.findLast();
            }
            if (this.hiInclusive) {
                return this.m.findNear(this.hi, 3, cmp);
            }
            return this.m.findNear(this.hi, 2, cmp);
        }

        K lowestKey() {
            Comparator<? super K> cmp = this.m.comparator;
            Node<K, V> n = loNode(cmp);
            if (isBeforeEnd(n, cmp)) {
                return n.key;
            }
            throw new NoSuchElementException();
        }

        K highestKey() {
            Comparator<? super K> cmp = this.m.comparator;
            Node<K, V> n = hiNode(cmp);
            if (n != null) {
                K last = n.key;
                if (inBounds(last, cmp)) {
                    return last;
                }
            }
            throw new NoSuchElementException();
        }

        Map.Entry<K, V> lowestEntry() {
            Node<K, V> n;
            V v;
            Comparator<? super K> cmp = this.m.comparator;
            do {
                n = loNode(cmp);
                if (n == null || !isBeforeEnd(n, cmp)) {
                    return null;
                }
                v = n.val;
            } while (v == null);
            return new AbstractMap.SimpleImmutableEntry(n.key, v);
        }

        Map.Entry<K, V> highestEntry() {
            Node<K, V> n;
            V v;
            Comparator<? super K> cmp = this.m.comparator;
            do {
                n = hiNode(cmp);
                if (n == null || !inBounds(n.key, cmp)) {
                    return null;
                }
                v = n.val;
            } while (v == null);
            return new AbstractMap.SimpleImmutableEntry(n.key, v);
        }

        Map.Entry<K, V> removeLowest() {
            K k;
            V v;
            Comparator<? super K> cmp = this.m.comparator;
            do {
                Node<K, V> n = loNode(cmp);
                if (n == null) {
                    return null;
                }
                k = n.key;
                if (!inBounds(k, cmp)) {
                    return null;
                }
                v = this.m.doRemove(k, null);
            } while (v == null);
            return new AbstractMap.SimpleImmutableEntry(k, v);
        }

        Map.Entry<K, V> removeHighest() {
            K k;
            V v;
            Comparator<? super K> cmp = this.m.comparator;
            do {
                Node<K, V> n = hiNode(cmp);
                if (n == null) {
                    return null;
                }
                k = n.key;
                if (!inBounds(k, cmp)) {
                    return null;
                }
                v = this.m.doRemove(k, null);
            } while (v == null);
            return new AbstractMap.SimpleImmutableEntry(k, v);
        }

        Map.Entry<K, V> getNearEntry(K key, int rel) {
            Comparator<? super K> cmp = this.m.comparator;
            if (this.isDescending) {
                if ((rel & 2) == 0) {
                    rel |= 2;
                } else {
                    rel &= -3;
                }
            }
            if (tooLow(key, cmp)) {
                if ((rel & 2) != 0) {
                    return null;
                }
                return lowestEntry();
            }
            if (tooHigh(key, cmp)) {
                if ((rel & 2) != 0) {
                    return highestEntry();
                }
                return null;
            }
            AbstractMap.SimpleImmutableEntry<K, V> e = this.m.findNearEntry(key, rel, cmp);
            if (e == null || !inBounds(e.getKey(), cmp)) {
                return null;
            }
            return e;
        }

        K getNearKey(K key, int rel) {
            Node<K, V> n;
            Node<K, V> n2;
            Comparator<? super K> cmp = this.m.comparator;
            if (this.isDescending) {
                if ((rel & 2) == 0) {
                    rel |= 2;
                } else {
                    rel &= -3;
                }
            }
            if (tooLow(key, cmp)) {
                if ((rel & 2) == 0) {
                    Node<K, V> n3 = loNode(cmp);
                    if (isBeforeEnd(n3, cmp)) {
                        return n3.key;
                    }
                }
                return null;
            }
            if (tooHigh(key, cmp)) {
                if ((rel & 2) != 0 && (n2 = hiNode(cmp)) != null) {
                    K last = n2.key;
                    if (inBounds(last, cmp)) {
                        return last;
                    }
                }
                return null;
            }
            do {
                n = this.m.findNear(key, rel, cmp);
                if (n == null || !inBounds(n.key, cmp)) {
                    return null;
                }
            } while (n.val == null);
            return n.key;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            if (key != null) {
                return inBounds(key, this.m.comparator) && this.m.containsKey(key);
            }
            throw new NullPointerException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object key) {
            if (key == null) {
                throw new NullPointerException();
            }
            if (inBounds(key, this.m.comparator)) {
                return this.m.get(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K key, V value) {
            checkKeyBounds(key, this.m.comparator);
            return this.m.put(key, value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object key) {
            if (inBounds(key, this.m.comparator)) {
                return this.m.remove(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            Comparator<? super K> cmp = this.m.comparator;
            long count = 0;
            for (Node<K, V> n = loNode(cmp); isBeforeEnd(n, cmp); n = n.next) {
                if (n.val != null) {
                    count++;
                }
            }
            if (count >= ZipUtils.UPPER_UNIXTIME_BOUND) {
                return Integer.MAX_VALUE;
            }
            return (int) count;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            Comparator<? super K> cmp = this.m.comparator;
            return !isBeforeEnd(loNode(cmp), cmp);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object value) {
            if (value == null) {
                throw new NullPointerException();
            }
            Comparator<? super K> cmp = this.m.comparator;
            for (Node<K, V> n = loNode(cmp); isBeforeEnd(n, cmp); n = n.next) {
                V v = n.val;
                if (v != null && value.equals(v)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            Comparator<? super K> cmp = this.m.comparator;
            for (Node<K, V> n = loNode(cmp); isBeforeEnd(n, cmp); n = n.next) {
                if (n.val != null) {
                    this.m.remove(n.key);
                }
            }
        }

        @Override // java.util.Map
        public V putIfAbsent(K key, V value) {
            checkKeyBounds(key, this.m.comparator);
            return this.m.putIfAbsent(key, value);
        }

        @Override // java.util.Map
        public boolean remove(Object key, Object value) {
            return inBounds(key, this.m.comparator) && this.m.remove(key, value);
        }

        @Override // java.util.Map
        public boolean replace(K key, V oldValue, V newValue) {
            checkKeyBounds(key, this.m.comparator);
            return this.m.replace(key, oldValue, newValue);
        }

        @Override // java.util.Map
        public V replace(K key, V value) {
            checkKeyBounds(key, this.m.comparator);
            return this.m.replace(key, value);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            Comparator<? super K> cmp = this.m.comparator();
            if (this.isDescending) {
                return Collections.reverseOrder(cmp);
            }
            return cmp;
        }

        SubMap<K, V> newSubMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
            Comparator<? super K> cmp = this.m.comparator;
            if (this.isDescending) {
                fromKey = toKey;
                toKey = fromKey;
                fromInclusive = toInclusive;
                toInclusive = fromInclusive;
            }
            K tk = this.lo;
            if (tk != null) {
                if (fromKey == null) {
                    fromKey = this.lo;
                    fromInclusive = this.loInclusive;
                } else {
                    int c = ConcurrentSkipListMap.cpr(cmp, fromKey, this.lo);
                    if (c < 0 || (c == 0 && !this.loInclusive && fromInclusive)) {
                        throw new IllegalArgumentException("key out of range");
                    }
                }
            }
            if (this.hi != null) {
                if (toKey == null) {
                    toKey = this.hi;
                    toInclusive = this.hiInclusive;
                } else {
                    int c2 = ConcurrentSkipListMap.cpr(cmp, toKey, this.hi);
                    if (c2 > 0 || (c2 == 0 && !this.hiInclusive && toInclusive)) {
                        throw new IllegalArgumentException("key out of range");
                    }
                }
            }
            return new SubMap<>(this.m, fromKey, fromInclusive, toKey, toInclusive, this.isDescending);
        }

        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public SubMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
            if (fromKey == null || toKey == null) {
                throw new NullPointerException();
            }
            return newSubMap(fromKey, fromInclusive, toKey, toInclusive);
        }

        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public SubMap<K, V> headMap(K toKey, boolean inclusive) {
            if (toKey == null) {
                throw new NullPointerException();
            }
            return newSubMap(null, false, toKey, inclusive);
        }

        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public SubMap<K, V> tailMap(K fromKey, boolean inclusive) {
            if (fromKey == null) {
                throw new NullPointerException();
            }
            return newSubMap(fromKey, inclusive, null, false);
        }

        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public SubMap<K, V> subMap(K fromKey, K toKey) {
            return subMap((boolean) fromKey, true, (boolean) toKey, false);
        }

        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public SubMap<K, V> headMap(K toKey) {
            return headMap((SubMap<K, V>) toKey, false);
        }

        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public SubMap<K, V> tailMap(K fromKey) {
            return tailMap((SubMap<K, V>) fromKey, true);
        }

        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public SubMap<K, V> descendingMap() {
            return new SubMap<>(this.m, this.lo, this.loInclusive, this.hi, this.hiInclusive, !this.isDescending);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> ceilingEntry(K key) {
            return getNearEntry(key, 1);
        }

        @Override // java.util.NavigableMap
        public K ceilingKey(K key) {
            return getNearKey(key, 1);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lowerEntry(K key) {
            return getNearEntry(key, 2);
        }

        @Override // java.util.NavigableMap
        public K lowerKey(K key) {
            return getNearKey(key, 2);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> floorEntry(K key) {
            return getNearEntry(key, 3);
        }

        @Override // java.util.NavigableMap
        public K floorKey(K key) {
            return getNearKey(key, 3);
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> higherEntry(K key) {
            return getNearEntry(key, 0);
        }

        @Override // java.util.NavigableMap
        public K higherKey(K key) {
            return getNearKey(key, 0);
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return this.isDescending ? highestKey() : lowestKey();
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            return this.isDescending ? lowestKey() : highestKey();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> firstEntry() {
            return this.isDescending ? highestEntry() : lowestEntry();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> lastEntry() {
            return this.isDescending ? lowestEntry() : highestEntry();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> pollFirstEntry() {
            return this.isDescending ? removeHighest() : removeLowest();
        }

        @Override // java.util.NavigableMap
        public Map.Entry<K, V> pollLastEntry() {
            return this.isDescending ? removeLowest() : removeHighest();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public NavigableSet<K> keySet() {
            KeySet<K, V> ks = this.keySetView;
            if (ks != null) {
                return ks;
            }
            KeySet<K, V> keySet = new KeySet<>(this);
            this.keySetView = keySet;
            return keySet;
        }

        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public NavigableSet<K> navigableKeySet() {
            KeySet<K, V> ks = this.keySetView;
            if (ks != null) {
                return ks;
            }
            KeySet<K, V> keySet = new KeySet<>(this);
            this.keySetView = keySet;
            return keySet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            Values<K, V> vs = this.valuesView;
            if (vs != null) {
                return vs;
            }
            Values<K, V> values = new Values<>(this);
            this.valuesView = values;
            return values;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            EntrySet<K, V> es = this.entrySetView;
            if (es != null) {
                return es;
            }
            EntrySet<K, V> entrySet = new EntrySet<>(this);
            this.entrySetView = entrySet;
            return entrySet;
        }

        @Override // java.util.concurrent.ConcurrentNavigableMap, java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public abstract class SubMapIter<T> implements Iterator<T>, Spliterator<T> {
            Node<K, V> lastReturned;
            Node<K, V> next;
            V nextValue;

            SubMapIter() {
                V x;
                VarHandle.acquireFence();
                Comparator<? super K> cmp = SubMap.this.m.comparator;
                do {
                    this.next = SubMap.this.isDescending ? SubMap.this.hiNode(cmp) : SubMap.this.loNode(cmp);
                    if (this.next != null) {
                        x = this.next.val;
                    } else {
                        return;
                    }
                } while (x == null);
                if (!SubMap.this.inBounds(this.next.key, cmp)) {
                    this.next = null;
                } else {
                    this.nextValue = x;
                }
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.next != null;
            }

            final void advance() {
                if (this.next == null) {
                    throw new NoSuchElementException();
                }
                this.lastReturned = this.next;
                if (SubMap.this.isDescending) {
                    descend();
                } else {
                    ascend();
                }
            }

            private void ascend() {
                V x;
                Comparator<? super K> cmp = SubMap.this.m.comparator;
                do {
                    this.next = this.next.next;
                    if (this.next != null) {
                        x = this.next.val;
                    } else {
                        return;
                    }
                } while (x == null);
                if (SubMap.this.tooHigh(this.next.key, cmp)) {
                    this.next = null;
                } else {
                    this.nextValue = x;
                }
            }

            private void descend() {
                V x;
                Comparator<? super K> cmp = SubMap.this.m.comparator;
                do {
                    this.next = SubMap.this.m.findNear(this.lastReturned.key, 2, cmp);
                    if (this.next != null) {
                        x = this.next.val;
                    } else {
                        return;
                    }
                } while (x == null);
                if (SubMap.this.tooLow(this.next.key, cmp)) {
                    this.next = null;
                } else {
                    this.nextValue = x;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                Node<K, V> l = this.lastReturned;
                if (l == null) {
                    throw new IllegalStateException();
                }
                SubMap.this.m.remove(l.key);
                this.lastReturned = null;
            }

            @Override // java.util.Spliterator
            public Spliterator<T> trySplit() {
                return null;
            }

            @Override // java.util.Spliterator
            public boolean tryAdvance(Consumer<? super T> consumer) {
                if (hasNext()) {
                    consumer.accept(next());
                    return true;
                }
                return false;
            }

            @Override // java.util.Iterator
            public void forEachRemaining(Consumer<? super T> consumer) {
                while (hasNext()) {
                    consumer.accept(next());
                }
            }

            @Override // java.util.Spliterator
            public long estimateSize() {
                return Long.MAX_VALUE;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        final class SubMapValueIterator extends SubMap<K, V>.SubMapIter<V> {
            SubMapValueIterator() {
                super();
            }

            @Override // java.util.Iterator
            public V next() {
                V v = this.nextValue;
                advance();
                return v;
            }

            @Override // java.util.Spliterator
            public int characteristics() {
                return 0;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        final class SubMapKeyIterator extends SubMap<K, V>.SubMapIter<K> {
            public SubMapKeyIterator() {
                super();
            }

            @Override // java.util.Iterator
            public K next() {
                Node<K, V> n = this.next;
                advance();
                return n.key;
            }

            @Override // java.util.Spliterator
            public int characteristics() {
                return 21;
            }

            @Override // java.util.Spliterator
            public final Comparator<? super K> getComparator() {
                return SubMap.this.comparator();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        final class SubMapEntryIterator extends SubMap<K, V>.SubMapIter<Map.Entry<K, V>> {
            SubMapEntryIterator() {
                super();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                Node<K, V> n = this.next;
                V v = this.nextValue;
                advance();
                return new AbstractMap.SimpleImmutableEntry(n.key, v);
            }

            @Override // java.util.Spliterator
            public int characteristics() {
                return 1;
            }
        }
    }

    @Override // java.util.Map
    public void forEach(BiConsumer<? super K, ? super V> biConsumer) {
        if (biConsumer == null) {
            throw new NullPointerException();
        }
        Node<K, V> baseHead = baseHead();
        Node<K, V> node = baseHead;
        if (baseHead == null) {
            return;
        }
        while (true) {
            Node<K, V> node2 = node.next;
            if (node2 != null) {
                V v = node2.val;
                if (v != null) {
                    biConsumer.accept(node2.key, v);
                }
                node = node2;
            } else {
                return;
            }
        }
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction) {
        Object obj;
        V apply;
        if (biFunction == null) {
            throw new NullPointerException();
        }
        Node<K, V> baseHead = baseHead();
        Node<K, V> node = baseHead;
        if (baseHead == null) {
            return;
        }
        while (true) {
            Node<K, V> node2 = node.next;
            if (node2 == null) {
                return;
            }
            do {
                obj = node2.val;
                if (obj == null) {
                    break;
                }
                apply = biFunction.apply(node2.key, obj);
                if (apply == null) {
                    throw new NullPointerException();
                }
                node = node2;
            } while (!(boolean) VAL.compareAndSet(node2, obj, apply));
            node = node2;
        }
    }

    boolean removeEntryIf(Predicate<? super Map.Entry<K, V>> function) {
        if (function == null) {
            throw new NullPointerException();
        }
        boolean removed = false;
        Node<K, V> baseHead = baseHead();
        Node<K, V> b = baseHead;
        if (baseHead != null) {
            while (true) {
                Node<K, V> n = b.next;
                if (n == null) {
                    break;
                }
                V v = n.val;
                if (v != null) {
                    K k = n.key;
                    Map.Entry<K, V> e = new AbstractMap.SimpleImmutableEntry<>(k, v);
                    if (function.test(e) && remove(k, v)) {
                        removed = true;
                    }
                }
                b = n;
            }
        }
        return removed;
    }

    boolean removeValueIf(Predicate<? super V> predicate) {
        if (predicate == null) {
            throw new NullPointerException();
        }
        boolean z = false;
        Node<K, V> baseHead = baseHead();
        Node<K, V> node = baseHead;
        if (baseHead != null) {
            while (true) {
                Node<K, V> node2 = node.next;
                if (node2 == null) {
                    break;
                }
                V v = node2.val;
                if (v != null && predicate.test(v) && remove(node2.key, v)) {
                    z = true;
                }
                node = node2;
            }
        }
        return z;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class CSLMSpliterator<K, V> {
        final Comparator<? super K> comparator;
        Node<K, V> current;
        long est;
        final K fence;
        Index<K, V> row;

        CSLMSpliterator(Comparator<? super K> comparator, Index<K, V> row, Node<K, V> origin, K fence, long est) {
            this.comparator = comparator;
            this.row = row;
            this.current = origin;
            this.fence = fence;
            this.est = est;
        }

        public final long estimateSize() {
            return this.est;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class KeySpliterator<K, V> extends CSLMSpliterator<K, V> implements Spliterator<K> {
        KeySpliterator(Comparator<? super K> comparator, Index<K, V> row, Node<K, V> origin, K fence, long est) {
            super(comparator, row, origin, fence, est);
        }

        @Override // java.util.Spliterator
        public KeySpliterator<K, V> trySplit() {
            K ek;
            Node<K, V> b;
            Node<K, V> n;
            K sk;
            Comparator<? super K> cmp = this.comparator;
            K f = this.fence;
            Node<K, V> e = this.current;
            if (e != null && (ek = e.key) != null) {
                Index<K, V> q = this.row;
                while (q != null) {
                    Index<K, V> s = q.right;
                    if (s != null && (b = s.node) != null && (n = b.next) != null && n.val != null && (sk = n.key) != null && ConcurrentSkipListMap.cpr(cmp, sk, ek) > 0 && (f == null || ConcurrentSkipListMap.cpr(cmp, sk, f) < 0)) {
                        this.current = n;
                        Index<K, V> r = q.down;
                        this.row = s.right != null ? s : s.down;
                        this.est -= this.est >>> 2;
                        return new KeySpliterator<>(cmp, r, e, sk, this.est);
                    }
                    Index<K, V> index = q.down;
                    this.row = index;
                    q = index;
                }
                return null;
            }
            return null;
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super K> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            Comparator<? super K> comparator = this.comparator;
            K k = this.fence;
            this.current = null;
            for (Node<K, V> node = this.current; node != null; node = node.next) {
                K k2 = node.key;
                if (k2 == null || k == null || ConcurrentSkipListMap.cpr(comparator, k, k2) > 0) {
                    if (node.val != null) {
                        consumer.accept(k2);
                    }
                } else {
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        
            r5.current = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
        
            return false;
         */
        @Override // java.util.Spliterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean tryAdvance(java.util.function.Consumer<? super K> r6) {
            /*
                r5 = this;
                if (r6 == 0) goto L2d
                java.util.Comparator<? super K> r0 = r5.comparator
                K r1 = r5.fence
                java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r2 = r5.current
            L8:
                if (r2 == 0) goto L29
                K r3 = r2.key
                r4 = r3
                if (r3 == 0) goto L19
                if (r1 == 0) goto L19
                int r3 = java.util.concurrent.ConcurrentSkipListMap.cpr(r0, r1, r4)
                if (r3 > 0) goto L19
                r2 = 0
                goto L29
            L19:
                V r3 = r2.val
                if (r3 == 0) goto L26
                java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r3 = r2.next
                r5.current = r3
                r6.accept(r4)
                r3 = 1
                return r3
            L26:
                java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r2 = r2.next
                goto L8
            L29:
                r5.current = r2
                r3 = 0
                return r3
            L2d:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentSkipListMap.KeySpliterator.tryAdvance(java.util.function.Consumer):boolean");
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 4373;
        }

        @Override // java.util.Spliterator
        public final Comparator<? super K> getComparator() {
            return this.comparator;
        }
    }

    public final KeySpliterator<K, V> keySpliterator() {
        Node<K, V> n;
        long est;
        VarHandle.acquireFence();
        Index<K, V> h = this.head;
        if (h == null) {
            n = null;
            est = 0;
        } else {
            n = h.node;
            est = getAdderCount();
        }
        return new KeySpliterator<>(this.comparator, h, n, null, est);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class ValueSpliterator<K, V> extends CSLMSpliterator<K, V> implements Spliterator<V> {
        ValueSpliterator(Comparator<? super K> comparator, Index<K, V> row, Node<K, V> origin, K fence, long est) {
            super(comparator, row, origin, fence, est);
        }

        @Override // java.util.Spliterator
        public ValueSpliterator<K, V> trySplit() {
            K ek;
            Node<K, V> b;
            Node<K, V> n;
            K sk;
            Comparator<? super K> cmp = this.comparator;
            K f = this.fence;
            Node<K, V> e = this.current;
            if (e != null && (ek = e.key) != null) {
                Index<K, V> q = this.row;
                while (q != null) {
                    Index<K, V> s = q.right;
                    if (s != null && (b = s.node) != null && (n = b.next) != null && n.val != null && (sk = n.key) != null && ConcurrentSkipListMap.cpr(cmp, sk, ek) > 0 && (f == null || ConcurrentSkipListMap.cpr(cmp, sk, f) < 0)) {
                        this.current = n;
                        Index<K, V> r = q.down;
                        this.row = s.right != null ? s : s.down;
                        this.est -= this.est >>> 2;
                        return new ValueSpliterator<>(cmp, r, e, sk, this.est);
                    }
                    Index<K, V> index = q.down;
                    this.row = index;
                    q = index;
                }
                return null;
            }
            return null;
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super V> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            Comparator<? super K> comparator = this.comparator;
            K k = this.fence;
            this.current = null;
            for (Node<K, V> node = this.current; node != null; node = node.next) {
                K k2 = node.key;
                if (k2 == null || k == null || ConcurrentSkipListMap.cpr(comparator, k, k2) > 0) {
                    V v = node.val;
                    if (v != null) {
                        consumer.accept(v);
                    }
                } else {
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
        
            r6.current = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
        
            return false;
         */
        @Override // java.util.Spliterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean tryAdvance(java.util.function.Consumer<? super V> r7) {
            /*
                r6 = this;
                if (r7 == 0) goto L2e
                java.util.Comparator<? super K> r0 = r6.comparator
                K r1 = r6.fence
                java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r2 = r6.current
            L8:
                if (r2 == 0) goto L2a
                K r3 = r2.key
                r4 = r3
                if (r3 == 0) goto L19
                if (r1 == 0) goto L19
                int r3 = java.util.concurrent.ConcurrentSkipListMap.cpr(r0, r1, r4)
                if (r3 > 0) goto L19
                r2 = 0
                goto L2a
            L19:
                V r3 = r2.val
                r5 = r3
                if (r3 == 0) goto L27
                java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r3 = r2.next
                r6.current = r3
                r7.accept(r5)
                r3 = 1
                return r3
            L27:
                java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r2 = r2.next
                goto L8
            L2a:
                r6.current = r2
                r3 = 0
                return r3
            L2e:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentSkipListMap.ValueSpliterator.tryAdvance(java.util.function.Consumer):boolean");
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 4368;
        }
    }

    final ValueSpliterator<K, V> valueSpliterator() {
        Node<K, V> n;
        long est;
        VarHandle.acquireFence();
        Index<K, V> h = this.head;
        if (h == null) {
            n = null;
            est = 0;
        } else {
            n = h.node;
            est = getAdderCount();
        }
        return new ValueSpliterator<>(this.comparator, h, n, null, est);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class EntrySpliterator<K, V> extends CSLMSpliterator<K, V> implements Spliterator<Map.Entry<K, V>> {
        EntrySpliterator(Comparator<? super K> comparator, Index<K, V> row, Node<K, V> origin, K fence, long est) {
            super(comparator, row, origin, fence, est);
        }

        @Override // java.util.Spliterator
        public EntrySpliterator<K, V> trySplit() {
            K ek;
            Node<K, V> b;
            Node<K, V> n;
            K sk;
            Comparator<? super K> cmp = this.comparator;
            K f = this.fence;
            Node<K, V> e = this.current;
            if (e != null && (ek = e.key) != null) {
                Index<K, V> q = this.row;
                while (q != null) {
                    Index<K, V> s = q.right;
                    if (s != null && (b = s.node) != null && (n = b.next) != null && n.val != null && (sk = n.key) != null && ConcurrentSkipListMap.cpr(cmp, sk, ek) > 0 && (f == null || ConcurrentSkipListMap.cpr(cmp, sk, f) < 0)) {
                        this.current = n;
                        Index<K, V> r = q.down;
                        this.row = s.right != null ? s : s.down;
                        this.est -= this.est >>> 2;
                        return new EntrySpliterator<>(cmp, r, e, sk, this.est);
                    }
                    Index<K, V> index = q.down;
                    this.row = index;
                    q = index;
                }
                return null;
            }
            return null;
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super Map.Entry<K, V>> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            Comparator<? super K> cmp = this.comparator;
            K f = this.fence;
            this.current = null;
            for (Node<K, V> e = this.current; e != null; e = e.next) {
                K k = e.key;
                if (k == null || f == null || ConcurrentSkipListMap.cpr(cmp, f, k) > 0) {
                    V v = e.val;
                    if (v != null) {
                        action.accept(new AbstractMap.SimpleImmutableEntry(k, v));
                    }
                } else {
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
        
            r6.current = r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0032, code lost:
        
            return false;
         */
        @Override // java.util.Spliterator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean tryAdvance(java.util.function.Consumer<? super java.util.Map.Entry<K, V>> r7) {
            /*
                r6 = this;
                if (r7 == 0) goto L33
                java.util.Comparator<? super K> r0 = r6.comparator
                K r1 = r6.fence
                java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r2 = r6.current
            L8:
                if (r2 == 0) goto L2f
                K r3 = r2.key
                r4 = r3
                if (r3 == 0) goto L19
                if (r1 == 0) goto L19
                int r3 = java.util.concurrent.ConcurrentSkipListMap.cpr(r0, r1, r4)
                if (r3 > 0) goto L19
                r2 = 0
                goto L2f
            L19:
                V r3 = r2.val
                r5 = r3
                if (r3 == 0) goto L2c
                java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r3 = r2.next
                r6.current = r3
                java.util.AbstractMap$SimpleImmutableEntry r3 = new java.util.AbstractMap$SimpleImmutableEntry
                r3.<init>(r4, r5)
                r7.accept(r3)
                r3 = 1
                return r3
            L2c:
                java.util.concurrent.ConcurrentSkipListMap$Node<K, V> r2 = r2.next
                goto L8
            L2f:
                r6.current = r2
                r3 = 0
                return r3
            L33:
                java.lang.NullPointerException r0 = new java.lang.NullPointerException
                r0.<init>()
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.concurrent.ConcurrentSkipListMap.EntrySpliterator.tryAdvance(java.util.function.Consumer):boolean");
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return 4373;
        }

        @Override // java.util.Spliterator
        public final Comparator<Map.Entry<K, V>> getComparator() {
            if (this.comparator != null) {
                return Map.Entry.comparingByKey(this.comparator);
            }
            return new ConcurrentSkipListMap$EntrySpliterator$$ExternalSyntheticLambda0();
        }

        public static /* synthetic */ int lambda$getComparator$d5a01062$1(Map.Entry e1, Map.Entry e2) {
            Comparable<? super K> k1 = (Comparable) e1.getKey();
            return k1.compareTo(e2.getKey());
        }
    }

    final EntrySpliterator<K, V> entrySpliterator() {
        Node<K, V> n;
        long est;
        VarHandle.acquireFence();
        Index<K, V> h = this.head;
        if (h == null) {
            n = null;
            est = 0;
        } else {
            n = h.node;
            est = getAdderCount();
        }
        return new EntrySpliterator<>(this.comparator, h, n, null, est);
    }

    static {
        try {
            MethodHandles.Lookup l = MethodHandles.lookup();
            HEAD = l.findVarHandle(ConcurrentSkipListMap.class, "head", Index.class);
            ADDER = l.findVarHandle(ConcurrentSkipListMap.class, "adder", LongAdder.class);
            NEXT = l.findVarHandle(Node.class, "next", Node.class);
            VAL = l.findVarHandle(Node.class, "val", Object.class);
            RIGHT = l.findVarHandle(Index.class, "right", Index.class);
        } catch (ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
