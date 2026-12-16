package java.util;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import jdk.internal.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class HashMap<K, V> extends AbstractMap<K, V> implements Map<K, V>, Cloneable, Serializable {
    static final int DEFAULT_INITIAL_CAPACITY = 16;
    static final float DEFAULT_LOAD_FACTOR = 0.75f;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MIN_TREEIFY_CAPACITY = 64;
    static final int TREEIFY_THRESHOLD = 8;
    static final int UNTREEIFY_THRESHOLD = 6;
    private static final long serialVersionUID = 362498820763181265L;
    transient Set<Map.Entry<K, V>> entrySet;
    final float loadFactor;
    transient int modCount;
    transient int size;
    transient Node<K, V>[] table;
    int threshold;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Node<K, V> implements Map.Entry<K, V> {
        final int hash;
        final K key;
        Node<K, V> next;
        V value;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }

        @Override // java.util.Map.Entry
        public final K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public final V getValue() {
            return this.value;
        }

        public final String toString() {
            return ((Object) this.key) + "=" + ((Object) this.value);
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return Objects.hashCode(this.key) ^ Objects.hashCode(this.value);
        }

        @Override // java.util.Map.Entry
        public final V setValue(V newValue) {
            V oldValue = this.value;
            this.value = newValue;
            return oldValue;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (o instanceof Map.Entry) {
                Map.Entry<?, ?> e = (Map.Entry) o;
                if (Objects.equals(this.key, e.getKey()) && Objects.equals(this.value, e.getValue())) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int hash(Object key) {
        if (key == null) {
            return 0;
        }
        int h = key.hashCode();
        return h ^ (h >>> 16);
    }

    static Class<?> comparableClassFor(Object x) {
        Type[] as;
        if (x instanceof Comparable) {
            Class<?> c = x.getClass();
            if (c == String.class) {
                return c;
            }
            Type[] ts = c.getGenericInterfaces();
            if (ts != null) {
                for (Type t : ts) {
                    if (t instanceof ParameterizedType) {
                        ParameterizedType p = (ParameterizedType) t;
                        if (p.getRawType() == Comparable.class && (as = p.getActualTypeArguments()) != null && as.length == 1 && as[0] == c) {
                            return c;
                        }
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    static int compareComparables(Class<?> kc, Object k, Object x) {
        if (x == null || x.getClass() != kc) {
            return 0;
        }
        return ((Comparable) k).compareTo(x);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final int tableSizeFor(int cap) {
        int n = (-1) >>> Integer.numberOfLeadingZeros(cap - 1);
        if (n < 0) {
            return 1;
        }
        return n >= MAXIMUM_CAPACITY ? MAXIMUM_CAPACITY : n + 1;
    }

    public HashMap(int initialCapacity, float loadFactor) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Illegal initial capacity: " + initialCapacity);
        }
        initialCapacity = initialCapacity > MAXIMUM_CAPACITY ? MAXIMUM_CAPACITY : initialCapacity;
        if (loadFactor <= 0.0f || Float.isNaN(loadFactor)) {
            throw new IllegalArgumentException("Illegal load factor: " + loadFactor);
        }
        this.loadFactor = loadFactor;
        this.threshold = tableSizeFor(initialCapacity);
    }

    public HashMap(int initialCapacity) {
        this(initialCapacity, DEFAULT_LOAD_FACTOR);
    }

    public HashMap() {
        this.loadFactor = DEFAULT_LOAD_FACTOR;
    }

    public HashMap(Map<? extends K, ? extends V> m) {
        this.loadFactor = DEFAULT_LOAD_FACTOR;
        putMapEntries(m, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void putMapEntries(Map<? extends K, ? extends V> m, boolean evict) {
        int s = m.size();
        if (s > 0) {
            Node<K, V>[] nodeArr = this.table;
            int i = MAXIMUM_CAPACITY;
            if (nodeArr == null) {
                double dt = Math.ceil(s / this.loadFactor);
                if (dt < 1.073741824E9d) {
                    i = (int) dt;
                }
                int t = i;
                if (t > this.threshold) {
                    this.threshold = tableSizeFor(t);
                }
            } else {
                while (s > this.threshold && this.table.length < MAXIMUM_CAPACITY) {
                    resize();
                }
            }
            for (Map.Entry<? extends K, ? extends V> e : m.entrySet()) {
                K key = e.getKey();
                V value = e.getValue();
                putVal(hash(key), key, value, false, evict);
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this.size == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        Node<K, V> e = getNode(key);
        if (e == null) {
            return null;
        }
        return e.value;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Node<K, V> getNode(Object key) {
        int n;
        Node<K, V> node;
        K k;
        K k2;
        Node<K, V>[] tab = this.table;
        if (tab != null && (n = tab.length) > 0) {
            int hash = hash(key);
            Node<K, V> first = tab[(n - 1) & hash];
            if (first != null) {
                if (first.hash == hash && ((k2 = first.key) == key || (key != null && key.equals(k2)))) {
                    return first;
                }
                Node<K, V> node2 = first.next;
                Node<K, V> e = node2;
                if (node2 != null) {
                    if (first instanceof TreeNode) {
                        return ((TreeNode) first).getTreeNode(hash, key);
                    }
                    do {
                        if (e.hash == hash && ((k = e.key) == key || (key != null && key.equals(k)))) {
                            return e;
                        }
                        node = e.next;
                        e = node;
                    } while (node != null);
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return getNode(key) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        return putVal(hash(key), key, value, false, true);
    }

    final V putVal(int hash, K key, V value, boolean onlyIfAbsent, boolean evict) {
        Node<K, V>[] tab;
        int n;
        Node<K, V> e;
        Node<K, V> e2;
        K k;
        K k2;
        int n2;
        Node<K, V>[] tab2 = this.table;
        if (tab2 == null || (n2 = tab2.length) == 0) {
            Node<K, V>[] tab3 = resize();
            tab = tab3;
            n = tab3.length;
        } else {
            tab = tab2;
            n = n2;
        }
        int i = (n - 1) & hash;
        Node<K, V> node = tab[i];
        Node<K, V> p = node;
        if (node == null) {
            tab[i] = newNode(hash, key, value, null);
        } else {
            if (p.hash == hash && ((k2 = p.key) == key || (key != null && key.equals(k2)))) {
                e2 = p;
            } else if (p instanceof TreeNode) {
                e2 = ((TreeNode) p).putTreeVal(this, tab, hash, key, value);
            } else {
                int binCount = 0;
                while (true) {
                    e = p.next;
                    if (e == null) {
                        p.next = newNode(hash, key, value, null);
                        if (binCount >= 7) {
                            treeifyBin(tab, hash);
                        }
                    } else {
                        if (e.hash == hash && ((k = e.key) == key || (key != null && key.equals(k)))) {
                            break;
                        }
                        p = e;
                        binCount++;
                    }
                }
                e2 = e;
            }
            if (e2 != null) {
                V oldValue = e2.value;
                if (!onlyIfAbsent || oldValue == null) {
                    e2.value = value;
                }
                afterNodeAccess(e2);
                return oldValue;
            }
        }
        this.modCount++;
        int i2 = this.size + 1;
        this.size = i2;
        if (i2 > this.threshold) {
            resize();
        }
        afterNodeInsertion(evict);
        return null;
    }

    final Node<K, V>[] resize() {
        int newCap;
        Node<K, V> next;
        Node<K, V>[] oldTab = this.table;
        int oldCap = oldTab == null ? 0 : oldTab.length;
        int oldThr = this.threshold;
        int newThr = 0;
        int i = Integer.MAX_VALUE;
        if (oldCap > 0) {
            if (oldCap >= MAXIMUM_CAPACITY) {
                this.threshold = Integer.MAX_VALUE;
                return oldTab;
            }
            int i2 = oldCap << 1;
            newCap = i2;
            if (i2 < MAXIMUM_CAPACITY && oldCap >= 16) {
                newThr = oldThr << 1;
            }
        } else if (oldThr > 0) {
            newCap = oldThr;
        } else {
            newCap = 16;
            newThr = 12;
        }
        if (newThr == 0) {
            float ft = newCap * this.loadFactor;
            if (newCap < MAXIMUM_CAPACITY && ft < 1.07374182E9f) {
                i = (int) ft;
            }
            newThr = i;
        }
        this.threshold = newThr;
        Node<K, V>[] newTab = new Node[newCap];
        this.table = newTab;
        if (oldTab != null) {
            for (int j = 0; j < oldCap; j++) {
                Node<K, V> node = oldTab[j];
                Node<K, V> e = node;
                if (node != null) {
                    oldTab[j] = null;
                    if (e.next == null) {
                        newTab[e.hash & (newCap - 1)] = e;
                    } else if (e instanceof TreeNode) {
                        ((TreeNode) e).split(this, newTab, j, oldCap);
                    } else {
                        Node<K, V> loHead = null;
                        Node<K, V> loTail = null;
                        Node<K, V> hiHead = null;
                        Node<K, V> hiTail = null;
                        do {
                            next = e.next;
                            if ((e.hash & oldCap) == 0) {
                                if (loTail == null) {
                                    loHead = e;
                                } else {
                                    loTail.next = e;
                                }
                                loTail = e;
                            } else {
                                if (hiTail == null) {
                                    hiHead = e;
                                } else {
                                    hiTail.next = e;
                                }
                                hiTail = e;
                            }
                            e = next;
                        } while (next != null);
                        if (loTail != null) {
                            loTail.next = null;
                            newTab[j] = loHead;
                        }
                        if (hiTail != null) {
                            hiTail.next = null;
                            newTab[j + oldCap] = hiHead;
                        }
                    }
                }
            }
        }
        return newTab;
    }

    final void treeifyBin(Node<K, V>[] tab, int hash) {
        int n;
        Node<K, V> node;
        if (tab == null || (n = tab.length) < 64) {
            resize();
            return;
        }
        int index = (n - 1) & hash;
        Node<K, V> node2 = tab[index];
        Node<K, V> e = node2;
        if (node2 != null) {
            TreeNode<K, V> hd = null;
            TreeNode<K, V> tl = null;
            do {
                TreeNode<K, V> p = replacementTreeNode(e, null);
                if (tl == null) {
                    hd = p;
                } else {
                    p.prev = tl;
                    tl.next = p;
                }
                tl = p;
                node = e.next;
                e = node;
            } while (node != null);
            tab[index] = hd;
            if (hd != null) {
                hd.treeify(tab);
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> m) {
        putMapEntries(m, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        Node<K, V> e = removeNode(hash(key), key, null, false, true);
        if (e == null) {
            return null;
        }
        return e.value;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Node<K, V> removeNode(int hash, Object key, Object value, boolean matchValue, boolean movable) {
        int n;
        Node<K, V> node;
        K k;
        V v;
        K k2;
        Node<K, V>[] tab = this.table;
        if (tab == null || (n = tab.length) <= 0) {
            return null;
        }
        int index = (n - 1) & hash;
        Node<K, V> node2 = tab[index];
        Node<K, V> p = node2;
        if (node2 != null) {
            Node<K, V> node3 = null;
            if (p.hash == hash && ((k2 = p.key) == key || (key != null && key.equals(k2)))) {
                node3 = p;
            } else {
                Node<K, V> node4 = p.next;
                Node<K, V> e = node4;
                if (node4 != null) {
                    if (p instanceof TreeNode) {
                        node3 = ((TreeNode) p).getTreeNode(hash, key);
                    }
                    do {
                        if (e.hash == hash && ((k = e.key) == key || (key != null && key.equals(k)))) {
                            node3 = e;
                            break;
                        }
                        p = e;
                        node = e.next;
                        e = node;
                    } while (node != null);
                }
            }
            if (node3 != null) {
                if (!matchValue || (v = node3.value) == value || (value != null && value.equals(v))) {
                    if (node3 instanceof TreeNode) {
                        ((TreeNode) node3).removeTreeNode(this, tab, movable);
                    } else if (node3 == p) {
                        tab[index] = node3.next;
                    } else {
                        p.next = node3.next;
                    }
                    this.modCount++;
                    this.size--;
                    afterNodeRemoval(node3);
                    return node3;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.modCount++;
        Node<K, V>[] tab = this.table;
        if (tab != null && this.size > 0) {
            this.size = 0;
            for (int i = 0; i < tab.length; i++) {
                tab[i] = null;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        Node<K, V>[] tab = this.table;
        if (tab != null && this.size > 0) {
            for (Node<K, V> e : tab) {
                for (; e != null; e = e.next) {
                    V v = e.value;
                    if (v != value) {
                        if (value != null && value.equals(v)) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> ks = this.keySet;
        if (ks == null) {
            Set<K> ks2 = new KeySet();
            this.keySet = ks2;
            return ks2;
        }
        return ks;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final <T> T[] prepareArray(T[] tArr) {
        int i = this.size;
        if (tArr.length < i) {
            return (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i));
        }
        if (tArr.length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <T> T[] keysToArray(T[] tArr) {
        Node<K, V>[] tab;
        int idx = 0;
        if (this.size > 0 && (tab = this.table) != null) {
            for (Node<K, V> e : tab) {
                while (e != null) {
                    tArr[idx] = e.key;
                    e = e.next;
                    idx++;
                }
            }
        }
        return tArr;
    }

    <T> T[] valuesToArray(T[] tArr) {
        Node<K, V>[] tab;
        int idx = 0;
        if (this.size > 0 && (tab = this.table) != null) {
            for (Node<K, V> e : tab) {
                while (e != null) {
                    tArr[idx] = e.value;
                    e = e.next;
                    idx++;
                }
            }
        }
        return tArr;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class KeySet extends AbstractSet<K> {
        KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return HashMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            HashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new KeyIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object o) {
            return HashMap.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object key) {
            return HashMap.this.removeNode(HashMap.hash(key), key, null, false, true) != null;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Spliterator<K> spliterator() {
            return new KeySpliterator(HashMap.this, 0, -1, 0, 0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return HashMap.this.keysToArray(new Object[HashMap.this.size]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) HashMap.this.keysToArray(HashMap.this.prepareArray(tArr));
        }

        @Override // java.lang.Iterable
        public final void forEach(Consumer<? super K> consumer) {
            Node<K, V>[] nodeArr;
            if (consumer == null) {
                throw new NullPointerException();
            }
            if (HashMap.this.size > 0 && (nodeArr = HashMap.this.table) != null) {
                int i = HashMap.this.modCount;
                for (int i2 = 0; i2 < nodeArr.length && HashMap.this.modCount == i; i2++) {
                    for (Node<K, V> node = nodeArr[i2]; node != null; node = node.next) {
                        consumer.accept(node.key);
                    }
                }
                if (HashMap.this.modCount != i) {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> vs = this.values;
        if (vs == null) {
            Collection<V> vs2 = new Values();
            this.values = vs2;
            return vs2;
        }
        return vs;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class Values extends AbstractCollection<V> {
        Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return HashMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            HashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<V> iterator() {
            return new ValueIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object o) {
            return HashMap.this.containsValue(o);
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Spliterator<V> spliterator() {
            return new ValueSpliterator(HashMap.this, 0, -1, 0, 0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return HashMap.this.valuesToArray(new Object[HashMap.this.size]);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) HashMap.this.valuesToArray(HashMap.this.prepareArray(tArr));
        }

        @Override // java.lang.Iterable
        public final void forEach(Consumer<? super V> consumer) {
            Node<K, V>[] nodeArr;
            if (consumer == null) {
                throw new NullPointerException();
            }
            if (HashMap.this.size > 0 && (nodeArr = HashMap.this.table) != null) {
                int i = HashMap.this.modCount;
                for (int i2 = 0; i2 < nodeArr.length && HashMap.this.modCount == i; i2++) {
                    for (Node<K, V> node = nodeArr[i2]; node != null; node = node.next) {
                        consumer.accept(node.value);
                    }
                }
                if (HashMap.this.modCount != i) {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> es = this.entrySet;
        if (es != null) {
            return es;
        }
        EntrySet entrySet = new EntrySet();
        this.entrySet = entrySet;
        return entrySet;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return HashMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            HashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry<?, ?> e = (Map.Entry) o;
            Object key = e.getKey();
            Node<K, V> candidate = HashMap.this.getNode(key);
            return candidate != null && candidate.equals(e);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry<?, ?> e = (Map.Entry) o;
            Object key = e.getKey();
            Object value = e.getValue();
            return HashMap.this.removeNode(HashMap.hash(key), key, value, true, true) != null;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Spliterator<Map.Entry<K, V>> spliterator() {
            return new EntrySpliterator(HashMap.this, 0, -1, 0, 0);
        }

        @Override // java.lang.Iterable
        public final void forEach(Consumer<? super Map.Entry<K, V>> action) {
            Node<K, V>[] tab;
            if (action == null) {
                throw new NullPointerException();
            }
            if (HashMap.this.size > 0 && (tab = HashMap.this.table) != null) {
                int mc = HashMap.this.modCount;
                for (int i = 0; i < tab.length && HashMap.this.modCount == mc; i++) {
                    for (Node<K, V> e = tab[i]; e != null; e = e.next) {
                        action.accept(e);
                    }
                }
                if (HashMap.this.modCount != mc) {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }

    @Override // java.util.Map
    public V getOrDefault(Object key, V defaultValue) {
        Node<K, V> e = getNode(key);
        return e == null ? defaultValue : e.value;
    }

    @Override // java.util.Map
    public V putIfAbsent(K key, V value) {
        return putVal(hash(key), key, value, true, true);
    }

    @Override // java.util.Map
    public boolean remove(Object key, Object value) {
        return removeNode(hash(key), key, value, true, true) != null;
    }

    @Override // java.util.Map
    public boolean replace(K key, V oldValue, V newValue) {
        Node<K, V> e = getNode(key);
        if (e != null) {
            V v = e.value;
            if (v == oldValue || (v != null && v.equals(oldValue))) {
                e.value = newValue;
                afterNodeAccess(e);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // java.util.Map
    public V replace(K key, V value) {
        Node<K, V> e = getNode(key);
        if (e != null) {
            V oldValue = e.value;
            e.value = value;
            afterNodeAccess(e);
            return oldValue;
        }
        return null;
    }

    @Override // java.util.Map
    public V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) {
        Node<K, V>[] tab;
        int n;
        int binCount;
        TreeNode<K, V> t;
        Node<K, V> old;
        int mc;
        V v;
        Node<K, V> node;
        K k;
        V oldValue;
        Node<K, V>[] tab2;
        int n2;
        if (mappingFunction == null) {
            throw new NullPointerException();
        }
        int hash = hash(key);
        int binCount2 = 0;
        TreeNode<K, V> t2 = null;
        Node<K, V> old2 = null;
        if (this.size > this.threshold || (tab2 = this.table) == null || (n2 = tab2.length) == 0) {
            Node<K, V>[] tab3 = resize();
            tab = tab3;
            n = tab3.length;
        } else {
            tab = tab2;
            n = n2;
        }
        int i = (n - 1) & hash;
        Node<K, V> first = tab[i];
        if (first == null) {
            binCount = 0;
            t = null;
            old = null;
        } else {
            if (first instanceof TreeNode) {
                TreeNode<K, V> treeNode = (TreeNode) first;
                t2 = treeNode;
                old2 = treeNode.getTreeNode(hash, key);
            } else {
                Node<K, V> e = first;
                do {
                    if (e.hash == hash && ((k = e.key) == key || (key != null && key.equals(k)))) {
                        old2 = e;
                        break;
                    }
                    binCount2++;
                    node = e.next;
                    e = node;
                } while (node != null);
            }
            if (old2 != null && (oldValue = old2.value) != null) {
                afterNodeAccess(old2);
                return oldValue;
            }
            binCount = binCount2;
            t = t2;
            old = old2;
        }
        int mc2 = this.modCount;
        V v2 = mappingFunction.apply(key);
        if (mc2 != this.modCount) {
            throw new ConcurrentModificationException();
        }
        if (v2 == null) {
            return null;
        }
        if (old != null) {
            old.value = v2;
            afterNodeAccess(old);
            return v2;
        }
        if (t != null) {
            mc = mc2;
            t.putTreeVal(this, tab, hash, key, v2);
            v = v2;
        } else {
            mc = mc2;
            v = v2;
            tab[i] = newNode(hash, key, v, first);
            if (binCount >= 7) {
                treeifyBin(tab, hash);
            }
        }
        this.modCount = mc + 1;
        this.size++;
        afterNodeInsertion(true);
        return v;
    }

    @Override // java.util.Map
    public V computeIfPresent(K k, BiFunction<? super K, ? super V, ? extends V> biFunction) {
        V v;
        if (biFunction == null) {
            throw new NullPointerException();
        }
        Node<K, V> node = getNode(k);
        if (node != null && (v = node.value) != null) {
            int i = this.modCount;
            V apply = biFunction.apply(k, v);
            if (i != this.modCount) {
                throw new ConcurrentModificationException();
            }
            if (apply != null) {
                node.value = apply;
                afterNodeAccess(node);
                return apply;
            }
            removeNode(hash(k), k, null, false, true);
            return null;
        }
        return null;
    }

    @Override // java.util.Map
    public V compute(K k, BiFunction<? super K, ? super V, ? extends V> biFunction) {
        Node<K, V>[] nodeArr;
        int length;
        int i;
        TreeNode treeNode;
        Node<K, V> node;
        V v;
        Node<K, V> node2;
        K k2;
        Node<K, V>[] nodeArr2;
        int length2;
        if (biFunction == null) {
            throw new NullPointerException();
        }
        int hash = hash(k);
        int i2 = 0;
        if (this.size > this.threshold || (nodeArr2 = this.table) == null || (length2 = nodeArr2.length) == 0) {
            Node<K, V>[] resize = resize();
            nodeArr = resize;
            length = resize.length;
        } else {
            nodeArr = nodeArr2;
            length = length2;
        }
        int i3 = (length - 1) & hash;
        Node<K, V> node3 = nodeArr[i3];
        if (node3 == null) {
            i = 0;
            treeNode = null;
            node = null;
        } else if (node3 instanceof TreeNode) {
            TreeNode treeNode2 = (TreeNode) node3;
            i = 0;
            treeNode = treeNode2;
            node = treeNode2.getTreeNode(hash, k);
        } else {
            Node<K, V> node4 = node3;
            do {
                if (node4.hash == hash && ((k2 = node4.key) == k || (k != null && k.equals(k2)))) {
                    i = i2;
                    treeNode = null;
                    node = node4;
                    break;
                }
                i2++;
                node2 = node4.next;
                node4 = node2;
            } while (node2 != null);
            i = i2;
            treeNode = null;
            node = null;
        }
        V v2 = node == null ? null : node.value;
        int i4 = this.modCount;
        V apply = biFunction.apply(k, (Object) v2);
        if (i4 != this.modCount) {
            throw new ConcurrentModificationException();
        }
        if (node != null) {
            if (apply != null) {
                node.value = apply;
                afterNodeAccess(node);
                return apply;
            }
            removeNode(hash, k, null, false, true);
            return apply;
        }
        if (apply == null) {
            return apply;
        }
        if (treeNode != null) {
            treeNode.putTreeVal(this, nodeArr, hash, k, apply);
            v = apply;
        } else {
            v = apply;
            nodeArr[i3] = newNode(hash, k, v, node3);
            if (i >= 7) {
                treeifyBin(nodeArr, hash);
            }
        }
        this.modCount = i4 + 1;
        this.size++;
        afterNodeInsertion(true);
        return v;
    }

    @Override // java.util.Map
    public V merge(K k, V v, BiFunction<? super V, ? super V, ? extends V> biFunction) {
        Node<K, V>[] nodeArr;
        int length;
        int i;
        TreeNode treeNode;
        Node<K, V> node;
        V v2;
        Node<K, V> node2;
        K k2;
        Node<K, V>[] nodeArr2;
        int length2;
        if (v == null || biFunction == null) {
            throw new NullPointerException();
        }
        int hash = hash(k);
        int i2 = 0;
        if (this.size > this.threshold || (nodeArr2 = this.table) == null || (length2 = nodeArr2.length) == 0) {
            Node<K, V>[] resize = resize();
            nodeArr = resize;
            length = resize.length;
        } else {
            nodeArr = nodeArr2;
            length = length2;
        }
        int i3 = (length - 1) & hash;
        Node<K, V> node3 = nodeArr[i3];
        if (node3 == null) {
            i = 0;
            treeNode = null;
            node = null;
        } else if (node3 instanceof TreeNode) {
            TreeNode treeNode2 = (TreeNode) node3;
            i = 0;
            treeNode = treeNode2;
            node = treeNode2.getTreeNode(hash, k);
        } else {
            Node<K, V> node4 = node3;
            do {
                if (node4.hash == hash && ((k2 = node4.key) == k || (k != null && k.equals(k2)))) {
                    i = i2;
                    treeNode = null;
                    node = node4;
                    break;
                }
                i2++;
                node2 = node4.next;
                node4 = node2;
            } while (node2 != null);
            i = i2;
            treeNode = null;
            node = null;
        }
        if (node == null) {
            if (treeNode != null) {
                treeNode.putTreeVal(this, nodeArr, hash, k, v);
            } else {
                nodeArr[i3] = newNode(hash, k, v, node3);
                if (i >= 7) {
                    treeifyBin(nodeArr, hash);
                }
            }
            this.modCount++;
            this.size++;
            afterNodeInsertion(true);
            return v;
        }
        if (node.value != null) {
            int i4 = this.modCount;
            V apply = biFunction.apply(node.value, v);
            if (i4 != this.modCount) {
                throw new ConcurrentModificationException();
            }
            v2 = apply;
        } else {
            v2 = v;
        }
        if (v2 != null) {
            node.value = v2;
            afterNodeAccess(node);
            return v2;
        }
        V v3 = v2;
        removeNode(hash, k, null, false, true);
        return v3;
    }

    @Override // java.util.Map
    public void forEach(BiConsumer<? super K, ? super V> biConsumer) {
        Node<K, V>[] nodeArr;
        if (biConsumer == null) {
            throw new NullPointerException();
        }
        if (this.size > 0 && (nodeArr = this.table) != null) {
            int i = this.modCount;
            for (int i2 = 0; i2 < nodeArr.length && i == this.modCount; i2++) {
                for (Node<K, V> node = nodeArr[i2]; node != null; node = node.next) {
                    biConsumer.accept(node.key, node.value);
                }
            }
            if (this.modCount != i) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction) {
        Node<K, V>[] nodeArr;
        if (biFunction == null) {
            throw new NullPointerException();
        }
        if (this.size > 0 && (nodeArr = this.table) != null) {
            int i = this.modCount;
            for (Node<K, V> node : nodeArr) {
                for (; node != null; node = node.next) {
                    node.value = biFunction.apply(node.key, node.value);
                }
            }
            if (this.modCount != i) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // java.util.AbstractMap
    public Object clone() {
        try {
            HashMap<K, V> result = (HashMap) super.clone();
            result.reinitialize();
            result.putMapEntries(this, false);
            return result;
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final float loadFactor() {
        return this.loadFactor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int capacity() {
        if (this.table != null) {
            return this.table.length;
        }
        if (this.threshold > 0) {
            return this.threshold;
        }
        return 16;
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        int buckets = capacity();
        s.defaultWriteObject();
        s.writeInt(buckets);
        s.writeInt(this.size);
        internalWriteEntries(s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        int tableSizeFor;
        ObjectInputStream.GetField fields = s.readFields();
        float lf = fields.get("loadFactor", DEFAULT_LOAD_FACTOR);
        if (lf <= 0.0f || Float.isNaN(lf)) {
            throw new InvalidObjectException("Illegal load factor: " + lf);
        }
        float lf2 = Math.clamp(lf, 0.25f, 4.0f);
        UnsafeHolder.putLoadFactor(this, lf2);
        reinitialize();
        if (this.loadFactor <= 0.0f || Float.isNaN(this.loadFactor)) {
            throw new InvalidObjectException("Illegal load factor: " + this.loadFactor);
        }
        s.readInt();
        int mappings = s.readInt();
        if (mappings < 0) {
            throw new InvalidObjectException("Illegal mappings count: " + mappings);
        }
        if (mappings != 0 && mappings > 0) {
            double dc = Math.ceil(mappings / lf2);
            if (dc < 16.0d) {
                tableSizeFor = 16;
            } else if (dc >= 1.073741824E9d) {
                tableSizeFor = MAXIMUM_CAPACITY;
            } else {
                tableSizeFor = tableSizeFor((int) dc);
            }
            int cap = tableSizeFor;
            float ft = cap * lf2;
            this.threshold = (cap >= MAXIMUM_CAPACITY || ft >= 1.07374182E9f) ? Integer.MAX_VALUE : (int) ft;
            Node<K, V>[] tab = new Node[cap];
            this.table = tab;
            for (int i = 0; i < mappings; i++) {
                Object readObject = s.readObject();
                putVal(hash(readObject), readObject, s.readObject(), false, false);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private static final class UnsafeHolder {
        private static final Unsafe unsafe = Unsafe.getUnsafe();
        private static final long LF_OFFSET = unsafe.objectFieldOffset(HashMap.class, "loadFactor");

        private UnsafeHolder() {
            throw new InternalError();
        }

        static void putLoadFactor(HashMap<?, ?> map, float lf) {
            unsafe.putFloat(map, LF_OFFSET, lf);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public abstract class HashIterator {
        Node<K, V> current;
        int expectedModCount;
        int index;
        Node<K, V> next;

        HashIterator() {
            this.expectedModCount = HashMap.this.modCount;
            Node<K, V>[] t = HashMap.this.table;
            this.next = null;
            this.current = null;
            this.index = 0;
            if (t == null || HashMap.this.size <= 0) {
                return;
            }
            while (this.index < t.length) {
                int i = this.index;
                this.index = i + 1;
                Node<K, V> node = t[i];
                this.next = node;
                if (node != null) {
                    return;
                }
            }
        }

        public final boolean hasNext() {
            return this.next != null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
        
            r1 = r4.index;
            r4.index = r1 + 1;
            r1 = r1[r1];
            r4.next = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x002a, code lost:
        
            if (r1 == null) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0019, code lost:
        
            if (r1 != null) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
        
            if (r4.index >= r1.length) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final java.util.HashMap.Node<K, V> nextNode() {
            /*
                r4 = this;
                java.util.HashMap$Node<K, V> r0 = r4.next
                java.util.HashMap r1 = java.util.HashMap.this
                int r1 = r1.modCount
                int r2 = r4.expectedModCount
                if (r1 != r2) goto L33
                if (r0 == 0) goto L2d
                r4.current = r0
                java.util.HashMap$Node<K, V> r1 = r0.next
                r4.next = r1
                if (r1 != 0) goto L2c
                java.util.HashMap r1 = java.util.HashMap.this
                java.util.HashMap$Node<K, V>[] r1 = r1.table
                r2 = r1
                if (r1 == 0) goto L2c
            L1b:
                int r1 = r4.index
                int r3 = r2.length
                if (r1 >= r3) goto L2c
                int r1 = r4.index
                int r3 = r1 + 1
                r4.index = r3
                r1 = r2[r1]
                r4.next = r1
                if (r1 == 0) goto L1b
            L2c:
                return r0
            L2d:
                java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
                r1.<init>()
                throw r1
            L33:
                java.util.ConcurrentModificationException r1 = new java.util.ConcurrentModificationException
                r1.<init>()
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.HashMap.HashIterator.nextNode():java.util.HashMap$Node");
        }

        public final void remove() {
            Node<K, V> p = this.current;
            if (p == null) {
                throw new IllegalStateException();
            }
            if (HashMap.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            this.current = null;
            HashMap.this.removeNode(p.hash, p.key, null, false, false);
            this.expectedModCount = HashMap.this.modCount;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class KeyIterator extends HashMap<K, V>.HashIterator implements Iterator<K> {
        KeyIterator() {
            super();
        }

        @Override // java.util.Iterator
        public final K next() {
            return nextNode().key;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class ValueIterator extends HashMap<K, V>.HashIterator implements Iterator<V> {
        ValueIterator() {
            super();
        }

        @Override // java.util.Iterator
        public final V next() {
            return nextNode().value;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class EntryIterator extends HashMap<K, V>.HashIterator implements Iterator<Map.Entry<K, V>> {
        EntryIterator() {
            super();
        }

        @Override // java.util.Iterator
        public final Map.Entry<K, V> next() {
            return nextNode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class HashMapSpliterator<K, V> {
        Node<K, V> current;
        int est;
        int expectedModCount;
        int fence;
        int index;
        final HashMap<K, V> map;

        HashMapSpliterator(HashMap<K, V> m, int origin, int fence, int est, int expectedModCount) {
            this.map = m;
            this.index = origin;
            this.fence = fence;
            this.est = est;
            this.expectedModCount = expectedModCount;
        }

        final int getFence() {
            int hi = this.fence;
            if (hi >= 0) {
                return hi;
            }
            HashMap<K, V> m = this.map;
            this.est = m.size;
            this.expectedModCount = m.modCount;
            Node<K, V>[] tab = m.table;
            int hi2 = tab == null ? 0 : tab.length;
            this.fence = hi2;
            return hi2;
        }

        public final long estimateSize() {
            getFence();
            return this.est;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class KeySpliterator<K, V> extends HashMapSpliterator<K, V> implements Spliterator<K> {
        /* JADX INFO: Access modifiers changed from: package-private */
        public KeySpliterator(HashMap<K, V> m, int origin, int fence, int est, int expectedModCount) {
            super(m, origin, fence, est, expectedModCount);
        }

        @Override // java.util.Spliterator
        public KeySpliterator<K, V> trySplit() {
            int hi = getFence();
            int lo = this.index;
            int mid = (lo + hi) >>> 1;
            if (lo >= mid || this.current != null) {
                return null;
            }
            HashMap<K, V> hashMap = this.map;
            this.index = mid;
            int i = this.est >>> 1;
            this.est = i;
            return new KeySpliterator<>(hashMap, lo, mid, i, this.expectedModCount);
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super K> consumer) {
            int i;
            if (consumer == null) {
                throw new NullPointerException();
            }
            HashMap<K, V> hashMap = this.map;
            Node<K, V>[] nodeArr = hashMap.table;
            int i2 = this.fence;
            int i3 = i2;
            if (i2 < 0) {
                i = hashMap.modCount;
                this.expectedModCount = i;
                int length = nodeArr == null ? 0 : nodeArr.length;
                this.fence = length;
                i3 = length;
            } else {
                i = this.expectedModCount;
            }
            if (nodeArr == null || nodeArr.length < i3) {
                return;
            }
            int i4 = this.index;
            int i5 = i4;
            if (i4 >= 0) {
                this.index = i3;
                if (i5 < i3 || this.current != null) {
                    Node<K, V> node = this.current;
                    this.current = null;
                    while (true) {
                        if (node == null) {
                            node = nodeArr[i5];
                            i5++;
                        } else {
                            consumer.accept(node.key);
                            node = node.next;
                        }
                        if (node == null && i5 >= i3) {
                            break;
                        }
                    }
                    if (hashMap.modCount != i) {
                        throw new ConcurrentModificationException();
                    }
                }
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super K> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            Node<K, V>[] nodeArr = this.map.table;
            if (nodeArr == null) {
                return false;
            }
            int length = nodeArr.length;
            int fence = getFence();
            if (length < fence || this.index < 0) {
                return false;
            }
            while (true) {
                if (this.current != null || this.index < fence) {
                    if (this.current == null) {
                        int i = this.index;
                        this.index = i + 1;
                        this.current = nodeArr[i];
                    } else {
                        K k = this.current.key;
                        this.current = this.current.next;
                        consumer.accept(k);
                        if (this.map.modCount != this.expectedModCount) {
                            throw new ConcurrentModificationException();
                        }
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return ((this.fence < 0 || this.est == this.map.size) ? 64 : 0) | 1;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class ValueSpliterator<K, V> extends HashMapSpliterator<K, V> implements Spliterator<V> {
        ValueSpliterator(HashMap<K, V> m, int origin, int fence, int est, int expectedModCount) {
            super(m, origin, fence, est, expectedModCount);
        }

        @Override // java.util.Spliterator
        public ValueSpliterator<K, V> trySplit() {
            int hi = getFence();
            int lo = this.index;
            int mid = (lo + hi) >>> 1;
            if (lo >= mid || this.current != null) {
                return null;
            }
            HashMap<K, V> hashMap = this.map;
            this.index = mid;
            int i = this.est >>> 1;
            this.est = i;
            return new ValueSpliterator<>(hashMap, lo, mid, i, this.expectedModCount);
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super V> consumer) {
            int i;
            if (consumer == null) {
                throw new NullPointerException();
            }
            HashMap<K, V> hashMap = this.map;
            Node<K, V>[] nodeArr = hashMap.table;
            int i2 = this.fence;
            int i3 = i2;
            if (i2 < 0) {
                i = hashMap.modCount;
                this.expectedModCount = i;
                int length = nodeArr == null ? 0 : nodeArr.length;
                this.fence = length;
                i3 = length;
            } else {
                i = this.expectedModCount;
            }
            if (nodeArr == null || nodeArr.length < i3) {
                return;
            }
            int i4 = this.index;
            int i5 = i4;
            if (i4 >= 0) {
                this.index = i3;
                if (i5 < i3 || this.current != null) {
                    Node<K, V> node = this.current;
                    this.current = null;
                    while (true) {
                        if (node == null) {
                            node = nodeArr[i5];
                            i5++;
                        } else {
                            consumer.accept(node.value);
                            node = node.next;
                        }
                        if (node == null && i5 >= i3) {
                            break;
                        }
                    }
                    if (hashMap.modCount != i) {
                        throw new ConcurrentModificationException();
                    }
                }
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super V> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            Node<K, V>[] nodeArr = this.map.table;
            if (nodeArr == null) {
                return false;
            }
            int length = nodeArr.length;
            int fence = getFence();
            if (length < fence || this.index < 0) {
                return false;
            }
            while (true) {
                if (this.current != null || this.index < fence) {
                    if (this.current == null) {
                        int i = this.index;
                        this.index = i + 1;
                        this.current = nodeArr[i];
                    } else {
                        V v = this.current.value;
                        this.current = this.current.next;
                        consumer.accept(v);
                        if (this.map.modCount != this.expectedModCount) {
                            throw new ConcurrentModificationException();
                        }
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return (this.fence < 0 || this.est == this.map.size) ? 64 : 0;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class EntrySpliterator<K, V> extends HashMapSpliterator<K, V> implements Spliterator<Map.Entry<K, V>> {
        EntrySpliterator(HashMap<K, V> m, int origin, int fence, int est, int expectedModCount) {
            super(m, origin, fence, est, expectedModCount);
        }

        @Override // java.util.Spliterator
        public EntrySpliterator<K, V> trySplit() {
            int hi = getFence();
            int lo = this.index;
            int mid = (lo + hi) >>> 1;
            if (lo >= mid || this.current != null) {
                return null;
            }
            HashMap<K, V> hashMap = this.map;
            this.index = mid;
            int i = this.est >>> 1;
            this.est = i;
            return new EntrySpliterator<>(hashMap, lo, mid, i, this.expectedModCount);
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super Map.Entry<K, V>> action) {
            int mc;
            if (action == null) {
                throw new NullPointerException();
            }
            HashMap<K, V> m = this.map;
            Node<K, V>[] tab = m.table;
            int i = this.fence;
            int hi = i;
            if (i < 0) {
                mc = m.modCount;
                this.expectedModCount = mc;
                int length = tab == null ? 0 : tab.length;
                this.fence = length;
                hi = length;
            } else {
                mc = this.expectedModCount;
            }
            if (tab == null || tab.length < hi) {
                return;
            }
            int i2 = this.index;
            int i3 = i2;
            if (i2 >= 0) {
                this.index = hi;
                if (i3 < hi || this.current != null) {
                    Node<K, V> p = this.current;
                    this.current = null;
                    while (true) {
                        if (p == null) {
                            p = tab[i3];
                            i3++;
                        } else {
                            action.accept(p);
                            p = p.next;
                        }
                        if (p == null && i3 >= hi) {
                            break;
                        }
                    }
                    if (m.modCount != mc) {
                        throw new ConcurrentModificationException();
                    }
                }
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super Map.Entry<K, V>> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            Node<K, V>[] tab = this.map.table;
            if (tab == null) {
                return false;
            }
            int length = tab.length;
            int hi = getFence();
            if (length < hi || this.index < 0) {
                return false;
            }
            while (true) {
                if (this.current != null || this.index < hi) {
                    if (this.current == null) {
                        int i = this.index;
                        this.index = i + 1;
                        this.current = tab[i];
                    } else {
                        Node<K, V> e = this.current;
                        this.current = this.current.next;
                        action.accept(e);
                        if (this.map.modCount != this.expectedModCount) {
                            throw new ConcurrentModificationException();
                        }
                        return true;
                    }
                } else {
                    return false;
                }
            }
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return ((this.fence < 0 || this.est == this.map.size) ? 64 : 0) | 1;
        }
    }

    Node<K, V> newNode(int hash, K key, V value, Node<K, V> next) {
        return new Node<>(hash, key, value, next);
    }

    Node<K, V> replacementNode(Node<K, V> p, Node<K, V> next) {
        return new Node<>(p.hash, p.key, p.value, next);
    }

    TreeNode<K, V> newTreeNode(int hash, K key, V value, Node<K, V> next) {
        return new TreeNode<>(hash, key, value, next);
    }

    TreeNode<K, V> replacementTreeNode(Node<K, V> p, Node<K, V> next) {
        return new TreeNode<>(p.hash, p.key, p.value, next);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void reinitialize() {
        this.table = null;
        this.entrySet = null;
        this.keySet = null;
        this.values = null;
        this.modCount = 0;
        this.threshold = 0;
        this.size = 0;
    }

    void afterNodeAccess(Node<K, V> p) {
    }

    void afterNodeInsertion(boolean evict) {
    }

    void afterNodeRemoval(Node<K, V> p) {
    }

    void internalWriteEntries(ObjectOutputStream s) throws IOException {
        Node<K, V>[] tab;
        if (this.size > 0 && (tab = this.table) != null) {
            for (Node<K, V> e : tab) {
                for (; e != null; e = e.next) {
                    s.writeObject(e.key);
                    s.writeObject(e.value);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class TreeNode<K, V> extends LinkedHashMap.Entry<K, V> {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        TreeNode<K, V> left;
        TreeNode<K, V> parent;
        TreeNode<K, V> prev;
        boolean red;
        TreeNode<K, V> right;

        /* JADX INFO: Access modifiers changed from: package-private */
        public TreeNode(int hash, K key, V val, Node<K, V> next) {
            super(hash, key, val, next);
        }

        final TreeNode<K, V> root() {
            TreeNode<K, V> r = this;
            while (true) {
                TreeNode<K, V> p = r.parent;
                if (p == null) {
                    return r;
                }
                r = p;
            }
        }

        static <K, V> void moveRootToFront(Node<K, V>[] tab, TreeNode<K, V> root) {
            int n;
            if (root != null && tab != null && (n = tab.length) > 0) {
                int index = (n - 1) & root.hash;
                TreeNode<K, V> first = (TreeNode) tab[index];
                if (root != first) {
                    tab[index] = root;
                    TreeNode<K, V> rp = root.prev;
                    Node<K, V> rn = root.next;
                    if (rn != null) {
                        ((TreeNode) rn).prev = rp;
                    }
                    if (rp != null) {
                        rp.next = rn;
                    }
                    if (first != null) {
                        first.prev = root;
                    }
                    root.next = first;
                    root.prev = null;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:29:0x002d, code lost:
        
            if (r3 != null) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final java.util.HashMap.TreeNode<K, V> find(int r8, java.lang.Object r9, java.lang.Class<?> r10) {
            /*
                r7 = this;
                r0 = r7
            L1:
                java.util.HashMap$TreeNode<K, V> r1 = r0.left
                java.util.HashMap$TreeNode<K, V> r2 = r0.right
                int r3 = r0.hash
                r4 = r3
                if (r3 <= r8) goto Lc
                r0 = r1
                goto L46
            Lc:
                if (r4 >= r8) goto L10
                r0 = r2
                goto L46
            L10:
                K r3 = r0.key
                r5 = r3
                if (r3 == r9) goto L4a
                if (r9 == 0) goto L1e
                boolean r3 = r9.equals(r5)
                if (r3 == 0) goto L1e
                goto L4a
            L1e:
                if (r1 != 0) goto L22
                r0 = r2
                goto L46
            L22:
                if (r2 != 0) goto L26
                r0 = r1
                goto L46
            L26:
                if (r10 != 0) goto L2f
                java.lang.Class r3 = java.util.HashMap.comparableClassFor(r9)
                r10 = r3
                if (r3 == 0) goto L3d
            L2f:
                int r3 = java.util.HashMap.compareComparables(r10, r9, r5)
                r6 = r3
                if (r3 == 0) goto L3d
                if (r6 >= 0) goto L3a
                r3 = r1
                goto L3b
            L3a:
                r3 = r2
            L3b:
                r0 = r3
                goto L46
            L3d:
                java.util.HashMap$TreeNode r3 = r2.find(r8, r9, r10)
                r6 = r3
                if (r3 == 0) goto L45
                return r6
            L45:
                r0 = r1
            L46:
                if (r0 != 0) goto L1
                r1 = 0
                return r1
            L4a:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.HashMap.TreeNode.find(int, java.lang.Object, java.lang.Class):java.util.HashMap$TreeNode");
        }

        final TreeNode<K, V> getTreeNode(int h, Object k) {
            return (this.parent != null ? root() : this).find(h, k, null);
        }

        static int tieBreakOrder(Object a, Object b) {
            int d;
            if (a != null && b != null && (d = a.getClass().getName().compareTo(b.getClass().getName())) != 0) {
                return d;
            }
            int d2 = System.identityHashCode(a) <= System.identityHashCode(b) ? -1 : 1;
            return d2;
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x0030, code lost:
        
            if (r8 != null) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final void treeify(java.util.HashMap.Node<K, V>[] r13) {
            /*
                r12 = this;
                r0 = 0
                r1 = r12
            L2:
                if (r1 == 0) goto L5b
                java.util.HashMap$Node<K, V> r2 = r1.next
                java.util.HashMap$TreeNode r2 = (java.util.HashMap.TreeNode) r2
                r3 = 0
                r1.right = r3
                r1.left = r3
                if (r0 != 0) goto L16
                r1.parent = r3
                r3 = 0
                r1.red = r3
                r0 = r1
                goto L58
            L16:
                K r3 = r1.key
                int r4 = r1.hash
                r5 = 0
                r6 = r0
            L1c:
                K r7 = r6.key
                int r8 = r6.hash
                r9 = r8
                if (r8 <= r4) goto L25
                r8 = -1
                goto L3f
            L25:
                if (r9 >= r4) goto L29
                r8 = 1
                goto L3f
            L29:
                if (r5 != 0) goto L32
                java.lang.Class r8 = java.util.HashMap.comparableClassFor(r3)
                r5 = r8
                if (r8 == 0) goto L39
            L32:
                int r8 = java.util.HashMap.compareComparables(r5, r3, r7)
                r10 = r8
                if (r8 != 0) goto L3e
            L39:
                int r8 = tieBreakOrder(r3, r7)
                goto L3f
            L3e:
                r8 = r10
            L3f:
                r10 = r6
                if (r8 > 0) goto L45
                java.util.HashMap$TreeNode<K, V> r11 = r6.left
                goto L47
            L45:
                java.util.HashMap$TreeNode<K, V> r11 = r6.right
            L47:
                r6 = r11
                if (r11 != 0) goto L5a
                r1.parent = r10
                if (r8 > 0) goto L51
                r10.left = r1
                goto L53
            L51:
                r10.right = r1
            L53:
                java.util.HashMap$TreeNode r0 = balanceInsertion(r0, r1)
            L58:
                r1 = r2
                goto L2
            L5a:
                goto L1c
            L5b:
                moveRootToFront(r13, r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.HashMap.TreeNode.treeify(java.util.HashMap$Node[]):void");
        }

        final Node<K, V> untreeify(HashMap<K, V> map) {
            Node<K, V> hd = null;
            Node<K, V> tl = null;
            for (Node<K, V> q = this; q != null; q = q.next) {
                Node<K, V> p = map.replacementNode(q, null);
                if (tl == null) {
                    hd = p;
                } else {
                    tl.next = p;
                }
                tl = p;
            }
            return hd;
        }

        /* JADX WARN: Code restructure failed: missing block: B:37:0x002e, code lost:
        
            if (r4 != null) goto L21;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        final java.util.HashMap.TreeNode<K, V> putTreeVal(java.util.HashMap<K, V> r11, java.util.HashMap.Node<K, V>[] r12, int r13, K r14, V r15) {
            /*
                r10 = this;
                r0 = 0
                r1 = 0
                java.util.HashMap$TreeNode<K, V> r2 = r10.parent
                if (r2 == 0) goto Lb
                java.util.HashMap$TreeNode r2 = r10.root()
                goto Lc
            Lb:
                r2 = r10
            Lc:
                r3 = r2
            Ld:
                int r4 = r3.hash
                r5 = r4
                if (r4 <= r13) goto L14
                r4 = -1
                goto L59
            L14:
                if (r5 >= r13) goto L18
                r4 = 1
                goto L59
            L18:
                K r4 = r3.key
                r6 = r4
                if (r4 == r14) goto L88
                if (r14 == 0) goto L27
                boolean r4 = r14.equals(r6)
                if (r4 == 0) goto L27
                goto L88
            L27:
                if (r0 != 0) goto L30
                java.lang.Class r4 = java.util.HashMap.comparableClassFor(r14)
                r0 = r4
                if (r4 == 0) goto L37
            L30:
                int r4 = java.util.HashMap.compareComparables(r0, r14, r6)
                r7 = r4
                if (r4 != 0) goto L58
            L37:
                if (r1 != 0) goto L53
                r1 = 1
                java.util.HashMap$TreeNode<K, V> r4 = r3.left
                r7 = r4
                if (r4 == 0) goto L46
                java.util.HashMap$TreeNode r4 = r7.find(r13, r14, r0)
                r8 = r4
                if (r4 != 0) goto L52
            L46:
                java.util.HashMap$TreeNode<K, V> r4 = r3.right
                r7 = r4
                if (r4 == 0) goto L53
                java.util.HashMap$TreeNode r4 = r7.find(r13, r14, r0)
                r8 = r4
                if (r4 == 0) goto L53
            L52:
                return r8
            L53:
                int r4 = tieBreakOrder(r14, r6)
                goto L59
            L58:
                r4 = r7
            L59:
                r6 = r3
                if (r4 > 0) goto L5f
                java.util.HashMap$TreeNode<K, V> r7 = r3.left
                goto L61
            L5f:
                java.util.HashMap$TreeNode<K, V> r7 = r3.right
            L61:
                r3 = r7
                if (r7 != 0) goto L87
                java.util.HashMap$Node<K, V> r7 = r6.next
                java.util.HashMap$TreeNode r8 = r11.newTreeNode(r13, r14, r15, r7)
                if (r4 > 0) goto L6f
                r6.left = r8
                goto L71
            L6f:
                r6.right = r8
            L71:
                r6.next = r8
                r8.prev = r6
                r8.parent = r6
                if (r7 == 0) goto L7e
                r9 = r7
                java.util.HashMap$TreeNode r9 = (java.util.HashMap.TreeNode) r9
                r9.prev = r8
            L7e:
                java.util.HashMap$TreeNode r9 = balanceInsertion(r2, r8)
                moveRootToFront(r12, r9)
                r9 = 0
                return r9
            L87:
                goto Ld
            L88:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: java.util.HashMap.TreeNode.putTreeVal(java.util.HashMap, java.util.HashMap$Node[], int, java.lang.Object, java.lang.Object):java.util.HashMap$TreeNode");
        }

        final void removeTreeNode(HashMap<K, V> map, Node<K, V>[] tab, boolean movable) {
            int n;
            TreeNode<K, V> replacement;
            if (tab != null && (n = tab.length) != 0) {
                int index = (n - 1) & this.hash;
                TreeNode<K, V> first = (TreeNode) tab[index];
                TreeNode<K, V> root = first;
                TreeNode<K, V> succ = (TreeNode) this.next;
                TreeNode<K, V> pred = this.prev;
                if (pred == null) {
                    first = succ;
                    tab[index] = succ;
                } else {
                    pred.next = succ;
                }
                if (succ != null) {
                    succ.prev = pred;
                }
                if (first == null) {
                    return;
                }
                if (root.parent != null) {
                    root = root.root();
                }
                if (root != null) {
                    if (movable) {
                        if (root.right != null) {
                            TreeNode<K, V> rl = root.left;
                            if (rl == null || rl.left == null) {
                            }
                        }
                    }
                    TreeNode<K, V> pl = this.left;
                    TreeNode<K, V> pr = this.right;
                    if (pl != null && pr != null) {
                        TreeNode<K, V> s = pr;
                        while (true) {
                            TreeNode<K, V> sl = s.left;
                            if (sl == null) {
                                break;
                            } else {
                                s = sl;
                            }
                        }
                        boolean c = s.red;
                        s.red = this.red;
                        this.red = c;
                        TreeNode<K, V> sr = s.right;
                        TreeNode<K, V> pp = this.parent;
                        if (s == pr) {
                            this.parent = s;
                            s.right = this;
                        } else {
                            TreeNode<K, V> sp = s.parent;
                            this.parent = sp;
                            if (sp != null) {
                                if (s == sp.left) {
                                    sp.left = this;
                                } else {
                                    sp.right = this;
                                }
                            }
                            s.right = pr;
                            if (pr != null) {
                                pr.parent = s;
                            }
                        }
                        this.left = null;
                        this.right = sr;
                        if (sr != null) {
                            sr.parent = this;
                        }
                        s.left = pl;
                        if (pl != null) {
                            pl.parent = s;
                        }
                        s.parent = pp;
                        if (pp != null) {
                            if (this == pp.left) {
                                pp.left = s;
                            } else {
                                pp.right = s;
                            }
                        } else {
                            root = s;
                        }
                        if (sr != null) {
                            replacement = sr;
                        } else {
                            replacement = this;
                        }
                    } else if (pl != null) {
                        replacement = pl;
                    } else if (pr != null) {
                        replacement = pr;
                    } else {
                        replacement = this;
                    }
                    if (replacement != this) {
                        TreeNode<K, V> pp2 = this.parent;
                        replacement.parent = pp2;
                        if (pp2 != null) {
                            if (this == pp2.left) {
                                pp2.left = replacement;
                            } else {
                                pp2.right = replacement;
                            }
                        } else {
                            root = replacement;
                            replacement.red = false;
                        }
                        this.parent = null;
                        this.right = null;
                        this.left = null;
                    }
                    TreeNode<K, V> r = this.red ? root : balanceDeletion(root, replacement);
                    if (replacement == this) {
                        TreeNode<K, V> pp3 = this.parent;
                        this.parent = null;
                        if (pp3 != null) {
                            if (this != pp3.left) {
                                if (this == pp3.right) {
                                    pp3.right = null;
                                }
                            } else {
                                pp3.left = null;
                            }
                        }
                    }
                    if (movable) {
                        moveRootToFront(tab, r);
                        return;
                    }
                    return;
                }
                tab[index] = first.untreeify(map);
            }
        }

        final void split(HashMap<K, V> map, Node<K, V>[] tab, int index, int bit) {
            TreeNode<K, V> loHead = null;
            TreeNode<K, V> loTail = null;
            TreeNode<K, V> hiHead = null;
            TreeNode<K, V> hiTail = null;
            int lc = 0;
            int hc = 0;
            TreeNode<K, V> e = this;
            while (e != null) {
                TreeNode<K, V> next = (TreeNode) e.next;
                e.next = null;
                if ((e.hash & bit) == 0) {
                    e.prev = loTail;
                    if (loTail == null) {
                        loHead = e;
                    } else {
                        loTail.next = e;
                    }
                    loTail = e;
                    lc++;
                } else {
                    e.prev = hiTail;
                    if (hiTail == null) {
                        hiHead = e;
                    } else {
                        hiTail.next = e;
                    }
                    hiTail = e;
                    hc++;
                }
                e = next;
            }
            if (loHead != null) {
                if (lc <= 6) {
                    tab[index] = loHead.untreeify(map);
                } else {
                    tab[index] = loHead;
                    if (hiHead != null) {
                        loHead.treeify(tab);
                    }
                }
            }
            if (hiHead != null) {
                if (hc <= 6) {
                    tab[index + bit] = hiHead.untreeify(map);
                    return;
                }
                tab[index + bit] = hiHead;
                if (loHead != null) {
                    hiHead.treeify(tab);
                }
            }
        }

        static <K, V> TreeNode<K, V> rotateLeft(TreeNode<K, V> root, TreeNode<K, V> p) {
            TreeNode<K, V> r;
            if (p != null && (r = p.right) != null) {
                TreeNode<K, V> rl = r.left;
                p.right = rl;
                if (rl != null) {
                    rl.parent = p;
                }
                TreeNode<K, V> pp = p.parent;
                r.parent = pp;
                if (pp == null) {
                    root = r;
                    r.red = false;
                } else if (pp.left == p) {
                    pp.left = r;
                } else {
                    pp.right = r;
                }
                r.left = p;
                p.parent = r;
            }
            return root;
        }

        static <K, V> TreeNode<K, V> rotateRight(TreeNode<K, V> root, TreeNode<K, V> p) {
            TreeNode<K, V> l;
            if (p != null && (l = p.left) != null) {
                TreeNode<K, V> lr = l.right;
                p.left = lr;
                if (lr != null) {
                    lr.parent = p;
                }
                TreeNode<K, V> pp = p.parent;
                l.parent = pp;
                if (pp == null) {
                    root = l;
                    l.red = false;
                } else if (pp.right == p) {
                    pp.right = l;
                } else {
                    pp.left = l;
                }
                l.right = p;
                p.parent = l;
            }
            return root;
        }

        static <K, V> TreeNode<K, V> balanceInsertion(TreeNode<K, V> root, TreeNode<K, V> x) {
            x.red = true;
            while (true) {
                TreeNode<K, V> treeNode = x.parent;
                TreeNode<K, V> xp = treeNode;
                if (treeNode == null) {
                    x.red = false;
                    return x;
                }
                if (!xp.red) {
                    break;
                }
                TreeNode<K, V> treeNode2 = xp.parent;
                TreeNode<K, V> xpp = treeNode2;
                if (treeNode2 == null) {
                    break;
                }
                TreeNode<K, V> xppl = xpp.left;
                if (xp == xppl) {
                    TreeNode<K, V> xppr = xpp.right;
                    if (xppr != null && xppr.red) {
                        xppr.red = false;
                        xp.red = false;
                        xpp.red = true;
                        x = xpp;
                    } else {
                        if (x == xp.right) {
                            x = xp;
                            root = rotateLeft(root, xp);
                            TreeNode<K, V> treeNode3 = x.parent;
                            xp = treeNode3;
                            xpp = treeNode3 != null ? xp.parent : null;
                        }
                        if (xp != null) {
                            xp.red = false;
                            if (xpp != null) {
                                xpp.red = true;
                                root = rotateRight(root, xpp);
                            }
                        }
                    }
                } else if (xppl != null && xppl.red) {
                    xppl.red = false;
                    xp.red = false;
                    xpp.red = true;
                    x = xpp;
                } else {
                    if (x == xp.left) {
                        x = xp;
                        root = rotateRight(root, xp);
                        TreeNode<K, V> treeNode4 = x.parent;
                        xp = treeNode4;
                        xpp = treeNode4 != null ? xp.parent : null;
                    }
                    if (xp != null) {
                        xp.red = false;
                        if (xpp != null) {
                            xpp.red = true;
                            root = rotateLeft(root, xpp);
                        }
                    }
                }
            }
            return root;
        }

        static <K, V> TreeNode<K, V> balanceDeletion(TreeNode<K, V> root, TreeNode<K, V> x) {
            while (x != null && x != root) {
                TreeNode<K, V> treeNode = x.parent;
                TreeNode<K, V> xp = treeNode;
                if (treeNode == null) {
                    x.red = false;
                    return x;
                }
                if (x.red) {
                    x.red = false;
                    return root;
                }
                TreeNode<K, V> treeNode2 = xp.left;
                TreeNode<K, V> xpl = treeNode2;
                if (treeNode2 == x) {
                    TreeNode<K, V> treeNode3 = xp.right;
                    TreeNode<K, V> xpr = treeNode3;
                    if (treeNode3 != null && xpr.red) {
                        xpr.red = false;
                        xp.red = true;
                        root = rotateLeft(root, xp);
                        TreeNode<K, V> treeNode4 = x.parent;
                        xp = treeNode4;
                        xpr = treeNode4 == null ? null : xp.right;
                    }
                    if (xpr == null) {
                        x = xp;
                    } else {
                        TreeNode<K, V> sl = xpr.left;
                        TreeNode<K, V> sr = xpr.right;
                        if ((sr == null || !sr.red) && (sl == null || !sl.red)) {
                            xpr.red = true;
                            x = xp;
                        } else {
                            if (sr == null || !sr.red) {
                                if (sl != null) {
                                    sl.red = false;
                                }
                                xpr.red = true;
                                root = rotateRight(root, xpr);
                                TreeNode<K, V> treeNode5 = x.parent;
                                xp = treeNode5;
                                xpr = treeNode5 != null ? xp.right : null;
                            }
                            if (xpr != null) {
                                xpr.red = xp == null ? false : xp.red;
                                TreeNode<K, V> sr2 = xpr.right;
                                if (sr2 != null) {
                                    sr2.red = false;
                                }
                            }
                            if (xp != null) {
                                xp.red = false;
                                root = rotateLeft(root, xp);
                            }
                            x = root;
                        }
                    }
                } else {
                    if (xpl != null && xpl.red) {
                        xpl.red = false;
                        xp.red = true;
                        root = rotateRight(root, xp);
                        TreeNode<K, V> treeNode6 = x.parent;
                        xp = treeNode6;
                        xpl = treeNode6 == null ? null : xp.left;
                    }
                    if (xpl == null) {
                        x = xp;
                    } else {
                        TreeNode<K, V> sl2 = xpl.left;
                        TreeNode<K, V> sr3 = xpl.right;
                        if ((sl2 == null || !sl2.red) && (sr3 == null || !sr3.red)) {
                            xpl.red = true;
                            x = xp;
                        } else {
                            if (sl2 == null || !sl2.red) {
                                if (sr3 != null) {
                                    sr3.red = false;
                                }
                                xpl.red = true;
                                root = rotateLeft(root, xpl);
                                TreeNode<K, V> treeNode7 = x.parent;
                                xp = treeNode7;
                                xpl = treeNode7 != null ? xp.left : null;
                            }
                            if (xpl != null) {
                                xpl.red = xp == null ? false : xp.red;
                                TreeNode<K, V> sl3 = xpl.left;
                                if (sl3 != null) {
                                    sl3.red = false;
                                }
                            }
                            if (xp != null) {
                                xp.red = false;
                                root = rotateRight(root, xp);
                            }
                            x = root;
                        }
                    }
                }
            }
            return root;
        }

        static <K, V> boolean checkInvariants(TreeNode<K, V> t) {
            TreeNode<K, V> tp = t.parent;
            TreeNode<K, V> tl = t.left;
            TreeNode<K, V> tr = t.right;
            TreeNode<K, V> tb = t.prev;
            TreeNode<K, V> tn = (TreeNode) t.next;
            if (tb != null && tb.next != t) {
                return false;
            }
            if (tn != null && tn.prev != t) {
                return false;
            }
            if (tp != null && t != tp.left && t != tp.right) {
                return false;
            }
            if (tl != null && (tl.parent != t || tl.hash > t.hash)) {
                return false;
            }
            if (tr != null && (tr.parent != t || tr.hash < t.hash)) {
                return false;
            }
            if (t.red && tl != null && tl.red && tr != null && tr.red) {
                return false;
            }
            if (tl != null && !checkInvariants(tl)) {
                return false;
            }
            if (tr != null && !checkInvariants(tr)) {
                return false;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int calculateHashMapCapacity(int numMappings) {
        return (int) Math.ceil(numMappings / 0.75d);
    }

    public static <K, V> HashMap<K, V> newHashMap(int numMappings) {
        if (numMappings < 0) {
            throw new IllegalArgumentException("Negative number of mappings: " + numMappings);
        }
        return new HashMap<>(calculateHashMapCapacity(numMappings));
    }
}
