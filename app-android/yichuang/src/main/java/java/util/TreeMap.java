package java.util;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class TreeMap<K, V> extends AbstractMap<K, V> implements NavigableMap<K, V>, Cloneable, Serializable {
    private static final boolean BLACK = true;
    private static final boolean RED = false;
    private static final Object UNBOUNDED = new Object();
    private static final long serialVersionUID = 919286545866124006L;
    private final Comparator<? super K> comparator;
    private transient NavigableMap<K, V> descendingMap;
    private transient TreeMap<K, V>.EntrySet entrySet;
    private transient int modCount;
    private transient KeySet<K> navigableKeySet;
    private transient TreeMapEntry<K, V> root;
    private transient int size;

    public TreeMap() {
        this.size = 0;
        this.modCount = 0;
        this.comparator = null;
    }

    public TreeMap(Comparator<? super K> comparator) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = comparator;
    }

    public TreeMap(Map<? extends K, ? extends V> m) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = null;
        putAll(m);
    }

    public TreeMap(SortedMap<K, ? extends V> m) {
        this.size = 0;
        this.modCount = 0;
        this.comparator = m.comparator();
        try {
            buildFromSorted(m.size(), m.entrySet().iterator(), null, null);
        } catch (IOException | ClassNotFoundException e) {
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object key) {
        return getEntry(key) != null ? BLACK : RED;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        for (TreeMapEntry<K, V> e = getFirstEntry(); e != null; e = successor(e)) {
            if (valEquals(value, e.value)) {
                return BLACK;
            }
        }
        return RED;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        TreeMapEntry<K, V> p = getEntry(key);
        if (p == null) {
            return null;
        }
        return p.value;
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return this.comparator;
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return (K) key(getFirstEntry());
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return (K) key(getLastEntry());
    }

    @Override // java.util.SortedMap, java.util.SequencedMap
    public V putFirst(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SortedMap, java.util.SequencedMap
    public V putLast(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        int mapSize = map.size();
        if (this.size == 0 && mapSize != 0 && (map instanceof SortedMap) && Objects.equals(this.comparator, ((SortedMap) map).comparator())) {
            this.modCount++;
            try {
                buildFromSorted(mapSize, map.entrySet().iterator(), null, null);
                return;
            } catch (IOException | ClassNotFoundException e) {
                return;
            }
        }
        super.putAll(map);
    }

    final TreeMapEntry<K, V> getEntry(Object key) {
        if (this.comparator != null) {
            return getEntryUsingComparator(key);
        }
        Objects.requireNonNull(key);
        Comparable<? super K> k = (Comparable) key;
        TreeMapEntry<K, V> p = this.root;
        while (p != null) {
            int cmp = k.compareTo(p.key);
            if (cmp < 0) {
                p = p.left;
            } else if (cmp > 0) {
                p = p.right;
            } else {
                return p;
            }
        }
        return null;
    }

    final TreeMapEntry<K, V> getEntryUsingComparator(Object obj) {
        Comparator<? super K> comparator = this.comparator;
        if (comparator != null) {
            TreeMapEntry<K, V> treeMapEntry = this.root;
            while (treeMapEntry != null) {
                int compare = comparator.compare(obj, treeMapEntry.key);
                if (compare < 0) {
                    treeMapEntry = treeMapEntry.left;
                } else if (compare > 0) {
                    treeMapEntry = treeMapEntry.right;
                } else {
                    return treeMapEntry;
                }
            }
            return null;
        }
        return null;
    }

    final TreeMapEntry<K, V> getCeilingEntry(K key) {
        TreeMapEntry<K, V> p = this.root;
        while (p != null) {
            int cmp = compare(key, p.key);
            if (cmp < 0) {
                if (p.left != null) {
                    p = p.left;
                } else {
                    return p;
                }
            } else if (cmp > 0) {
                if (p.right != null) {
                    p = p.right;
                } else {
                    TreeMapEntry<K, V> parent = p.parent;
                    TreeMapEntry<K, V> ch = p;
                    while (parent != null && ch == parent.right) {
                        ch = parent;
                        parent = parent.parent;
                    }
                    return parent;
                }
            } else {
                return p;
            }
        }
        return null;
    }

    final TreeMapEntry<K, V> getFloorEntry(K key) {
        TreeMapEntry<K, V> p = this.root;
        while (p != null) {
            int cmp = compare(key, p.key);
            if (cmp > 0) {
                if (p.right != null) {
                    p = p.right;
                } else {
                    return p;
                }
            } else if (cmp < 0) {
                if (p.left != null) {
                    p = p.left;
                } else {
                    TreeMapEntry<K, V> parent = p.parent;
                    TreeMapEntry<K, V> ch = p;
                    while (parent != null && ch == parent.left) {
                        ch = parent;
                        parent = parent.parent;
                    }
                    return parent;
                }
            } else {
                return p;
            }
        }
        return null;
    }

    final TreeMapEntry<K, V> getHigherEntry(K key) {
        TreeMapEntry<K, V> p = this.root;
        while (p != null) {
            int cmp = compare(key, p.key);
            if (cmp < 0) {
                if (p.left != null) {
                    p = p.left;
                } else {
                    return p;
                }
            } else if (p.right != null) {
                p = p.right;
            } else {
                TreeMapEntry<K, V> parent = p.parent;
                TreeMapEntry<K, V> ch = p;
                while (parent != null && ch == parent.right) {
                    ch = parent;
                    parent = parent.parent;
                }
                return parent;
            }
        }
        return null;
    }

    final TreeMapEntry<K, V> getLowerEntry(K key) {
        TreeMapEntry<K, V> p = this.root;
        while (p != null) {
            int cmp = compare(key, p.key);
            if (cmp > 0) {
                if (p.right != null) {
                    p = p.right;
                } else {
                    return p;
                }
            } else if (p.left != null) {
                p = p.left;
            } else {
                TreeMapEntry<K, V> parent = p.parent;
                TreeMapEntry<K, V> ch = p;
                while (parent != null && ch == parent.left) {
                    ch = parent;
                    parent = parent.parent;
                }
                return parent;
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        return put(key, value, BLACK);
    }

    @Override // java.util.Map
    public V putIfAbsent(K key, V value) {
        return put(key, value, RED);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0060 A[RETURN] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public V computeIfAbsent(K r7, java.util.function.Function<? super K, ? extends V> r8) {
        /*
            r6 = this;
            java.util.Objects.requireNonNull(r8)
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r6.root
            r1 = 0
            if (r0 != 0) goto L13
            java.lang.Object r2 = r6.callMappingFunctionWithCheck(r7, r8)
            if (r2 == 0) goto L12
            r6.addEntryToEmptyMap(r7, r2)
            return r2
        L12:
            return r1
        L13:
            java.util.Comparator<? super K> r2 = r6.comparator
            if (r2 == 0) goto L37
        L17:
            r3 = r0
            K r4 = r0.key
            int r4 = r2.compare(r7, r4)
            if (r4 >= 0) goto L23
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.left
            goto L27
        L23:
            if (r4 <= 0) goto L2a
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.right
        L27:
            if (r0 != 0) goto L17
            goto L51
        L2a:
            V r1 = r0.value
            if (r1 != 0) goto L34
            java.lang.Object r1 = r6.callMappingFunctionWithCheck(r7, r8)
            r0.value = r1
        L34:
            V r1 = r0.value
            return r1
        L37:
            java.util.Objects.requireNonNull(r7)
            r3 = r7
            java.lang.Comparable r3 = (java.lang.Comparable) r3
        L3d:
            r4 = r0
            K r5 = r0.key
            int r5 = r3.compareTo(r5)
            if (r5 >= 0) goto L49
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.left
            goto L4d
        L49:
            if (r5 <= 0) goto L61
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.right
        L4d:
            if (r0 != 0) goto L3d
            r3 = r4
            r4 = r5
        L51:
            java.lang.Object r5 = r6.callMappingFunctionWithCheck(r7, r8)
            if (r5 == 0) goto L60
            if (r4 >= 0) goto L5b
            r1 = 1
            goto L5c
        L5b:
            r1 = 0
        L5c:
            r6.addEntry(r7, r5, r3, r1)
            return r5
        L60:
            return r1
        L61:
            V r1 = r0.value
            if (r1 != 0) goto L6b
            java.lang.Object r1 = r6.callMappingFunctionWithCheck(r7, r8)
            r0.value = r1
        L6b:
            V r1 = r0.value
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.TreeMap.computeIfAbsent(java.lang.Object, java.util.function.Function):java.lang.Object");
    }

    @Override // java.util.Map
    public V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        Objects.requireNonNull(remappingFunction);
        TreeMapEntry<K, V> oldEntry = getEntry(key);
        if (oldEntry != null && oldEntry.value != null) {
            return remapValue(oldEntry, key, remappingFunction);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058 A[RETURN] */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public V compute(K r7, java.util.function.BiFunction<? super K, ? super V, ? extends V> r8) {
        /*
            r6 = this;
            java.util.Objects.requireNonNull(r8)
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r6.root
            r1 = 0
            if (r0 != 0) goto L13
            java.lang.Object r2 = r6.callRemappingFunctionWithCheck(r7, r1, r8)
            if (r2 == 0) goto L12
            r6.addEntryToEmptyMap(r7, r2)
            return r2
        L12:
            return r1
        L13:
            java.util.Comparator<? super K> r2 = r6.comparator
            if (r2 == 0) goto L2f
        L17:
            r3 = r0
            K r4 = r0.key
            int r4 = r2.compare(r7, r4)
            if (r4 >= 0) goto L23
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.left
            goto L27
        L23:
            if (r4 <= 0) goto L2a
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.right
        L27:
            if (r0 != 0) goto L17
            goto L49
        L2a:
            java.lang.Object r1 = r6.remapValue(r0, r7, r8)
            return r1
        L2f:
            java.util.Objects.requireNonNull(r7)
            r3 = r7
            java.lang.Comparable r3 = (java.lang.Comparable) r3
        L35:
            r4 = r0
            K r5 = r0.key
            int r5 = r3.compareTo(r5)
            if (r5 >= 0) goto L41
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.left
            goto L45
        L41:
            if (r5 <= 0) goto L59
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.right
        L45:
            if (r0 != 0) goto L35
            r3 = r4
            r4 = r5
        L49:
            java.lang.Object r5 = r6.callRemappingFunctionWithCheck(r7, r1, r8)
            if (r5 == 0) goto L58
            if (r4 >= 0) goto L53
            r1 = 1
            goto L54
        L53:
            r1 = 0
        L54:
            r6.addEntry(r7, r5, r3, r1)
            return r5
        L58:
            return r1
        L59:
            java.lang.Object r1 = r6.remapValue(r0, r7, r8)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.TreeMap.compute(java.lang.Object, java.util.function.BiFunction):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0048  */
    @Override // java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public V merge(K r7, V r8, java.util.function.BiFunction<? super V, ? super V, ? extends V> r9) {
        /*
            r6 = this;
            java.util.Objects.requireNonNull(r9)
            java.util.Objects.requireNonNull(r8)
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r6.root
            if (r0 != 0) goto Le
            r6.addEntryToEmptyMap(r7, r8)
            return r8
        Le:
            java.util.Comparator<? super K> r1 = r6.comparator
            if (r1 == 0) goto L2a
        L12:
            r2 = r0
            K r3 = r0.key
            int r3 = r1.compare(r7, r3)
            if (r3 >= 0) goto L1e
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.left
            goto L22
        L1e:
            if (r3 <= 0) goto L25
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.right
        L22:
            if (r0 != 0) goto L12
            goto L44
        L25:
            java.lang.Object r4 = r6.mergeValue(r0, r8, r9)
            return r4
        L2a:
            java.util.Objects.requireNonNull(r7)
            r2 = r7
            java.lang.Comparable r2 = (java.lang.Comparable) r2
        L30:
            r3 = r0
            K r4 = r0.key
            int r4 = r2.compareTo(r4)
            if (r4 >= 0) goto L3c
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.left
            goto L40
        L3c:
            if (r4 <= 0) goto L4d
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.right
        L40:
            if (r0 != 0) goto L30
            r2 = r3
            r3 = r4
        L44:
            if (r3 >= 0) goto L48
            r4 = 1
            goto L49
        L48:
            r4 = 0
        L49:
            r6.addEntry(r7, r8, r2, r4)
            return r8
        L4d:
            java.lang.Object r5 = r6.mergeValue(r0, r8, r9)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.TreeMap.merge(java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object");
    }

    private V callMappingFunctionWithCheck(K key, Function<? super K, ? extends V> mappingFunction) {
        int mc = this.modCount;
        V newValue = mappingFunction.apply(key);
        if (mc != this.modCount) {
            throw new ConcurrentModificationException();
        }
        return newValue;
    }

    private V callRemappingFunctionWithCheck(K key, V oldValue, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        int mc = this.modCount;
        V newValue = remappingFunction.apply(key, oldValue);
        if (mc != this.modCount) {
            throw new ConcurrentModificationException();
        }
        return newValue;
    }

    private void addEntry(K key, V value, TreeMapEntry<K, V> parent, boolean addToLeft) {
        TreeMapEntry<K, V> e = new TreeMapEntry<>(key, value, parent);
        if (addToLeft) {
            parent.left = e;
        } else {
            parent.right = e;
        }
        fixAfterInsertion(e);
        this.size++;
        this.modCount++;
    }

    private void addEntryToEmptyMap(K key, V value) {
        compare(key, key);
        this.root = new TreeMapEntry<>(key, value, null);
        this.size = 1;
        this.modCount++;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private V put(K r7, V r8, boolean r9) {
        /*
            r6 = this;
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r6.root
            r1 = 0
            if (r0 != 0) goto L9
            r6.addEntryToEmptyMap(r7, r8)
            return r1
        L9:
            java.util.Comparator<? super K> r2 = r6.comparator
            if (r2 == 0) goto L29
        Ld:
            r3 = r0
            K r4 = r0.key
            int r4 = r2.compare(r7, r4)
            if (r4 >= 0) goto L19
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.left
            goto L1d
        L19:
            if (r4 <= 0) goto L20
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.right
        L1d:
            if (r0 != 0) goto Ld
            goto L43
        L20:
            V r1 = r0.value
            if (r9 != 0) goto L26
            if (r1 != 0) goto L28
        L26:
            r0.value = r8
        L28:
            return r1
        L29:
            java.util.Objects.requireNonNull(r7)
            r3 = r7
            java.lang.Comparable r3 = (java.lang.Comparable) r3
        L2f:
            r4 = r0
            K r5 = r0.key
            int r5 = r3.compareTo(r5)
            if (r5 >= 0) goto L3b
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.left
            goto L3f
        L3b:
            if (r5 <= 0) goto L4c
            java.util.TreeMap$TreeMapEntry<K, V> r0 = r0.right
        L3f:
            if (r0 != 0) goto L2f
            r3 = r4
            r4 = r5
        L43:
            if (r4 >= 0) goto L47
            r5 = 1
            goto L48
        L47:
            r5 = 0
        L48:
            r6.addEntry(r7, r8, r3, r5)
            return r1
        L4c:
            V r1 = r0.value
            if (r9 != 0) goto L52
            if (r1 != 0) goto L54
        L52:
            r0.value = r8
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: java.util.TreeMap.put(java.lang.Object, java.lang.Object, boolean):java.lang.Object");
    }

    private V remapValue(TreeMapEntry<K, V> t, K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
        V newValue = callRemappingFunctionWithCheck(key, t.value, remappingFunction);
        if (newValue == null) {
            deleteEntry(t);
            return null;
        }
        t.value = newValue;
        return newValue;
    }

    private V mergeValue(TreeMapEntry<K, V> treeMapEntry, V v, BiFunction<? super V, ? super V, ? extends V> biFunction) {
        V v2;
        V v3 = treeMapEntry.value;
        if (treeMapEntry.value == null) {
            v2 = v;
        } else {
            int i = this.modCount;
            V apply = biFunction.apply(v3, v);
            if (i != this.modCount) {
                throw new ConcurrentModificationException();
            }
            v2 = apply;
        }
        if (v2 == null) {
            deleteEntry(treeMapEntry);
            return null;
        }
        treeMapEntry.value = v2;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        TreeMapEntry<K, V> p = getEntry(key);
        if (p == null) {
            return null;
        }
        V oldValue = p.value;
        deleteEntry(p);
        return oldValue;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.modCount++;
        this.size = 0;
        this.root = null;
    }

    @Override // java.util.AbstractMap
    public Object clone() {
        try {
            TreeMap<?, ?> clone = (TreeMap) super.clone();
            clone.root = null;
            clone.size = 0;
            clone.modCount = 0;
            clone.entrySet = null;
            clone.navigableKeySet = null;
            clone.descendingMap = null;
            try {
                clone.buildFromSorted(this.size, entrySet().iterator(), null, null);
            } catch (IOException | ClassNotFoundException e) {
            }
            return clone;
        } catch (CloneNotSupportedException e2) {
            throw new InternalError(e2);
        }
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> firstEntry() {
        return exportEntry(getFirstEntry());
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lastEntry() {
        return exportEntry(getLastEntry());
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> pollFirstEntry() {
        TreeMapEntry<K, V> p = getFirstEntry();
        Map.Entry<K, V> result = exportEntry(p);
        if (p != null) {
            deleteEntry(p);
        }
        return result;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> pollLastEntry() {
        TreeMapEntry<K, V> p = getLastEntry();
        Map.Entry<K, V> result = exportEntry(p);
        if (p != null) {
            deleteEntry(p);
        }
        return result;
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> lowerEntry(K key) {
        return exportEntry(getLowerEntry(key));
    }

    @Override // java.util.NavigableMap
    public K lowerKey(K k) {
        return (K) keyOrNull(getLowerEntry(k));
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> floorEntry(K key) {
        return exportEntry(getFloorEntry(key));
    }

    @Override // java.util.NavigableMap
    public K floorKey(K k) {
        return (K) keyOrNull(getFloorEntry(k));
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> ceilingEntry(K key) {
        return exportEntry(getCeilingEntry(key));
    }

    @Override // java.util.NavigableMap
    public K ceilingKey(K k) {
        return (K) keyOrNull(getCeilingEntry(k));
    }

    @Override // java.util.NavigableMap
    public Map.Entry<K, V> higherEntry(K key) {
        return exportEntry(getHigherEntry(key));
    }

    @Override // java.util.NavigableMap
    public K higherKey(K k) {
        return (K) keyOrNull(getHigherEntry(k));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        return navigableKeySet();
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> navigableKeySet() {
        KeySet<K> nks = this.navigableKeySet;
        if (nks != null) {
            return nks;
        }
        KeySet<K> keySet = new KeySet<>(this);
        this.navigableKeySet = keySet;
        return keySet;
    }

    @Override // java.util.NavigableMap
    public NavigableSet<K> descendingKeySet() {
        return descendingMap().navigableKeySet();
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

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        TreeMap<K, V>.EntrySet es = this.entrySet;
        if (es != null) {
            return es;
        }
        TreeMap<K, V>.EntrySet entrySet = new EntrySet();
        this.entrySet = entrySet;
        return entrySet;
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> descendingMap() {
        NavigableMap<K, V> km = this.descendingMap;
        if (km != null) {
            return km;
        }
        DescendingSubMap descendingSubMap = new DescendingSubMap(this, BLACK, null, BLACK, BLACK, null, BLACK);
        this.descendingMap = descendingSubMap;
        return descendingSubMap;
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
        return new AscendingSubMap(this, RED, fromKey, fromInclusive, RED, toKey, toInclusive);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> headMap(K toKey, boolean inclusive) {
        return new AscendingSubMap(this, BLACK, null, BLACK, RED, toKey, inclusive);
    }

    @Override // java.util.NavigableMap
    public NavigableMap<K, V> tailMap(K fromKey, boolean inclusive) {
        return new AscendingSubMap(this, RED, fromKey, inclusive, BLACK, null, BLACK);
    }

    @Override // java.util.NavigableMap
    public SortedMap<K, V> subMap(K fromKey, K toKey) {
        return subMap(fromKey, BLACK, toKey, RED);
    }

    @Override // java.util.NavigableMap
    public SortedMap<K, V> headMap(K toKey) {
        return headMap(toKey, RED);
    }

    @Override // java.util.NavigableMap
    public SortedMap<K, V> tailMap(K fromKey) {
        return tailMap(fromKey, BLACK);
    }

    @Override // java.util.Map
    public boolean replace(K key, V oldValue, V newValue) {
        TreeMapEntry<K, V> p = getEntry(key);
        if (p != null && Objects.equals(oldValue, p.value)) {
            p.value = newValue;
            return BLACK;
        }
        return RED;
    }

    @Override // java.util.Map
    public V replace(K key, V value) {
        TreeMapEntry<K, V> p = getEntry(key);
        if (p != null) {
            V oldValue = p.value;
            p.value = value;
            return oldValue;
        }
        return null;
    }

    @Override // java.util.Map
    public void forEach(BiConsumer<? super K, ? super V> biConsumer) {
        Objects.requireNonNull(biConsumer);
        int i = this.modCount;
        for (TreeMapEntry<K, V> firstEntry = getFirstEntry(); firstEntry != null; firstEntry = successor(firstEntry)) {
            biConsumer.accept(firstEntry.key, firstEntry.value);
            if (i != this.modCount) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction) {
        Objects.requireNonNull(biFunction);
        int i = this.modCount;
        for (TreeMapEntry<K, V> firstEntry = getFirstEntry(); firstEntry != null; firstEntry = successor(firstEntry)) {
            firstEntry.value = biFunction.apply(firstEntry.key, firstEntry.value);
            if (i != this.modCount) {
                throw new ConcurrentModificationException();
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    class Values extends AbstractCollection<V> {
        Values() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return new ValueIterator(TreeMap.this.getFirstEntry());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return TreeMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return TreeMap.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            for (TreeMapEntry<K, V> e = TreeMap.this.getFirstEntry(); e != null; e = TreeMap.successor(e)) {
                if (TreeMap.valEquals(e.getValue(), o)) {
                    TreeMap.this.deleteEntry(e);
                    return TreeMap.BLACK;
                }
            }
            return TreeMap.RED;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            TreeMap.this.clear();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Spliterator<V> spliterator() {
            return new ValueSpliterator(TreeMap.this, null, null, 0, -1, 0);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator(TreeMap.this.getFirstEntry());
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            if (!(o instanceof Map.Entry)) {
                return TreeMap.RED;
            }
            Map.Entry<?, ?> entry = (Map.Entry) o;
            Object value = entry.getValue();
            TreeMapEntry<K, V> p = TreeMap.this.getEntry(entry.getKey());
            return (p == null || !TreeMap.valEquals(p.getValue(), value)) ? TreeMap.RED : TreeMap.BLACK;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            if (!(o instanceof Map.Entry)) {
                return TreeMap.RED;
            }
            Map.Entry<?, ?> entry = (Map.Entry) o;
            Object value = entry.getValue();
            TreeMapEntry<K, V> p = TreeMap.this.getEntry(entry.getKey());
            if (p == null || !TreeMap.valEquals(p.getValue(), value)) {
                return TreeMap.RED;
            }
            TreeMap.this.deleteEntry(p);
            return TreeMap.BLACK;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return TreeMap.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            TreeMap.this.clear();
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Spliterator<Map.Entry<K, V>> spliterator() {
            return new EntrySpliterator(TreeMap.this, null, null, 0, -1, 0);
        }
    }

    Iterator<K> keyIterator() {
        return new KeyIterator(getFirstEntry());
    }

    Iterator<K> descendingKeyIterator() {
        return new DescendingKeyIterator(getLastEntry());
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class KeySet<E> extends AbstractSet<E> implements NavigableSet<E> {
        private final NavigableMap<E, ?> m;

        KeySet(NavigableMap<E, ?> map) {
            this.m = map;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<E> iterator() {
            if (this.m instanceof TreeMap) {
                return ((TreeMap) this.m).keyIterator();
            }
            return ((NavigableSubMap) this.m).keyIterator();
        }

        @Override // java.util.NavigableSet
        public Iterator<E> descendingIterator() {
            if (this.m instanceof TreeMap) {
                return ((TreeMap) this.m).descendingKeyIterator();
            }
            return ((NavigableSubMap) this.m).descendingKeyIterator();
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
        public void clear() {
            this.m.clear();
        }

        @Override // java.util.NavigableSet
        public E lower(E e) {
            return this.m.lowerKey(e);
        }

        @Override // java.util.NavigableSet
        public E floor(E e) {
            return this.m.floorKey(e);
        }

        @Override // java.util.NavigableSet
        public E ceiling(E e) {
            return this.m.ceilingKey(e);
        }

        @Override // java.util.NavigableSet
        public E higher(E e) {
            return this.m.higherKey(e);
        }

        @Override // java.util.SortedSet
        public E first() {
            return this.m.firstKey();
        }

        @Override // java.util.SortedSet
        public E last() {
            return this.m.lastKey();
        }

        @Override // java.util.SortedSet
        public Comparator<? super E> comparator() {
            return this.m.comparator();
        }

        @Override // java.util.NavigableSet
        public E pollFirst() {
            Map.Entry<E, ?> e = this.m.pollFirstEntry();
            if (e == null) {
                return null;
            }
            return e.getKey();
        }

        @Override // java.util.NavigableSet
        public E pollLast() {
            Map.Entry<E, ?> e = this.m.pollLastEntry();
            if (e == null) {
                return null;
            }
            return e.getKey();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            int oldSize = size();
            this.m.remove(o);
            return size() != oldSize ? TreeMap.BLACK : TreeMap.RED;
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> subSet(E fromElement, boolean fromInclusive, E toElement, boolean toInclusive) {
            return new KeySet(this.m.subMap(fromElement, fromInclusive, toElement, toInclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> headSet(E toElement, boolean inclusive) {
            return new KeySet(this.m.headMap(toElement, inclusive));
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> tailSet(E fromElement, boolean inclusive) {
            return new KeySet(this.m.tailMap(fromElement, inclusive));
        }

        @Override // java.util.NavigableSet
        public SortedSet<E> subSet(E fromElement, E toElement) {
            return subSet(fromElement, TreeMap.BLACK, toElement, TreeMap.RED);
        }

        @Override // java.util.NavigableSet
        public SortedSet<E> headSet(E toElement) {
            return headSet(toElement, TreeMap.RED);
        }

        @Override // java.util.NavigableSet
        public SortedSet<E> tailSet(E fromElement) {
            return tailSet(fromElement, TreeMap.BLACK);
        }

        @Override // java.util.NavigableSet
        public NavigableSet<E> descendingSet() {
            return new KeySet(this.m.descendingMap());
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Spliterator<E> spliterator() {
            return TreeMap.keySpliteratorFor(this.m);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public abstract class PrivateEntryIterator<T> implements Iterator<T> {
        int expectedModCount;
        TreeMapEntry<K, V> lastReturned = null;
        TreeMapEntry<K, V> next;

        PrivateEntryIterator(TreeMapEntry<K, V> first) {
            this.expectedModCount = TreeMap.this.modCount;
            this.next = first;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.next != null ? TreeMap.BLACK : TreeMap.RED;
        }

        final TreeMapEntry<K, V> nextEntry() {
            TreeMapEntry<K, V> e = this.next;
            if (e == null) {
                throw new NoSuchElementException();
            }
            if (TreeMap.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            this.next = TreeMap.successor(e);
            this.lastReturned = e;
            return e;
        }

        final TreeMapEntry<K, V> prevEntry() {
            TreeMapEntry<K, V> e = this.next;
            if (e == null) {
                throw new NoSuchElementException();
            }
            if (TreeMap.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            this.next = TreeMap.predecessor(e);
            this.lastReturned = e;
            return e;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.lastReturned == null) {
                throw new IllegalStateException();
            }
            if (TreeMap.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            if (this.lastReturned.left != null && this.lastReturned.right != null) {
                this.next = this.lastReturned;
            }
            TreeMap.this.deleteEntry(this.lastReturned);
            this.expectedModCount = TreeMap.this.modCount;
            this.lastReturned = null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class EntryIterator extends TreeMap<K, V>.PrivateEntryIterator<Map.Entry<K, V>> {
        EntryIterator(TreeMapEntry<K, V> first) {
            super(first);
        }

        @Override // java.util.Iterator
        public Map.Entry<K, V> next() {
            return nextEntry();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class ValueIterator extends TreeMap<K, V>.PrivateEntryIterator<V> {
        ValueIterator(TreeMapEntry<K, V> first) {
            super(first);
        }

        @Override // java.util.Iterator
        public V next() {
            return nextEntry().value;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class KeyIterator extends TreeMap<K, V>.PrivateEntryIterator<K> {
        KeyIterator(TreeMapEntry<K, V> first) {
            super(first);
        }

        @Override // java.util.Iterator
        public K next() {
            return nextEntry().key;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class DescendingKeyIterator extends TreeMap<K, V>.PrivateEntryIterator<K> {
        DescendingKeyIterator(TreeMapEntry<K, V> first) {
            super(first);
        }

        @Override // java.util.Iterator
        public K next() {
            return prevEntry().key;
        }

        @Override // java.util.TreeMap.PrivateEntryIterator, java.util.Iterator
        public void remove() {
            if (this.lastReturned == null) {
                throw new IllegalStateException();
            }
            if (TreeMap.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            TreeMap.this.deleteEntry(this.lastReturned);
            this.lastReturned = null;
            this.expectedModCount = TreeMap.this.modCount;
        }
    }

    final int compare(Object k1, Object k2) {
        return this.comparator == null ? ((Comparable) k1).compareTo(k2) : this.comparator.compare(k1, k2);
    }

    static final boolean valEquals(Object o1, Object o2) {
        return o1 == null ? o2 == null ? BLACK : RED : o1.equals(o2);
    }

    static <K, V> Map.Entry<K, V> exportEntry(TreeMapEntry<K, V> e) {
        if (e == null) {
            return null;
        }
        return new AbstractMap.SimpleImmutableEntry(e);
    }

    static <K, V> K keyOrNull(TreeMapEntry<K, V> e) {
        if (e == null) {
            return null;
        }
        return e.key;
    }

    static <K> K key(TreeMapEntry<K, ?> e) {
        if (e == null) {
            throw new NoSuchElementException();
        }
        return e.key;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static abstract class NavigableSubMap<K, V> extends AbstractMap<K, V> implements NavigableMap<K, V>, Serializable {
        private static final long serialVersionUID = 2765629423043303731L;
        transient NavigableMap<K, V> descendingMapView;
        transient NavigableSubMap<K, V>.EntrySetView entrySetView;
        final boolean fromStart;
        final K hi;
        final boolean hiInclusive;
        final K lo;
        final boolean loInclusive;
        final TreeMap<K, V> m;
        transient KeySet<K> navigableKeySetView;
        final boolean toEnd;

        abstract Iterator<K> descendingKeyIterator();

        abstract Iterator<K> keyIterator();

        abstract Spliterator<K> keySpliterator();

        abstract TreeMapEntry<K, V> subCeiling(K k);

        abstract TreeMapEntry<K, V> subFloor(K k);

        abstract TreeMapEntry<K, V> subHigher(K k);

        abstract TreeMapEntry<K, V> subHighest();

        abstract TreeMapEntry<K, V> subLower(K k);

        abstract TreeMapEntry<K, V> subLowest();

        NavigableSubMap(TreeMap<K, V> m, boolean fromStart, K lo, boolean loInclusive, boolean toEnd, K hi, boolean hiInclusive) {
            if (!fromStart && !toEnd) {
                if (m.compare(lo, hi) > 0) {
                    throw new IllegalArgumentException("fromKey > toKey");
                }
            } else {
                if (!fromStart) {
                    m.compare(lo, lo);
                }
                if (!toEnd) {
                    m.compare(hi, hi);
                }
            }
            this.m = m;
            this.fromStart = fromStart;
            this.lo = lo;
            this.loInclusive = loInclusive;
            this.toEnd = toEnd;
            this.hi = hi;
            this.hiInclusive = hiInclusive;
        }

        final boolean tooLow(Object key) {
            if (!this.fromStart) {
                int c = this.m.compare(key, this.lo);
                if (c < 0) {
                    return TreeMap.BLACK;
                }
                if (c == 0 && !this.loInclusive) {
                    return TreeMap.BLACK;
                }
                return TreeMap.RED;
            }
            return TreeMap.RED;
        }

        final boolean tooHigh(Object key) {
            if (!this.toEnd) {
                int c = this.m.compare(key, this.hi);
                if (c > 0) {
                    return TreeMap.BLACK;
                }
                if (c == 0 && !this.hiInclusive) {
                    return TreeMap.BLACK;
                }
                return TreeMap.RED;
            }
            return TreeMap.RED;
        }

        final boolean inRange(Object key) {
            return (tooLow(key) || tooHigh(key)) ? TreeMap.RED : TreeMap.BLACK;
        }

        final boolean inClosedRange(Object key) {
            return ((this.fromStart || this.m.compare(key, this.lo) >= 0) && (this.toEnd || this.m.compare(this.hi, key) >= 0)) ? TreeMap.BLACK : TreeMap.RED;
        }

        final boolean inRange(Object key, boolean inclusive) {
            return inclusive ? inRange(key) : inClosedRange(key);
        }

        final TreeMapEntry<K, V> absLowest() {
            TreeMapEntry<K, V> e;
            if (this.fromStart) {
                e = this.m.getFirstEntry();
            } else {
                e = this.loInclusive ? this.m.getCeilingEntry(this.lo) : this.m.getHigherEntry(this.lo);
            }
            if (e == null || tooHigh(e.key)) {
                return null;
            }
            return e;
        }

        final TreeMapEntry<K, V> absHighest() {
            TreeMapEntry<K, V> e;
            if (this.toEnd) {
                e = this.m.getLastEntry();
            } else {
                e = this.hiInclusive ? this.m.getFloorEntry(this.hi) : this.m.getLowerEntry(this.hi);
            }
            if (e == null || tooLow(e.key)) {
                return null;
            }
            return e;
        }

        final TreeMapEntry<K, V> absCeiling(K key) {
            if (tooLow(key)) {
                return absLowest();
            }
            TreeMapEntry<K, V> e = this.m.getCeilingEntry(key);
            if (e == null || tooHigh(e.key)) {
                return null;
            }
            return e;
        }

        final TreeMapEntry<K, V> absHigher(K key) {
            if (tooLow(key)) {
                return absLowest();
            }
            TreeMapEntry<K, V> e = this.m.getHigherEntry(key);
            if (e == null || tooHigh(e.key)) {
                return null;
            }
            return e;
        }

        final TreeMapEntry<K, V> absFloor(K key) {
            if (tooHigh(key)) {
                return absHighest();
            }
            TreeMapEntry<K, V> e = this.m.getFloorEntry(key);
            if (e == null || tooLow(e.key)) {
                return null;
            }
            return e;
        }

        final TreeMapEntry<K, V> absLower(K key) {
            if (tooHigh(key)) {
                return absHighest();
            }
            TreeMapEntry<K, V> e = this.m.getLowerEntry(key);
            if (e == null || tooLow(e.key)) {
                return null;
            }
            return e;
        }

        final TreeMapEntry<K, V> absHighFence() {
            if (this.toEnd) {
                return null;
            }
            if (this.hiInclusive) {
                return this.m.getHigherEntry(this.hi);
            }
            return this.m.getCeilingEntry(this.hi);
        }

        final TreeMapEntry<K, V> absLowFence() {
            if (this.fromStart) {
                return null;
            }
            if (this.loInclusive) {
                return this.m.getLowerEntry(this.lo);
            }
            return this.m.getFloorEntry(this.lo);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return (this.fromStart && this.toEnd) ? this.m.isEmpty() : entrySet().isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return (this.fromStart && this.toEnd) ? this.m.size() : entrySet().size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final boolean containsKey(Object key) {
            return (inRange(key) && this.m.containsKey(key)) ? TreeMap.BLACK : TreeMap.RED;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final V put(K key, V value) {
            if (!inRange(key)) {
                throw new IllegalArgumentException("key out of range");
            }
            return this.m.put(key, value);
        }

        @Override // java.util.Map
        public V putIfAbsent(K key, V value) {
            if (!inRange(key)) {
                throw new IllegalArgumentException("key out of range");
            }
            return this.m.putIfAbsent(key, value);
        }

        @Override // java.util.Map
        public V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
            if (!inRange(key)) {
                throw new IllegalArgumentException("key out of range");
            }
            return this.m.merge(key, value, remappingFunction);
        }

        @Override // java.util.Map
        public V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) {
            if (!inRange(key)) {
                if (mappingFunction.apply(key) == null) {
                    return null;
                }
                throw new IllegalArgumentException("key out of range");
            }
            return this.m.computeIfAbsent(key, mappingFunction);
        }

        @Override // java.util.Map
        public V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
            if (!inRange(key)) {
                if (remappingFunction.apply(key, null) == null) {
                    return null;
                }
                throw new IllegalArgumentException("key out of range");
            }
            return this.m.compute(key, remappingFunction);
        }

        @Override // java.util.Map
        public V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
            if (inRange(key)) {
                return this.m.computeIfPresent(key, remappingFunction);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final V get(Object key) {
            if (inRange(key)) {
                return this.m.get(key);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final V remove(Object key) {
            if (inRange(key)) {
                return this.m.remove(key);
            }
            return null;
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> ceilingEntry(K key) {
            return TreeMap.exportEntry(subCeiling(key));
        }

        @Override // java.util.NavigableMap
        public final K ceilingKey(K k) {
            return (K) TreeMap.keyOrNull(subCeiling(k));
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> higherEntry(K key) {
            return TreeMap.exportEntry(subHigher(key));
        }

        @Override // java.util.NavigableMap
        public final K higherKey(K k) {
            return (K) TreeMap.keyOrNull(subHigher(k));
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> floorEntry(K key) {
            return TreeMap.exportEntry(subFloor(key));
        }

        @Override // java.util.NavigableMap
        public final K floorKey(K k) {
            return (K) TreeMap.keyOrNull(subFloor(k));
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> lowerEntry(K key) {
            return TreeMap.exportEntry(subLower(key));
        }

        @Override // java.util.NavigableMap
        public final K lowerKey(K k) {
            return (K) TreeMap.keyOrNull(subLower(k));
        }

        @Override // java.util.SortedMap
        public final K firstKey() {
            return (K) TreeMap.key(subLowest());
        }

        @Override // java.util.SortedMap
        public final K lastKey() {
            return (K) TreeMap.key(subHighest());
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> firstEntry() {
            return TreeMap.exportEntry(subLowest());
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> lastEntry() {
            return TreeMap.exportEntry(subHighest());
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> pollFirstEntry() {
            TreeMapEntry<K, V> e = subLowest();
            Map.Entry<K, V> result = TreeMap.exportEntry(e);
            if (e != null) {
                this.m.deleteEntry(e);
            }
            return result;
        }

        @Override // java.util.NavigableMap
        public final Map.Entry<K, V> pollLastEntry() {
            TreeMapEntry<K, V> e = subHighest();
            Map.Entry<K, V> result = TreeMap.exportEntry(e);
            if (e != null) {
                this.m.deleteEntry(e);
            }
            return result;
        }

        @Override // java.util.NavigableMap
        public final NavigableSet<K> navigableKeySet() {
            KeySet<K> nksv = this.navigableKeySetView;
            if (nksv != null) {
                return nksv;
            }
            KeySet<K> keySet = new KeySet<>(this);
            this.navigableKeySetView = keySet;
            return keySet;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final Set<K> keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public NavigableSet<K> descendingKeySet() {
            return descendingMap().navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public final SortedMap<K, V> subMap(K fromKey, K toKey) {
            return subMap(fromKey, TreeMap.BLACK, toKey, TreeMap.RED);
        }

        @Override // java.util.NavigableMap
        public final SortedMap<K, V> headMap(K toKey) {
            return headMap(toKey, TreeMap.RED);
        }

        @Override // java.util.NavigableMap
        public final SortedMap<K, V> tailMap(K fromKey) {
            return tailMap(fromKey, TreeMap.BLACK);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public abstract class EntrySetView extends AbstractSet<Map.Entry<K, V>> {
            private transient int size = -1;
            private transient int sizeModCount;

            EntrySetView() {
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                if (NavigableSubMap.this.fromStart && NavigableSubMap.this.toEnd) {
                    return NavigableSubMap.this.m.size();
                }
                if (this.size == -1 || this.sizeModCount != ((TreeMap) NavigableSubMap.this.m).modCount) {
                    this.sizeModCount = ((TreeMap) NavigableSubMap.this.m).modCount;
                    this.size = 0;
                    Iterator<?> i = iterator();
                    while (i.hasNext()) {
                        this.size++;
                        i.next();
                    }
                }
                return this.size;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean isEmpty() {
                TreeMapEntry<K, V> n = NavigableSubMap.this.absLowest();
                return (n == null || NavigableSubMap.this.tooHigh(n.key)) ? TreeMap.BLACK : TreeMap.RED;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                TreeMapEntry<K, V> entry;
                if (!(o instanceof Map.Entry)) {
                    return TreeMap.RED;
                }
                Map.Entry<?, ?> entry2 = (Map.Entry) o;
                Object key = entry2.getKey();
                return (NavigableSubMap.this.inRange(key) && (entry = NavigableSubMap.this.m.getEntry(key)) != null && TreeMap.valEquals(entry.getValue(), entry2.getValue())) ? TreeMap.BLACK : TreeMap.RED;
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                TreeMapEntry<K, V> node;
                if (!(o instanceof Map.Entry)) {
                    return TreeMap.RED;
                }
                Map.Entry<?, ?> entry = (Map.Entry) o;
                Object key = entry.getKey();
                if (!NavigableSubMap.this.inRange(key) || (node = NavigableSubMap.this.m.getEntry(key)) == null || !TreeMap.valEquals(node.getValue(), entry.getValue())) {
                    return TreeMap.RED;
                }
                NavigableSubMap.this.m.deleteEntry(node);
                return TreeMap.BLACK;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        public abstract class SubMapIterator<T> implements Iterator<T> {
            int expectedModCount;
            final Object fenceKey;
            TreeMapEntry<K, V> lastReturned = null;
            TreeMapEntry<K, V> next;

            SubMapIterator(TreeMapEntry<K, V> first, TreeMapEntry<K, V> fence) {
                this.expectedModCount = ((TreeMap) NavigableSubMap.this.m).modCount;
                this.next = first;
                this.fenceKey = fence == null ? TreeMap.UNBOUNDED : fence.key;
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return (this.next == null || this.next.key == this.fenceKey) ? TreeMap.RED : TreeMap.BLACK;
            }

            final TreeMapEntry<K, V> nextEntry() {
                TreeMapEntry<K, V> e = this.next;
                if (e == null || e.key == this.fenceKey) {
                    throw new NoSuchElementException();
                }
                if (((TreeMap) NavigableSubMap.this.m).modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
                this.next = TreeMap.successor(e);
                this.lastReturned = e;
                return e;
            }

            final TreeMapEntry<K, V> prevEntry() {
                TreeMapEntry<K, V> e = this.next;
                if (e == null || e.key == this.fenceKey) {
                    throw new NoSuchElementException();
                }
                if (((TreeMap) NavigableSubMap.this.m).modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
                this.next = TreeMap.predecessor(e);
                this.lastReturned = e;
                return e;
            }

            final void removeAscending() {
                if (this.lastReturned == null) {
                    throw new IllegalStateException();
                }
                if (((TreeMap) NavigableSubMap.this.m).modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
                if (this.lastReturned.left != null && this.lastReturned.right != null) {
                    this.next = this.lastReturned;
                }
                NavigableSubMap.this.m.deleteEntry(this.lastReturned);
                this.lastReturned = null;
                this.expectedModCount = ((TreeMap) NavigableSubMap.this.m).modCount;
            }

            final void removeDescending() {
                if (this.lastReturned == null) {
                    throw new IllegalStateException();
                }
                if (((TreeMap) NavigableSubMap.this.m).modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
                NavigableSubMap.this.m.deleteEntry(this.lastReturned);
                this.lastReturned = null;
                this.expectedModCount = ((TreeMap) NavigableSubMap.this.m).modCount;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        final class SubMapEntryIterator extends NavigableSubMap<K, V>.SubMapIterator<Map.Entry<K, V>> {
            SubMapEntryIterator(TreeMapEntry<K, V> first, TreeMapEntry<K, V> fence) {
                super(first, fence);
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                return nextEntry();
            }

            @Override // java.util.Iterator
            public void remove() {
                removeAscending();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        final class DescendingSubMapEntryIterator extends NavigableSubMap<K, V>.SubMapIterator<Map.Entry<K, V>> {
            DescendingSubMapEntryIterator(TreeMapEntry<K, V> last, TreeMapEntry<K, V> fence) {
                super(last, fence);
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                return prevEntry();
            }

            @Override // java.util.Iterator
            public void remove() {
                removeDescending();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        final class SubMapKeyIterator extends NavigableSubMap<K, V>.SubMapIterator<K> implements Spliterator<K> {
            SubMapKeyIterator(TreeMapEntry<K, V> first, TreeMapEntry<K, V> fence) {
                super(first, fence);
            }

            @Override // java.util.Iterator
            public K next() {
                return nextEntry().key;
            }

            @Override // java.util.Iterator
            public void remove() {
                removeAscending();
            }

            @Override // java.util.Spliterator
            public Spliterator<K> trySplit() {
                return null;
            }

            @Override // java.util.Iterator
            public void forEachRemaining(Consumer<? super K> consumer) {
                while (hasNext()) {
                    consumer.accept((Object) next());
                }
            }

            @Override // java.util.Spliterator
            public boolean tryAdvance(Consumer<? super K> consumer) {
                if (hasNext()) {
                    consumer.accept((Object) next());
                    return TreeMap.BLACK;
                }
                return TreeMap.RED;
            }

            @Override // java.util.Spliterator
            public long estimateSize() {
                return Long.MAX_VALUE;
            }

            @Override // java.util.Spliterator
            public int characteristics() {
                return 21;
            }

            @Override // java.util.Spliterator
            public final Comparator<? super K> getComparator() {
                return NavigableSubMap.this.comparator();
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        final class DescendingSubMapKeyIterator extends NavigableSubMap<K, V>.SubMapIterator<K> implements Spliterator<K> {
            DescendingSubMapKeyIterator(TreeMapEntry<K, V> last, TreeMapEntry<K, V> fence) {
                super(last, fence);
            }

            @Override // java.util.Iterator
            public K next() {
                return prevEntry().key;
            }

            @Override // java.util.Iterator
            public void remove() {
                removeDescending();
            }

            @Override // java.util.Spliterator
            public Spliterator<K> trySplit() {
                return null;
            }

            @Override // java.util.Iterator
            public void forEachRemaining(Consumer<? super K> consumer) {
                while (hasNext()) {
                    consumer.accept((Object) next());
                }
            }

            @Override // java.util.Spliterator
            public boolean tryAdvance(Consumer<? super K> consumer) {
                if (hasNext()) {
                    consumer.accept((Object) next());
                    return TreeMap.BLACK;
                }
                return TreeMap.RED;
            }

            @Override // java.util.Spliterator
            public long estimateSize() {
                return Long.MAX_VALUE;
            }

            @Override // java.util.Spliterator
            public int characteristics() {
                return 17;
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class AscendingSubMap<K, V> extends NavigableSubMap<K, V> {
        private static final long serialVersionUID = 912986545866124060L;

        AscendingSubMap(TreeMap<K, V> m, boolean fromStart, K lo, boolean loInclusive, boolean toEnd, K hi, boolean hiInclusive) {
            super(m, fromStart, lo, loInclusive, toEnd, hi, hiInclusive);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return this.m.comparator();
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
            if (!inRange(fromKey, fromInclusive)) {
                throw new IllegalArgumentException("fromKey out of range");
            }
            if (!inRange(toKey, toInclusive)) {
                throw new IllegalArgumentException("toKey out of range");
            }
            return new AscendingSubMap(this.m, TreeMap.RED, fromKey, fromInclusive, TreeMap.RED, toKey, toInclusive);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K toKey, boolean inclusive) {
            if (!inRange(toKey) && (this.toEnd || this.m.compare(toKey, this.hi) != 0 || this.hiInclusive || inclusive)) {
                throw new IllegalArgumentException("toKey out of range");
            }
            return new AscendingSubMap(this.m, this.fromStart, this.lo, this.loInclusive, TreeMap.RED, toKey, inclusive);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K fromKey, boolean inclusive) {
            if (!inRange(fromKey) && (this.fromStart || this.m.compare(fromKey, this.lo) != 0 || this.loInclusive || inclusive)) {
                throw new IllegalArgumentException("fromKey out of range");
            }
            return new AscendingSubMap(this.m, TreeMap.RED, fromKey, inclusive, this.toEnd, this.hi, this.hiInclusive);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            NavigableMap<K, V> mv = this.descendingMapView;
            if (mv != null) {
                return mv;
            }
            DescendingSubMap descendingSubMap = new DescendingSubMap(this.m, this.fromStart, this.lo, this.loInclusive, this.toEnd, this.hi, this.hiInclusive);
            this.descendingMapView = descendingSubMap;
            return descendingSubMap;
        }

        @Override // java.util.TreeMap.NavigableSubMap
        Iterator<K> keyIterator() {
            return new NavigableSubMap.SubMapKeyIterator(absLowest(), absHighFence());
        }

        @Override // java.util.TreeMap.NavigableSubMap
        Spliterator<K> keySpliterator() {
            return new NavigableSubMap.SubMapKeyIterator(absLowest(), absHighFence());
        }

        @Override // java.util.TreeMap.NavigableSubMap
        Iterator<K> descendingKeyIterator() {
            return new NavigableSubMap.DescendingSubMapKeyIterator(absHighest(), absLowFence());
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        final class AscendingEntrySetView extends NavigableSubMap<K, V>.EntrySetView {
            AscendingEntrySetView() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new NavigableSubMap.SubMapEntryIterator(AscendingSubMap.this.absLowest(), AscendingSubMap.this.absHighFence());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            NavigableSubMap<K, V>.EntrySetView es = this.entrySetView;
            if (es != null) {
                return es;
            }
            AscendingEntrySetView ascendingEntrySetView = new AscendingEntrySetView();
            this.entrySetView = ascendingEntrySetView;
            return ascendingEntrySetView;
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subLowest() {
            return absLowest();
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subHighest() {
            return absHighest();
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subCeiling(K key) {
            return absCeiling(key);
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subHigher(K key) {
            return absHigher(key);
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subFloor(K key) {
            return absFloor(key);
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subLower(K key) {
            return absLower(key);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class DescendingSubMap<K, V> extends NavigableSubMap<K, V> {
        private static final long serialVersionUID = 912986545866120460L;
        private final Comparator<? super K> reverseComparator;

        DescendingSubMap(TreeMap<K, V> m, boolean fromStart, K lo, boolean loInclusive, boolean toEnd, K hi, boolean hiInclusive) {
            super(m, fromStart, lo, loInclusive, toEnd, hi, hiInclusive);
            this.reverseComparator = Collections.reverseOrder(((TreeMap) this.m).comparator);
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return this.reverseComparator;
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> subMap(K fromKey, boolean fromInclusive, K toKey, boolean toInclusive) {
            if (!inRange(fromKey, fromInclusive)) {
                throw new IllegalArgumentException("fromKey out of range");
            }
            if (!inRange(toKey, toInclusive)) {
                throw new IllegalArgumentException("toKey out of range");
            }
            return new DescendingSubMap(this.m, TreeMap.RED, toKey, toInclusive, TreeMap.RED, fromKey, fromInclusive);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> headMap(K toKey, boolean inclusive) {
            if (!inRange(toKey) && (this.fromStart || this.m.compare(toKey, this.lo) != 0 || this.loInclusive || inclusive)) {
                throw new IllegalArgumentException("toKey out of range");
            }
            return new DescendingSubMap(this.m, TreeMap.RED, toKey, inclusive, this.toEnd, this.hi, this.hiInclusive);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> tailMap(K fromKey, boolean inclusive) {
            if (!inRange(fromKey) && (this.toEnd || this.m.compare(fromKey, this.hi) != 0 || this.hiInclusive || inclusive)) {
                throw new IllegalArgumentException("fromKey out of range");
            }
            return new DescendingSubMap(this.m, this.fromStart, this.lo, this.loInclusive, TreeMap.RED, fromKey, inclusive);
        }

        @Override // java.util.NavigableMap
        public NavigableMap<K, V> descendingMap() {
            NavigableMap<K, V> mv = this.descendingMapView;
            if (mv != null) {
                return mv;
            }
            AscendingSubMap ascendingSubMap = new AscendingSubMap(this.m, this.fromStart, this.lo, this.loInclusive, this.toEnd, this.hi, this.hiInclusive);
            this.descendingMapView = ascendingSubMap;
            return ascendingSubMap;
        }

        @Override // java.util.TreeMap.NavigableSubMap
        Iterator<K> keyIterator() {
            return new NavigableSubMap.DescendingSubMapKeyIterator(absHighest(), absLowFence());
        }

        @Override // java.util.TreeMap.NavigableSubMap
        Spliterator<K> keySpliterator() {
            return new NavigableSubMap.DescendingSubMapKeyIterator(absHighest(), absLowFence());
        }

        @Override // java.util.TreeMap.NavigableSubMap
        Iterator<K> descendingKeyIterator() {
            return new NavigableSubMap.SubMapKeyIterator(absLowest(), absHighFence());
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
        final class DescendingEntrySetView extends NavigableSubMap<K, V>.EntrySetView {
            DescendingEntrySetView() {
                super();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return new NavigableSubMap.DescendingSubMapEntryIterator(DescendingSubMap.this.absHighest(), DescendingSubMap.this.absLowFence());
            }
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            NavigableSubMap<K, V>.EntrySetView es = this.entrySetView;
            if (es != null) {
                return es;
            }
            DescendingEntrySetView descendingEntrySetView = new DescendingEntrySetView();
            this.entrySetView = descendingEntrySetView;
            return descendingEntrySetView;
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subLowest() {
            return absHighest();
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subHighest() {
            return absLowest();
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subCeiling(K key) {
            return absFloor(key);
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subHigher(K key) {
            return absLower(key);
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subFloor(K key) {
            return absCeiling(key);
        }

        @Override // java.util.TreeMap.NavigableSubMap
        TreeMapEntry<K, V> subLower(K key) {
            return absHigher(key);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class SubMap extends AbstractMap<K, V> implements SortedMap<K, V>, Serializable {
        private static final long serialVersionUID = -6520786458950516097L;
        private K fromKey;
        private K toKey;
        private boolean fromStart = TreeMap.RED;
        private boolean toEnd = TreeMap.RED;

        private SubMap() {
        }

        private Object readResolve() {
            return new AscendingSubMap(TreeMap.this, this.fromStart, this.fromKey, TreeMap.BLACK, this.toEnd, this.toKey, TreeMap.RED);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            throw new InternalError();
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            throw new InternalError();
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            throw new InternalError();
        }

        @Override // java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(K fromKey, K toKey) {
            throw new InternalError();
        }

        @Override // java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(K toKey) {
            throw new InternalError();
        }

        @Override // java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(K fromKey) {
            throw new InternalError();
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            throw new InternalError();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class TreeMapEntry<K, V> implements Map.Entry<K, V> {
        boolean color = TreeMap.BLACK;
        K key;
        TreeMapEntry<K, V> left;
        TreeMapEntry<K, V> parent;
        TreeMapEntry<K, V> right;
        V value;

        TreeMapEntry(K key, V value, TreeMapEntry<K, V> parent) {
            this.key = key;
            this.value = value;
            this.parent = parent;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.key;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.value;
        }

        @Override // java.util.Map.Entry
        public V setValue(V value) {
            V oldValue = this.value;
            this.value = value;
            return oldValue;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object o) {
            if (o instanceof Map.Entry) {
                Map.Entry<?, ?> e = (Map.Entry) o;
                if (TreeMap.valEquals(this.key, e.getKey()) && TreeMap.valEquals(this.value, e.getValue())) {
                    return TreeMap.BLACK;
                }
            }
            return TreeMap.RED;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            int keyHash = this.key == null ? 0 : this.key.hashCode();
            int valueHash = this.value != null ? this.value.hashCode() : 0;
            return keyHash ^ valueHash;
        }

        public String toString() {
            return ((Object) this.key) + "=" + ((Object) this.value);
        }
    }

    final TreeMapEntry<K, V> getFirstEntry() {
        TreeMapEntry<K, V> p = this.root;
        if (p != null) {
            while (p.left != null) {
                p = p.left;
            }
        }
        return p;
    }

    final TreeMapEntry<K, V> getLastEntry() {
        TreeMapEntry<K, V> p = this.root;
        if (p != null) {
            while (p.right != null) {
                p = p.right;
            }
        }
        return p;
    }

    static <K, V> TreeMapEntry<K, V> successor(TreeMapEntry<K, V> t) {
        if (t == null) {
            return null;
        }
        if (t.right != null) {
            TreeMapEntry<K, V> p = t.right;
            while (p.left != null) {
                p = p.left;
            }
            return p;
        }
        TreeMapEntry<K, V> p2 = t.parent;
        TreeMapEntry<K, V> ch = t;
        while (p2 != null && ch == p2.right) {
            ch = p2;
            p2 = p2.parent;
        }
        return p2;
    }

    static <K, V> TreeMapEntry<K, V> predecessor(TreeMapEntry<K, V> t) {
        if (t == null) {
            return null;
        }
        if (t.left != null) {
            TreeMapEntry<K, V> p = t.left;
            while (p.right != null) {
                p = p.right;
            }
            return p;
        }
        TreeMapEntry<K, V> p2 = t.parent;
        TreeMapEntry<K, V> ch = t;
        while (p2 != null && ch == p2.left) {
            ch = p2;
            p2 = p2.parent;
        }
        return p2;
    }

    private static <K, V> boolean colorOf(TreeMapEntry<K, V> p) {
        return p == null ? BLACK : p.color;
    }

    private static <K, V> TreeMapEntry<K, V> parentOf(TreeMapEntry<K, V> p) {
        if (p == null) {
            return null;
        }
        return p.parent;
    }

    private static <K, V> void setColor(TreeMapEntry<K, V> p, boolean c) {
        if (p != null) {
            p.color = c;
        }
    }

    private static <K, V> TreeMapEntry<K, V> leftOf(TreeMapEntry<K, V> p) {
        if (p == null) {
            return null;
        }
        return p.left;
    }

    private static <K, V> TreeMapEntry<K, V> rightOf(TreeMapEntry<K, V> p) {
        if (p == null) {
            return null;
        }
        return p.right;
    }

    private void rotateLeft(TreeMapEntry<K, V> p) {
        if (p != null) {
            TreeMapEntry<K, V> r = p.right;
            p.right = r.left;
            if (r.left != null) {
                r.left.parent = p;
            }
            r.parent = p.parent;
            if (p.parent == null) {
                this.root = r;
            } else if (p.parent.left == p) {
                p.parent.left = r;
            } else {
                p.parent.right = r;
            }
            r.left = p;
            p.parent = r;
        }
    }

    private void rotateRight(TreeMapEntry<K, V> p) {
        if (p != null) {
            TreeMapEntry<K, V> l = p.left;
            p.left = l.right;
            if (l.right != null) {
                l.right.parent = p;
            }
            l.parent = p.parent;
            if (p.parent == null) {
                this.root = l;
            } else if (p.parent.right == p) {
                p.parent.right = l;
            } else {
                p.parent.left = l;
            }
            l.right = p;
            p.parent = l;
        }
    }

    private void fixAfterInsertion(TreeMapEntry<K, V> x) {
        x.color = RED;
        while (x != null && x != this.root && !x.parent.color) {
            if (parentOf(x) == leftOf(parentOf(parentOf(x)))) {
                TreeMapEntry<K, V> y = rightOf(parentOf(parentOf(x)));
                if (!colorOf(y)) {
                    setColor(parentOf(x), BLACK);
                    setColor(y, BLACK);
                    setColor(parentOf(parentOf(x)), RED);
                    x = parentOf(parentOf(x));
                } else {
                    if (x == rightOf(parentOf(x))) {
                        x = parentOf(x);
                        rotateLeft(x);
                    }
                    setColor(parentOf(x), BLACK);
                    setColor(parentOf(parentOf(x)), RED);
                    rotateRight(parentOf(parentOf(x)));
                }
            } else {
                TreeMapEntry<K, V> y2 = leftOf(parentOf(parentOf(x)));
                if (!colorOf(y2)) {
                    setColor(parentOf(x), BLACK);
                    setColor(y2, BLACK);
                    setColor(parentOf(parentOf(x)), RED);
                    x = parentOf(parentOf(x));
                } else {
                    if (x == leftOf(parentOf(x))) {
                        x = parentOf(x);
                        rotateRight(x);
                    }
                    setColor(parentOf(x), BLACK);
                    setColor(parentOf(parentOf(x)), RED);
                    rotateLeft(parentOf(parentOf(x)));
                }
            }
        }
        this.root.color = BLACK;
    }

    public void deleteEntry(TreeMapEntry<K, V> p) {
        this.modCount++;
        this.size--;
        if (p.left != null && p.right != null) {
            TreeMapEntry<K, V> s = successor(p);
            p.key = s.key;
            p.value = s.value;
            p = s;
        }
        TreeMapEntry<K, V> replacement = p.left != null ? p.left : p.right;
        if (replacement != null) {
            replacement.parent = p.parent;
            if (p.parent == null) {
                this.root = replacement;
            } else if (p == p.parent.left) {
                p.parent.left = replacement;
            } else {
                p.parent.right = replacement;
            }
            p.parent = null;
            p.right = null;
            p.left = null;
            if (p.color) {
                fixAfterDeletion(replacement);
                return;
            }
            return;
        }
        if (p.parent == null) {
            this.root = null;
            return;
        }
        if (p.color) {
            fixAfterDeletion(p);
        }
        if (p.parent != null) {
            if (p == p.parent.left) {
                p.parent.left = null;
            } else if (p == p.parent.right) {
                p.parent.right = null;
            }
            p.parent = null;
        }
    }

    private void fixAfterDeletion(TreeMapEntry<K, V> x) {
        while (x != this.root && colorOf(x)) {
            if (x == leftOf(parentOf(x))) {
                TreeMapEntry<K, V> sib = rightOf(parentOf(x));
                if (!colorOf(sib)) {
                    setColor(sib, BLACK);
                    setColor(parentOf(x), RED);
                    rotateLeft(parentOf(x));
                    sib = rightOf(parentOf(x));
                }
                if (colorOf(leftOf(sib)) && colorOf(rightOf(sib))) {
                    setColor(sib, RED);
                    x = parentOf(x);
                } else {
                    if (colorOf(rightOf(sib))) {
                        setColor(leftOf(sib), BLACK);
                        setColor(sib, RED);
                        rotateRight(sib);
                        sib = rightOf(parentOf(x));
                    }
                    setColor(sib, colorOf(parentOf(x)));
                    setColor(parentOf(x), BLACK);
                    setColor(rightOf(sib), BLACK);
                    rotateLeft(parentOf(x));
                    x = this.root;
                }
            } else {
                TreeMapEntry<K, V> sib2 = leftOf(parentOf(x));
                if (!colorOf(sib2)) {
                    setColor(sib2, BLACK);
                    setColor(parentOf(x), RED);
                    rotateRight(parentOf(x));
                    sib2 = leftOf(parentOf(x));
                }
                if (colorOf(rightOf(sib2)) && colorOf(leftOf(sib2))) {
                    setColor(sib2, RED);
                    x = parentOf(x);
                } else {
                    if (colorOf(leftOf(sib2))) {
                        setColor(rightOf(sib2), BLACK);
                        setColor(sib2, RED);
                        rotateLeft(sib2);
                        sib2 = leftOf(parentOf(x));
                    }
                    setColor(sib2, colorOf(parentOf(x)));
                    setColor(parentOf(x), BLACK);
                    setColor(leftOf(sib2), BLACK);
                    rotateRight(parentOf(x));
                    x = this.root;
                }
            }
        }
        setColor(x, BLACK);
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        s.defaultWriteObject();
        s.writeInt(this.size);
        for (Map.Entry<K, V> e : entrySet()) {
            s.writeObject(e.getKey());
            s.writeObject(e.getValue());
        }
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        s.defaultReadObject();
        int size = s.readInt();
        buildFromSorted(size, null, s, null);
    }

    public void readTreeSet(int size, ObjectInputStream s, V defaultVal) throws IOException, ClassNotFoundException {
        buildFromSorted(size, null, s, defaultVal);
    }

    public void addAllForTreeSet(SortedSet<? extends K> set, V defaultVal) {
        try {
            buildFromSorted(set.size(), set.iterator(), null, defaultVal);
        } catch (IOException | ClassNotFoundException e) {
        }
    }

    private void buildFromSorted(int size, Iterator<?> it, ObjectInputStream str, V defaultVal) throws IOException, ClassNotFoundException {
        this.size = size;
        this.root = buildFromSorted(0, 0, size - 1, computeRedLevel(size), it, str, defaultVal);
    }

    private final TreeMapEntry<K, V> buildFromSorted(int level, int lo, int hi, int redLevel, Iterator<?> it, ObjectInputStream str, V defaultVal) throws IOException, ClassNotFoundException {
        Object readObject;
        Object obj;
        if (hi < lo) {
            return null;
        }
        int mid = (lo + hi) >>> 1;
        TreeMapEntry<K, V> left = null;
        if (lo < mid) {
            left = buildFromSorted(level + 1, lo, mid - 1, redLevel, it, str, defaultVal);
        }
        if (it != null) {
            if (defaultVal == null) {
                Map.Entry<?, ?> entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                readObject = entry.getValue();
                obj = key;
            } else {
                readObject = defaultVal;
                obj = it.next();
            }
        } else {
            Object readObject2 = str.readObject();
            readObject = defaultVal != null ? defaultVal : str.readObject();
            obj = readObject2;
        }
        TreeMapEntry<K, V> middle = new TreeMapEntry<>(obj, readObject, null);
        if (level == redLevel) {
            middle.color = RED;
        }
        if (left != null) {
            middle.left = left;
            left.parent = middle;
        }
        if (mid < hi) {
            TreeMapEntry<K, V> right = buildFromSorted(level + 1, mid + 1, hi, redLevel, it, str, defaultVal);
            middle.right = right;
            right.parent = middle;
        }
        return middle;
    }

    private static int computeRedLevel(int size) {
        return 31 - Integer.numberOfLeadingZeros(size + 1);
    }

    public static <K> Spliterator<K> keySpliteratorFor(NavigableMap<K, ?> m) {
        if (m instanceof TreeMap) {
            TreeMap<K, Object> t = (TreeMap) m;
            return t.keySpliterator();
        }
        if (m instanceof DescendingSubMap) {
            DescendingSubMap<K, ?> dm = (DescendingSubMap) m;
            TreeMap<K, V> treeMap = dm.m;
            if (dm == ((TreeMap) treeMap).descendingMap) {
                return treeMap.descendingKeySpliterator();
            }
        }
        NavigableSubMap<K, ?> sm = (NavigableSubMap) m;
        return sm.keySpliterator();
    }

    final Spliterator<K> keySpliterator() {
        return new KeySpliterator(this, null, null, 0, -1, 0);
    }

    final Spliterator<K> descendingKeySpliterator() {
        return new DescendingKeySpliterator(this, null, null, 0, -2, 0);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class TreeMapSpliterator<K, V> {
        TreeMapEntry<K, V> current;
        int est;
        int expectedModCount;
        TreeMapEntry<K, V> fence;
        int side;
        final TreeMap<K, V> tree;

        TreeMapSpliterator(TreeMap<K, V> tree, TreeMapEntry<K, V> origin, TreeMapEntry<K, V> fence, int side, int est, int expectedModCount) {
            this.tree = tree;
            this.current = origin;
            this.fence = fence;
            this.side = side;
            this.est = est;
            this.expectedModCount = expectedModCount;
        }

        final int getEstimate() {
            int s = this.est;
            if (s >= 0) {
                return s;
            }
            TreeMap<K, V> t = this.tree;
            if (t != null) {
                this.current = s == -1 ? t.getFirstEntry() : t.getLastEntry();
                int s2 = ((TreeMap) t).size;
                this.est = s2;
                this.expectedModCount = ((TreeMap) t).modCount;
                return s2;
            }
            this.est = 0;
            return 0;
        }

        public final long estimateSize() {
            return getEstimate();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class KeySpliterator<K, V> extends TreeMapSpliterator<K, V> implements Spliterator<K> {
        KeySpliterator(TreeMap<K, V> tree, TreeMapEntry<K, V> origin, TreeMapEntry<K, V> fence, int side, int est, int expectedModCount) {
            super(tree, origin, fence, side, est, expectedModCount);
        }

        @Override // java.util.Spliterator
        public KeySpliterator<K, V> trySplit() {
            TreeMapEntry<K, V> treeMapEntry;
            if (this.est < 0) {
                getEstimate();
            }
            int d = this.side;
            TreeMapEntry<K, V> e = this.current;
            TreeMapEntry<K, V> f = this.fence;
            if (e == null || e == f) {
                treeMapEntry = null;
            } else if (d == 0) {
                treeMapEntry = ((TreeMap) this.tree).root;
            } else if (d > 0) {
                treeMapEntry = e.right;
            } else {
                treeMapEntry = (d >= 0 || f == null) ? null : f.left;
            }
            TreeMapEntry<K, V> s = treeMapEntry;
            if (s == null || s == e || s == f || this.tree.compare(e.key, s.key) >= 0) {
                return null;
            }
            this.side = 1;
            TreeMap<K, V> treeMap = this.tree;
            this.current = s;
            int i = this.est >>> 1;
            this.est = i;
            return new KeySpliterator<>(treeMap, e, s, -1, i, this.expectedModCount);
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super K> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            if (this.est < 0) {
                getEstimate();
            }
            TreeMapEntry<K, V> treeMapEntry = this.fence;
            TreeMapEntry<K, V> treeMapEntry2 = this.current;
            TreeMapEntry<K, V> treeMapEntry3 = treeMapEntry2;
            if (treeMapEntry2 != null && treeMapEntry3 != treeMapEntry) {
                this.current = treeMapEntry;
                do {
                    consumer.accept(treeMapEntry3.key);
                    TreeMapEntry<K, V> treeMapEntry4 = treeMapEntry3.right;
                    TreeMapEntry<K, V> treeMapEntry5 = treeMapEntry4;
                    if (treeMapEntry4 == null) {
                        while (true) {
                            TreeMapEntry<K, V> treeMapEntry6 = treeMapEntry3.parent;
                            treeMapEntry5 = treeMapEntry6;
                            if (treeMapEntry6 == null || treeMapEntry3 != treeMapEntry5.right) {
                                break;
                            } else {
                                treeMapEntry3 = treeMapEntry5;
                            }
                        }
                    } else {
                        while (true) {
                            TreeMapEntry<K, V> treeMapEntry7 = treeMapEntry5.left;
                            if (treeMapEntry7 == null) {
                                break;
                            } else {
                                treeMapEntry5 = treeMapEntry7;
                            }
                        }
                    }
                    treeMapEntry3 = treeMapEntry5;
                    if (treeMapEntry5 == null) {
                        break;
                    }
                } while (treeMapEntry3 != treeMapEntry);
                if (((TreeMap) this.tree).modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super K> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            if (this.est < 0) {
                getEstimate();
            }
            TreeMapEntry<K, V> treeMapEntry = this.current;
            if (treeMapEntry == null || treeMapEntry == this.fence) {
                return TreeMap.RED;
            }
            this.current = TreeMap.successor(treeMapEntry);
            consumer.accept(treeMapEntry.key);
            if (((TreeMap) this.tree).modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            return TreeMap.BLACK;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return (this.side == 0 ? 64 : 0) | 1 | 4 | 16;
        }

        @Override // java.util.Spliterator
        public final Comparator<? super K> getComparator() {
            return ((TreeMap) this.tree).comparator;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class DescendingKeySpliterator<K, V> extends TreeMapSpliterator<K, V> implements Spliterator<K> {
        DescendingKeySpliterator(TreeMap<K, V> tree, TreeMapEntry<K, V> origin, TreeMapEntry<K, V> fence, int side, int est, int expectedModCount) {
            super(tree, origin, fence, side, est, expectedModCount);
        }

        @Override // java.util.Spliterator
        public DescendingKeySpliterator<K, V> trySplit() {
            TreeMapEntry<K, V> treeMapEntry;
            if (this.est < 0) {
                getEstimate();
            }
            int d = this.side;
            TreeMapEntry<K, V> e = this.current;
            TreeMapEntry<K, V> f = this.fence;
            if (e == null || e == f) {
                treeMapEntry = null;
            } else if (d == 0) {
                treeMapEntry = ((TreeMap) this.tree).root;
            } else if (d < 0) {
                treeMapEntry = e.left;
            } else {
                treeMapEntry = (d <= 0 || f == null) ? null : f.right;
            }
            TreeMapEntry<K, V> s = treeMapEntry;
            if (s == null || s == e || s == f || this.tree.compare(e.key, s.key) <= 0) {
                return null;
            }
            this.side = 1;
            TreeMap<K, V> treeMap = this.tree;
            this.current = s;
            int i = this.est >>> 1;
            this.est = i;
            return new DescendingKeySpliterator<>(treeMap, e, s, -1, i, this.expectedModCount);
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super K> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            if (this.est < 0) {
                getEstimate();
            }
            TreeMapEntry<K, V> treeMapEntry = this.fence;
            TreeMapEntry<K, V> treeMapEntry2 = this.current;
            TreeMapEntry<K, V> treeMapEntry3 = treeMapEntry2;
            if (treeMapEntry2 != null && treeMapEntry3 != treeMapEntry) {
                this.current = treeMapEntry;
                do {
                    consumer.accept(treeMapEntry3.key);
                    TreeMapEntry<K, V> treeMapEntry4 = treeMapEntry3.left;
                    TreeMapEntry<K, V> treeMapEntry5 = treeMapEntry4;
                    if (treeMapEntry4 == null) {
                        while (true) {
                            TreeMapEntry<K, V> treeMapEntry6 = treeMapEntry3.parent;
                            treeMapEntry5 = treeMapEntry6;
                            if (treeMapEntry6 == null || treeMapEntry3 != treeMapEntry5.left) {
                                break;
                            } else {
                                treeMapEntry3 = treeMapEntry5;
                            }
                        }
                    } else {
                        while (true) {
                            TreeMapEntry<K, V> treeMapEntry7 = treeMapEntry5.right;
                            if (treeMapEntry7 == null) {
                                break;
                            } else {
                                treeMapEntry5 = treeMapEntry7;
                            }
                        }
                    }
                    treeMapEntry3 = treeMapEntry5;
                    if (treeMapEntry5 == null) {
                        break;
                    }
                } while (treeMapEntry3 != treeMapEntry);
                if (((TreeMap) this.tree).modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super K> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            if (this.est < 0) {
                getEstimate();
            }
            TreeMapEntry<K, V> treeMapEntry = this.current;
            if (treeMapEntry == null || treeMapEntry == this.fence) {
                return TreeMap.RED;
            }
            this.current = TreeMap.predecessor(treeMapEntry);
            consumer.accept(treeMapEntry.key);
            if (((TreeMap) this.tree).modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            return TreeMap.BLACK;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return (this.side == 0 ? 64 : 0) | 1 | 16;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class ValueSpliterator<K, V> extends TreeMapSpliterator<K, V> implements Spliterator<V> {
        ValueSpliterator(TreeMap<K, V> tree, TreeMapEntry<K, V> origin, TreeMapEntry<K, V> fence, int side, int est, int expectedModCount) {
            super(tree, origin, fence, side, est, expectedModCount);
        }

        @Override // java.util.Spliterator
        public ValueSpliterator<K, V> trySplit() {
            TreeMapEntry<K, V> treeMapEntry;
            if (this.est < 0) {
                getEstimate();
            }
            int d = this.side;
            TreeMapEntry<K, V> e = this.current;
            TreeMapEntry<K, V> f = this.fence;
            if (e == null || e == f) {
                treeMapEntry = null;
            } else if (d == 0) {
                treeMapEntry = ((TreeMap) this.tree).root;
            } else if (d > 0) {
                treeMapEntry = e.right;
            } else {
                treeMapEntry = (d >= 0 || f == null) ? null : f.left;
            }
            TreeMapEntry<K, V> s = treeMapEntry;
            if (s == null || s == e || s == f || this.tree.compare(e.key, s.key) >= 0) {
                return null;
            }
            this.side = 1;
            TreeMap<K, V> treeMap = this.tree;
            this.current = s;
            int i = this.est >>> 1;
            this.est = i;
            return new ValueSpliterator<>(treeMap, e, s, -1, i, this.expectedModCount);
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super V> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            if (this.est < 0) {
                getEstimate();
            }
            TreeMapEntry<K, V> treeMapEntry = this.fence;
            TreeMapEntry<K, V> treeMapEntry2 = this.current;
            TreeMapEntry<K, V> treeMapEntry3 = treeMapEntry2;
            if (treeMapEntry2 != null && treeMapEntry3 != treeMapEntry) {
                this.current = treeMapEntry;
                do {
                    consumer.accept(treeMapEntry3.value);
                    TreeMapEntry<K, V> treeMapEntry4 = treeMapEntry3.right;
                    TreeMapEntry<K, V> treeMapEntry5 = treeMapEntry4;
                    if (treeMapEntry4 == null) {
                        while (true) {
                            TreeMapEntry<K, V> treeMapEntry6 = treeMapEntry3.parent;
                            treeMapEntry5 = treeMapEntry6;
                            if (treeMapEntry6 == null || treeMapEntry3 != treeMapEntry5.right) {
                                break;
                            } else {
                                treeMapEntry3 = treeMapEntry5;
                            }
                        }
                    } else {
                        while (true) {
                            TreeMapEntry<K, V> treeMapEntry7 = treeMapEntry5.left;
                            if (treeMapEntry7 == null) {
                                break;
                            } else {
                                treeMapEntry5 = treeMapEntry7;
                            }
                        }
                    }
                    treeMapEntry3 = treeMapEntry5;
                    if (treeMapEntry5 == null) {
                        break;
                    }
                } while (treeMapEntry3 != treeMapEntry);
                if (((TreeMap) this.tree).modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super V> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            if (this.est < 0) {
                getEstimate();
            }
            TreeMapEntry<K, V> treeMapEntry = this.current;
            if (treeMapEntry == null || treeMapEntry == this.fence) {
                return TreeMap.RED;
            }
            this.current = TreeMap.successor(treeMapEntry);
            consumer.accept(treeMapEntry.value);
            if (((TreeMap) this.tree).modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            return TreeMap.BLACK;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return (this.side == 0 ? 64 : 0) | 16;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static final class EntrySpliterator<K, V> extends TreeMapSpliterator<K, V> implements Spliterator<Map.Entry<K, V>> {
        EntrySpliterator(TreeMap<K, V> tree, TreeMapEntry<K, V> origin, TreeMapEntry<K, V> fence, int side, int est, int expectedModCount) {
            super(tree, origin, fence, side, est, expectedModCount);
        }

        @Override // java.util.Spliterator
        public EntrySpliterator<K, V> trySplit() {
            TreeMapEntry<K, V> treeMapEntry;
            if (this.est < 0) {
                getEstimate();
            }
            int d = this.side;
            TreeMapEntry<K, V> e = this.current;
            TreeMapEntry<K, V> f = this.fence;
            if (e == null || e == f) {
                treeMapEntry = null;
            } else if (d == 0) {
                treeMapEntry = ((TreeMap) this.tree).root;
            } else if (d > 0) {
                treeMapEntry = e.right;
            } else {
                treeMapEntry = (d >= 0 || f == null) ? null : f.left;
            }
            TreeMapEntry<K, V> s = treeMapEntry;
            if (s == null || s == e || s == f || this.tree.compare(e.key, s.key) >= 0) {
                return null;
            }
            this.side = 1;
            TreeMap<K, V> treeMap = this.tree;
            this.current = s;
            int i = this.est >>> 1;
            this.est = i;
            return new EntrySpliterator<>(treeMap, e, s, -1, i, this.expectedModCount);
        }

        @Override // java.util.Spliterator
        public void forEachRemaining(Consumer<? super Map.Entry<K, V>> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            if (this.est < 0) {
                getEstimate();
            }
            TreeMapEntry<K, V> f = this.fence;
            TreeMapEntry<K, V> treeMapEntry = this.current;
            TreeMapEntry<K, V> e = treeMapEntry;
            if (treeMapEntry != null && e != f) {
                this.current = f;
                do {
                    action.accept(e);
                    TreeMapEntry<K, V> treeMapEntry2 = e.right;
                    TreeMapEntry<K, V> p = treeMapEntry2;
                    if (treeMapEntry2 == null) {
                        while (true) {
                            TreeMapEntry<K, V> treeMapEntry3 = e.parent;
                            p = treeMapEntry3;
                            if (treeMapEntry3 == null || e != p.right) {
                                break;
                            } else {
                                e = p;
                            }
                        }
                    } else {
                        while (true) {
                            TreeMapEntry<K, V> pl = p.left;
                            if (pl == null) {
                                break;
                            } else {
                                p = pl;
                            }
                        }
                    }
                    e = p;
                    if (p == null) {
                        break;
                    }
                } while (e != f);
                if (((TreeMap) this.tree).modCount != this.expectedModCount) {
                    throw new ConcurrentModificationException();
                }
            }
        }

        @Override // java.util.Spliterator
        public boolean tryAdvance(Consumer<? super Map.Entry<K, V>> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            if (this.est < 0) {
                getEstimate();
            }
            TreeMapEntry<K, V> e = this.current;
            if (e == null || e == this.fence) {
                return TreeMap.RED;
            }
            this.current = TreeMap.successor(e);
            action.accept(e);
            if (((TreeMap) this.tree).modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            return TreeMap.BLACK;
        }

        @Override // java.util.Spliterator
        public int characteristics() {
            return (this.side == 0 ? 64 : 0) | 1 | 4 | 16;
        }

        @Override // java.util.Spliterator
        public Comparator<Map.Entry<K, V>> getComparator() {
            return ((TreeMap) this.tree).comparator != null ? Map.Entry.comparingByKey(((TreeMap) this.tree).comparator) : new TreeMap$EntrySpliterator$$ExternalSyntheticLambda0();
        }

        public static /* synthetic */ int lambda$getComparator$d5a01062$1(Map.Entry e1, Map.Entry e2) {
            Comparable<? super K> k1 = (Comparable) e1.getKey();
            return k1.compareTo(e2.getKey());
        }
    }
}
