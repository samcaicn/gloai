package java.util;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class LinkedHashMap<K, V> extends HashMap<K, V> implements SequencedMap<K, V>, Map<K, V> {
    static final int PUT_FIRST = 1;
    static final int PUT_LAST = 2;
    static final int PUT_NORM = 0;
    private static final long serialVersionUID = 3801124242820219131L;
    final boolean accessOrder;
    transient Entry<K, V> head;
    transient int putMode;
    transient Entry<K, V> tail;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class Entry<K, V> extends HashMap.Node<K, V> {
        Entry<K, V> after;
        Entry<K, V> before;

        /* JADX INFO: Access modifiers changed from: package-private */
        public Entry(int hash, K key, V value, HashMap.Node<K, V> next) {
            super(hash, key, value, next);
        }
    }

    private void linkNodeAtEnd(Entry<K, V> p) {
        if (this.putMode == 1) {
            Entry<K, V> first = this.head;
            this.head = p;
            if (first == null) {
                this.tail = p;
                return;
            } else {
                p.after = first;
                first.before = p;
                return;
            }
        }
        Entry<K, V> last = this.tail;
        this.tail = p;
        if (last == null) {
            this.head = p;
        } else {
            p.before = last;
            last.after = p;
        }
    }

    private void transferLinks(Entry<K, V> src, Entry<K, V> dst) {
        Entry<K, V> b = src.before;
        dst.before = b;
        Entry<K, V> a = src.after;
        dst.after = a;
        if (b == null) {
            this.head = dst;
        } else {
            b.after = dst;
        }
        if (a == null) {
            this.tail = dst;
        } else {
            a.before = dst;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.util.HashMap
    public void reinitialize() {
        super.reinitialize();
        this.tail = null;
        this.head = null;
    }

    @Override // java.util.HashMap
    HashMap.Node<K, V> newNode(int hash, K key, V value, HashMap.Node<K, V> e) {
        Entry<K, V> p = new Entry<>(hash, key, value, e);
        linkNodeAtEnd(p);
        return p;
    }

    @Override // java.util.HashMap
    HashMap.Node<K, V> replacementNode(HashMap.Node<K, V> p, HashMap.Node<K, V> next) {
        Entry<K, V> q = (Entry) p;
        Entry<K, V> t = new Entry<>(q.hash, q.key, q.value, next);
        transferLinks(q, t);
        return t;
    }

    @Override // java.util.HashMap
    HashMap.TreeNode<K, V> newTreeNode(int hash, K key, V value, HashMap.Node<K, V> next) {
        HashMap.TreeNode<K, V> p = new HashMap.TreeNode<>(hash, key, value, next);
        linkNodeAtEnd(p);
        return p;
    }

    @Override // java.util.HashMap
    HashMap.TreeNode<K, V> replacementTreeNode(HashMap.Node<K, V> p, HashMap.Node<K, V> next) {
        Entry<K, V> q = (Entry) p;
        HashMap.TreeNode<K, V> t = new HashMap.TreeNode<>(q.hash, q.key, q.value, next);
        transferLinks(q, t);
        return t;
    }

    @Override // java.util.HashMap
    void afterNodeRemoval(HashMap.Node<K, V> e) {
        Entry<K, V> p = (Entry) e;
        Entry<K, V> b = p.before;
        Entry<K, V> a = p.after;
        p.after = null;
        p.before = null;
        if (b == null) {
            this.head = a;
        } else {
            b.after = a;
        }
        if (a == null) {
            this.tail = b;
        } else {
            a.before = b;
        }
    }

    @Override // java.util.HashMap
    void afterNodeInsertion(boolean evict) {
        Entry<K, V> first;
        if (evict && (first = this.head) != null && removeEldestEntry(first)) {
            K key = first.key;
            removeNode(hash(key), key, null, false, true);
        }
    }

    @Override // java.util.HashMap
    void afterNodeAccess(HashMap.Node<K, V> e) {
        if (this.putMode == 2 || (this.putMode == 0 && this.accessOrder)) {
            Entry<K, V> entry = this.tail;
            Entry<K, V> last = entry;
            if (entry != e) {
                Entry<K, V> p = (Entry) e;
                Entry<K, V> b = p.before;
                Entry<K, V> a = p.after;
                p.after = null;
                if (b == null) {
                    this.head = a;
                } else {
                    b.after = a;
                }
                if (a != null) {
                    a.before = b;
                } else {
                    last = b;
                }
                if (last == null) {
                    this.head = p;
                } else {
                    p.before = last;
                    last.after = p;
                }
                this.tail = p;
                this.modCount++;
                return;
            }
        }
        if (this.putMode == 1) {
            Entry<K, V> entry2 = this.head;
            Entry<K, V> first = entry2;
            if (entry2 != e) {
                Entry<K, V> p2 = (Entry) e;
                Entry<K, V> b2 = p2.before;
                Entry<K, V> a2 = p2.after;
                p2.before = null;
                if (a2 == null) {
                    this.tail = b2;
                } else {
                    a2.before = b2;
                }
                if (b2 != null) {
                    b2.after = a2;
                } else {
                    first = a2;
                }
                if (first == null) {
                    this.tail = p2;
                } else {
                    p2.after = first;
                    first.before = p2;
                }
                this.head = p2;
                this.modCount++;
            }
        }
    }

    @Override // java.util.SequencedMap
    public V putFirst(K k, V v) {
        try {
            this.putMode = 1;
            return put(k, v);
        } finally {
            this.putMode = 0;
        }
    }

    @Override // java.util.SequencedMap
    public V putLast(K k, V v) {
        try {
            this.putMode = 2;
            return put(k, v);
        } finally {
            this.putMode = 0;
        }
    }

    @Override // java.util.HashMap
    void internalWriteEntries(ObjectOutputStream s) throws IOException {
        for (Entry<K, V> e = this.head; e != null; e = e.after) {
            s.writeObject(e.key);
            s.writeObject(e.value);
        }
    }

    public LinkedHashMap(int initialCapacity, float loadFactor) {
        super(initialCapacity, loadFactor);
        this.putMode = 0;
        this.accessOrder = false;
    }

    public LinkedHashMap(int initialCapacity) {
        super(initialCapacity);
        this.putMode = 0;
        this.accessOrder = false;
    }

    public LinkedHashMap() {
        this.putMode = 0;
        this.accessOrder = false;
    }

    public LinkedHashMap(Map<? extends K, ? extends V> m) {
        this.putMode = 0;
        this.accessOrder = false;
        putMapEntries(m, false);
    }

    public LinkedHashMap(int initialCapacity, float loadFactor, boolean accessOrder) {
        super(initialCapacity, loadFactor);
        this.putMode = 0;
        this.accessOrder = accessOrder;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object value) {
        for (Entry<K, V> e = this.head; e != null; e = e.after) {
            V v = e.value;
            if (v == value) {
                return true;
            }
            if (value != null && value.equals(v)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V get(Object key) {
        HashMap.Node<K, V> e = getNode(key);
        if (e == null) {
            return null;
        }
        if (this.accessOrder) {
            afterNodeAccess(e);
        }
        return e.value;
    }

    @Override // java.util.HashMap, java.util.Map
    public V getOrDefault(Object key, V defaultValue) {
        HashMap.Node<K, V> e = getNode(key);
        if (e == null) {
            return defaultValue;
        }
        if (this.accessOrder) {
            afterNodeAccess(e);
        }
        return e.value;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        super.clear();
        this.tail = null;
        this.head = null;
    }

    public Map.Entry<K, V> eldest() {
        return this.head;
    }

    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return false;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        return sequencedKeySet();
    }

    @Override // java.util.SequencedMap
    public SequencedSet<K> sequencedKeySet() {
        Set<K> ks = this.keySet;
        if (ks == null) {
            SequencedSet<K> sks = new LinkedKeySet(false);
            this.keySet = sks;
            return sks;
        }
        return (SequencedSet) ks;
    }

    static <K1, V1> HashMap.Node<K1, V1> nsee(HashMap.Node<K1, V1> node) {
        if (node == null) {
            throw new NoSuchElementException();
        }
        return node;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // java.util.HashMap
    public final <T> T[] keysToArray(T[] tArr) {
        return (T[]) keysToArray(tArr, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final <T> T[] keysToArray(T[] tArr, boolean reversed) {
        int idx = 0;
        if (reversed) {
            Entry<K, V> e = this.tail;
            while (e != null) {
                tArr[idx] = e.key;
                e = e.before;
                idx++;
            }
        } else {
            Entry<K, V> e2 = this.head;
            while (e2 != null) {
                tArr[idx] = e2.key;
                e2 = e2.after;
                idx++;
            }
        }
        return tArr;
    }

    final <T> T[] valuesToArray(T[] tArr, boolean reversed) {
        int idx = 0;
        if (reversed) {
            Entry<K, V> e = this.tail;
            while (e != null) {
                tArr[idx] = e.value;
                e = e.before;
                idx++;
            }
        } else {
            Entry<K, V> e2 = this.head;
            while (e2 != null) {
                tArr[idx] = e2.value;
                e2 = e2.after;
                idx++;
            }
        }
        return tArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class LinkedKeySet extends AbstractSet<K> implements SequencedSet<K> {
        final boolean reversed;

        LinkedKeySet(boolean reversed) {
            this.reversed = reversed;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedHashMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<K> iterator() {
            return new LinkedKeyIterator(this.reversed);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object o) {
            return LinkedHashMap.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object key) {
            return LinkedHashMap.this.removeNode(HashMap.hash(key), key, null, false, true) != null;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Spliterator<K> spliterator() {
            return Spliterators.spliterator(this, 81);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LinkedHashMap.this.keysToArray(new Object[LinkedHashMap.this.size], this.reversed);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) LinkedHashMap.this.keysToArray(LinkedHashMap.this.prepareArray(tArr), this.reversed);
        }

        @Override // java.lang.Iterable
        public final void forEach(Consumer<? super K> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            int i = LinkedHashMap.this.modCount;
            if (this.reversed) {
                for (Entry<K, V> entry = LinkedHashMap.this.tail; entry != null && LinkedHashMap.this.modCount == i; entry = entry.before) {
                    consumer.accept(entry.key);
                }
            } else {
                for (Entry<K, V> entry2 = LinkedHashMap.this.head; entry2 != null && LinkedHashMap.this.modCount == i; entry2 = entry2.after) {
                    consumer.accept(entry2.key);
                }
            }
            if (LinkedHashMap.this.modCount != i) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.SequencedCollection
        public final void addFirst(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.SequencedCollection
        public final void addLast(K k) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.SequencedCollection
        public final K getFirst() {
            return LinkedHashMap.nsee(this.reversed ? LinkedHashMap.this.tail : LinkedHashMap.this.head).key;
        }

        @Override // java.util.SequencedCollection
        public final K getLast() {
            return LinkedHashMap.nsee(this.reversed ? LinkedHashMap.this.head : LinkedHashMap.this.tail).key;
        }

        @Override // java.util.SequencedCollection
        public final K removeFirst() {
            HashMap.Node<K, V> node = LinkedHashMap.nsee(this.reversed ? LinkedHashMap.this.tail : LinkedHashMap.this.head);
            LinkedHashMap.this.removeNode(node.hash, node.key, null, false, false);
            return node.key;
        }

        @Override // java.util.SequencedCollection
        public final K removeLast() {
            HashMap.Node<K, V> node = LinkedHashMap.nsee(this.reversed ? LinkedHashMap.this.head : LinkedHashMap.this.tail);
            LinkedHashMap.this.removeNode(node.hash, node.key, null, false, false);
            return node.key;
        }

        @Override // java.util.SequencedSet, java.util.SequencedCollection
        public SequencedSet<K> reversed() {
            if (this.reversed) {
                return LinkedHashMap.this.sequencedKeySet();
            }
            return new LinkedKeySet(true);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        return sequencedValues();
    }

    @Override // java.util.SequencedMap
    public SequencedCollection<V> sequencedValues() {
        Collection<V> vs = this.values;
        if (vs == null) {
            SequencedCollection<V> svs = new LinkedValues(false);
            this.values = svs;
            return svs;
        }
        return (SequencedCollection) vs;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class LinkedValues extends AbstractCollection<V> implements SequencedCollection<V> {
        final boolean reversed;

        LinkedValues(boolean reversed) {
            this.reversed = reversed;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedHashMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<V> iterator() {
            return new LinkedValueIterator(this.reversed);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object o) {
            return LinkedHashMap.this.containsValue(o);
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Spliterator<V> spliterator() {
            return Spliterators.spliterator(this, 80);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return LinkedHashMap.this.valuesToArray(new Object[LinkedHashMap.this.size], this.reversed);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.AbstractCollection, java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) LinkedHashMap.this.valuesToArray(LinkedHashMap.this.prepareArray(tArr), this.reversed);
        }

        @Override // java.lang.Iterable
        public final void forEach(Consumer<? super V> consumer) {
            if (consumer == null) {
                throw new NullPointerException();
            }
            int i = LinkedHashMap.this.modCount;
            if (this.reversed) {
                for (Entry<K, V> entry = LinkedHashMap.this.tail; entry != null && LinkedHashMap.this.modCount == i; entry = entry.before) {
                    consumer.accept(entry.value);
                }
            } else {
                for (Entry<K, V> entry2 = LinkedHashMap.this.head; entry2 != null && LinkedHashMap.this.modCount == i; entry2 = entry2.after) {
                    consumer.accept(entry2.value);
                }
            }
            if (LinkedHashMap.this.modCount != i) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.SequencedCollection
        public final void addFirst(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.SequencedCollection
        public final void addLast(V v) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.SequencedCollection
        public final V getFirst() {
            return LinkedHashMap.nsee(this.reversed ? LinkedHashMap.this.tail : LinkedHashMap.this.head).value;
        }

        @Override // java.util.SequencedCollection
        public final V getLast() {
            return LinkedHashMap.nsee(this.reversed ? LinkedHashMap.this.head : LinkedHashMap.this.tail).value;
        }

        @Override // java.util.SequencedCollection
        public final V removeFirst() {
            HashMap.Node<K, V> node = LinkedHashMap.nsee(this.reversed ? LinkedHashMap.this.tail : LinkedHashMap.this.head);
            LinkedHashMap.this.removeNode(node.hash, node.key, null, false, false);
            return node.value;
        }

        @Override // java.util.SequencedCollection
        public final V removeLast() {
            HashMap.Node<K, V> node = LinkedHashMap.nsee(this.reversed ? LinkedHashMap.this.head : LinkedHashMap.this.tail);
            LinkedHashMap.this.removeNode(node.hash, node.key, null, false, false);
            return node.value;
        }

        @Override // java.util.SequencedCollection
        public SequencedCollection<V> reversed() {
            if (this.reversed) {
                return LinkedHashMap.this.sequencedValues();
            }
            return new LinkedValues(true);
        }
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return sequencedEntrySet();
    }

    @Override // java.util.SequencedMap
    public SequencedSet<Map.Entry<K, V>> sequencedEntrySet() {
        Set<Map.Entry<K, V>> es = this.entrySet;
        if (es == null) {
            SequencedSet<Map.Entry<K, V>> ses = new LinkedEntrySet(false);
            this.entrySet = ses;
            return ses;
        }
        return (SequencedSet) es;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public final class LinkedEntrySet extends AbstractSet<Map.Entry<K, V>> implements SequencedSet<Map.Entry<K, V>> {
        final boolean reversed;

        LinkedEntrySet(boolean reversed) {
            this.reversed = reversed;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedHashMap.this.size;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedHashMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator<Map.Entry<K, V>> iterator() {
            return new LinkedEntryIterator(this.reversed);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry<?, ?> e = (Map.Entry) o;
            Object key = e.getKey();
            HashMap.Node<K, V> candidate = LinkedHashMap.this.getNode(key);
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
            return LinkedHashMap.this.removeNode(HashMap.hash(key), key, value, true, true) != null;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public final Spliterator<Map.Entry<K, V>> spliterator() {
            return Spliterators.spliterator(this, 81);
        }

        @Override // java.lang.Iterable
        public final void forEach(Consumer<? super Map.Entry<K, V>> action) {
            if (action == null) {
                throw new NullPointerException();
            }
            int mc = LinkedHashMap.this.modCount;
            if (this.reversed) {
                for (Entry<K, V> e = LinkedHashMap.this.tail; e != null && mc == LinkedHashMap.this.modCount; e = e.before) {
                    action.accept(e);
                }
            } else {
                for (Entry<K, V> e2 = LinkedHashMap.this.head; e2 != null && mc == LinkedHashMap.this.modCount; e2 = e2.after) {
                    action.accept(e2);
                }
            }
            if (LinkedHashMap.this.modCount != mc) {
                throw new ConcurrentModificationException();
            }
        }

        final HashMap.Node<K, V> nsee(HashMap.Node<K, V> e) {
            if (e == null) {
                throw new NoSuchElementException();
            }
            return e;
        }

        @Override // java.util.SequencedCollection
        public final void addFirst(Map.Entry<K, V> e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.SequencedCollection
        public final void addLast(Map.Entry<K, V> e) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.SequencedCollection
        public final Map.Entry<K, V> getFirst() {
            return nsee(this.reversed ? LinkedHashMap.this.tail : LinkedHashMap.this.head);
        }

        @Override // java.util.SequencedCollection
        public final Map.Entry<K, V> getLast() {
            return nsee(this.reversed ? LinkedHashMap.this.head : LinkedHashMap.this.tail);
        }

        @Override // java.util.SequencedCollection
        public final Map.Entry<K, V> removeFirst() {
            HashMap.Node<K, V> node = nsee(this.reversed ? LinkedHashMap.this.tail : LinkedHashMap.this.head);
            LinkedHashMap.this.removeNode(node.hash, node.key, null, false, false);
            return node;
        }

        @Override // java.util.SequencedCollection
        public final Map.Entry<K, V> removeLast() {
            HashMap.Node<K, V> node = nsee(this.reversed ? LinkedHashMap.this.head : LinkedHashMap.this.tail);
            LinkedHashMap.this.removeNode(node.hash, node.key, null, false, false);
            return node;
        }

        @Override // java.util.SequencedSet, java.util.SequencedCollection
        public SequencedSet<Map.Entry<K, V>> reversed() {
            if (this.reversed) {
                return LinkedHashMap.this.sequencedEntrySet();
            }
            return new LinkedEntrySet(true);
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public void forEach(BiConsumer<? super K, ? super V> biConsumer) {
        if (biConsumer == null) {
            throw new NullPointerException();
        }
        int i = this.modCount;
        for (Entry<K, V> entry = this.head; this.modCount == i && entry != null; entry = entry.after) {
            biConsumer.accept(entry.key, entry.value);
        }
        if (this.modCount != i) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.HashMap, java.util.Map
    public void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction) {
        if (biFunction == null) {
            throw new NullPointerException();
        }
        int i = this.modCount;
        for (Entry<K, V> entry = this.head; this.modCount == i && entry != null; entry = entry.after) {
            entry.value = biFunction.apply(entry.key, entry.value);
        }
        if (this.modCount != i) {
            throw new ConcurrentModificationException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public abstract class LinkedHashIterator {
        Entry<K, V> current;
        int expectedModCount;
        Entry<K, V> next;
        boolean reversed;

        LinkedHashIterator(boolean reversed) {
            this.reversed = reversed;
            this.next = reversed ? LinkedHashMap.this.tail : LinkedHashMap.this.head;
            this.expectedModCount = LinkedHashMap.this.modCount;
            this.current = null;
        }

        public final boolean hasNext() {
            return this.next != null;
        }

        final Entry<K, V> nextNode() {
            Entry<K, V> e = this.next;
            if (LinkedHashMap.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            if (e == null) {
                throw new NoSuchElementException();
            }
            this.current = e;
            this.next = this.reversed ? e.before : e.after;
            return e;
        }

        public final void remove() {
            HashMap.Node<K, V> p = this.current;
            if (p == null) {
                throw new IllegalStateException();
            }
            if (LinkedHashMap.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            this.current = null;
            LinkedHashMap.this.removeNode(p.hash, p.key, null, false, false);
            this.expectedModCount = LinkedHashMap.this.modCount;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class LinkedKeyIterator extends LinkedHashMap<K, V>.LinkedHashIterator implements Iterator<K> {
        LinkedKeyIterator(boolean reversed) {
            super(reversed);
        }

        @Override // java.util.Iterator
        public final K next() {
            return nextNode().getKey();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class LinkedValueIterator extends LinkedHashMap<K, V>.LinkedHashIterator implements Iterator<V> {
        LinkedValueIterator(boolean reversed) {
            super(reversed);
        }

        @Override // java.util.Iterator
        public final V next() {
            return nextNode().value;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    final class LinkedEntryIterator extends LinkedHashMap<K, V>.LinkedHashIterator implements Iterator<Map.Entry<K, V>> {
        LinkedEntryIterator(boolean reversed) {
            super(reversed);
        }

        @Override // java.util.Iterator
        public final Map.Entry<K, V> next() {
            return nextNode();
        }
    }

    public static <K, V> LinkedHashMap<K, V> newLinkedHashMap(int numMappings) {
        if (numMappings < 0) {
            throw new IllegalArgumentException("Negative number of mappings: " + numMappings);
        }
        return new LinkedHashMap<>(HashMap.calculateHashMapCapacity(numMappings));
    }

    @Override // java.util.SequencedMap
    public SequencedMap<K, V> reversed() {
        return new ReversedLinkedHashMapView(this);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    static class ReversedLinkedHashMapView<K, V> extends AbstractMap<K, V> implements SequencedMap<K, V> {
        final LinkedHashMap<K, V> base;

        ReversedLinkedHashMapView(LinkedHashMap<K, V> lhm) {
            this.base = lhm;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object o) {
            return this.base.equals(o);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            return this.base.hashCode();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.base.size();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean isEmpty() {
            return this.base.isEmpty();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object key) {
            return this.base.containsKey(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object value) {
            return this.base.containsValue(value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V get(Object key) {
            return this.base.get(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K key, V value) {
            return this.base.put(key, value);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object key) {
            return this.base.remove(key);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void putAll(Map<? extends K, ? extends V> m) {
            this.base.putAll(m);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.base.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> keySet() {
            return this.base.sequencedKeySet().reversed();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Collection<V> values() {
            return this.base.sequencedValues().reversed();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return this.base.sequencedEntrySet().reversed();
        }

        @Override // java.util.Map
        public V getOrDefault(Object key, V defaultValue) {
            return this.base.getOrDefault(key, defaultValue);
        }

        @Override // java.util.Map
        public void forEach(BiConsumer<? super K, ? super V> biConsumer) {
            if (biConsumer == null) {
                throw new NullPointerException();
            }
            int i = this.base.modCount;
            for (Entry<K, V> entry = this.base.tail; entry != null; entry = entry.before) {
                biConsumer.accept(entry.key, entry.value);
            }
            if (this.base.modCount != i) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Map
        public void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction) {
            if (biFunction == null) {
                throw new NullPointerException();
            }
            int i = this.base.modCount;
            for (Entry<K, V> entry = this.base.tail; entry != null; entry = entry.before) {
                entry.value = biFunction.apply(entry.key, entry.value);
            }
            if (this.base.modCount != i) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.Map
        public V putIfAbsent(K key, V value) {
            return this.base.putIfAbsent(key, value);
        }

        @Override // java.util.Map
        public boolean remove(Object key, Object value) {
            return this.base.remove(key, value);
        }

        @Override // java.util.Map
        public boolean replace(K key, V oldValue, V newValue) {
            return this.base.replace(key, oldValue, newValue);
        }

        @Override // java.util.Map
        public V replace(K key, V value) {
            return this.base.replace(key, value);
        }

        @Override // java.util.Map
        public V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) {
            return this.base.computeIfAbsent(key, mappingFunction);
        }

        @Override // java.util.Map
        public V computeIfPresent(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
            return this.base.computeIfPresent(key, remappingFunction);
        }

        @Override // java.util.Map
        public V compute(K key, BiFunction<? super K, ? super V, ? extends V> remappingFunction) {
            return this.base.compute(key, remappingFunction);
        }

        @Override // java.util.Map
        public V merge(K key, V value, BiFunction<? super V, ? super V, ? extends V> remappingFunction) {
            return this.base.merge(key, value, remappingFunction);
        }

        @Override // java.util.SequencedMap
        public SequencedMap<K, V> reversed() {
            return this.base;
        }

        @Override // java.util.SequencedMap, java.util.NavigableMap
        public Map.Entry<K, V> firstEntry() {
            return this.base.lastEntry();
        }

        @Override // java.util.SequencedMap, java.util.NavigableMap
        public Map.Entry<K, V> lastEntry() {
            return this.base.firstEntry();
        }

        @Override // java.util.SequencedMap, java.util.NavigableMap
        public Map.Entry<K, V> pollFirstEntry() {
            return this.base.pollLastEntry();
        }

        @Override // java.util.SequencedMap, java.util.NavigableMap
        public Map.Entry<K, V> pollLastEntry() {
            return this.base.pollFirstEntry();
        }

        @Override // java.util.SequencedMap
        public V putFirst(K k, V v) {
            return this.base.putLast(k, v);
        }

        @Override // java.util.SequencedMap
        public V putLast(K k, V v) {
            return this.base.putFirst(k, v);
        }
    }
}
