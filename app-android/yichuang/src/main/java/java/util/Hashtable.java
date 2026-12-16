package java.util;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import jdk.internal.access.SharedSecrets;
import jdk.internal.misc.Unsafe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class Hashtable<K, V> extends Dictionary<K, V> implements Map<K, V>, Cloneable, Serializable {
    private static final int ENTRIES = 2;
    private static final int KEYS = 0;
    private static final int MAX_ARRAY_SIZE = 2147483639;
    private static final int VALUES = 1;
    private static final long serialVersionUID = 1421746759512286392L;
    private transient int count;
    private volatile transient Set<Map.Entry<K, V>> entrySet;
    private volatile transient Set<K> keySet;
    private float loadFactor;
    private transient int modCount;
    private transient HashtableEntry<?, ?>[] table;
    private int threshold;
    private volatile transient Collection<V> values;

    public Hashtable(int initialCapacity, float loadFactor) {
        this.modCount = 0;
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Illegal Capacity: " + initialCapacity);
        }
        if (loadFactor <= 0.0f || Float.isNaN(loadFactor)) {
            throw new IllegalArgumentException("Illegal Load: " + loadFactor);
        }
        initialCapacity = initialCapacity == 0 ? 1 : initialCapacity;
        this.loadFactor = loadFactor;
        this.table = new HashtableEntry[initialCapacity];
        this.threshold = (int) Math.min(initialCapacity * loadFactor, 2.14748365E9f);
    }

    public Hashtable(int initialCapacity) {
        this(initialCapacity, 0.75f);
    }

    public Hashtable() {
        this(11, 0.75f);
    }

    public Hashtable(Map<? extends K, ? extends V> t) {
        this(Math.max(t.size() * 2, 11), 0.75f);
        putAll(t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Hashtable(Void dummy) {
        this.modCount = 0;
    }

    @Override // java.util.Dictionary, java.util.Map
    public synchronized int size() {
        return this.count;
    }

    @Override // java.util.Dictionary, java.util.Map
    public synchronized boolean isEmpty() {
        return this.count == 0;
    }

    @Override // java.util.Dictionary
    public synchronized Enumeration<K> keys() {
        return (Enumeration<K>) getEnumeration(0);
    }

    @Override // java.util.Dictionary
    public synchronized Enumeration<V> elements() {
        return (Enumeration<V>) getEnumeration(1);
    }

    public synchronized boolean contains(Object value) {
        if (value == null) {
            throw new NullPointerException();
        }
        HashtableEntry<?, ?>[] tab = this.table;
        int i = tab.length;
        while (true) {
            int i2 = i - 1;
            if (i <= 0) {
                return false;
            }
            for (HashtableEntry<?, ?> e = tab[i2]; e != null; e = e.next) {
                if (e.value.equals(value)) {
                    return true;
                }
            }
            i = i2;
        }
    }

    @Override // java.util.Map
    public boolean containsValue(Object value) {
        return contains(value);
    }

    @Override // java.util.Map
    public synchronized boolean containsKey(Object key) {
        HashtableEntry<?, ?>[] tab = this.table;
        int hash = key.hashCode();
        int index = (Integer.MAX_VALUE & hash) % tab.length;
        for (HashtableEntry<?, ?> e = tab[index]; e != null; e = e.next) {
            if (e.hash == hash && e.key.equals(key)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Dictionary, java.util.Map
    public synchronized V get(Object key) {
        HashtableEntry<?, ?>[] tab = this.table;
        int hash = key.hashCode();
        int index = (Integer.MAX_VALUE & hash) % tab.length;
        for (HashtableEntry<?, ?> e = tab[index]; e != null; e = e.next) {
            if (e.hash == hash && e.key.equals(key)) {
                return e.value;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void rehash() {
        int length = this.table.length;
        HashtableEntry[] hashtableEntryArr = this.table;
        int i = (length << 1) + 1;
        if (i - 2147483639 > 0) {
            if (length == 2147483639) {
                return;
            } else {
                i = 2147483639;
            }
        }
        HashtableEntry<?, ?>[] hashtableEntryArr2 = new HashtableEntry[i];
        this.modCount++;
        this.threshold = (int) Math.min(i * this.loadFactor, 2.14748365E9f);
        this.table = hashtableEntryArr2;
        int i2 = length;
        while (true) {
            int i3 = i2 - 1;
            if (i2 > 0) {
                HashtableEntry hashtableEntry = hashtableEntryArr[i3];
                while (hashtableEntry != null) {
                    HashtableEntry hashtableEntry2 = hashtableEntry;
                    hashtableEntry = hashtableEntry.next;
                    int i4 = (hashtableEntry2.hash & Integer.MAX_VALUE) % i;
                    hashtableEntry2.next = (HashtableEntry<K, V>) hashtableEntryArr2[i4];
                    hashtableEntryArr2[i4] = hashtableEntry2;
                }
                i2 = i3;
            } else {
                return;
            }
        }
    }

    private void addEntry(int hash, K key, V value, int index) {
        HashtableEntry<?, ?>[] tab = this.table;
        if (this.count >= this.threshold) {
            rehash();
            tab = this.table;
            hash = key.hashCode();
            index = (Integer.MAX_VALUE & hash) % tab.length;
        }
        tab[index] = new HashtableEntry<>(hash, key, value, tab[index]);
        this.count++;
        this.modCount++;
    }

    @Override // java.util.Dictionary, java.util.Map
    public synchronized V put(K key, V value) {
        if (value == null) {
            throw new NullPointerException();
        }
        HashtableEntry<?, ?>[] tab = this.table;
        int hash = key.hashCode();
        int index = (Integer.MAX_VALUE & hash) % tab.length;
        for (HashtableEntry<?, ?> hashtableEntry = tab[index]; hashtableEntry != null; hashtableEntry = hashtableEntry.next) {
            if (hashtableEntry.hash == hash && hashtableEntry.key.equals(key)) {
                V old = hashtableEntry.value;
                hashtableEntry.value = value;
                return old;
            }
        }
        addEntry(hash, key, value, index);
        return null;
    }

    @Override // java.util.Dictionary, java.util.Map
    public synchronized V remove(Object obj) {
        HashtableEntry<?, ?>[] hashtableEntryArr = this.table;
        int hashCode = obj.hashCode();
        int length = (Integer.MAX_VALUE & hashCode) % hashtableEntryArr.length;
        HashtableEntry<?, ?> hashtableEntry = null;
        for (HashtableEntry<?, ?> hashtableEntry2 = hashtableEntryArr[length]; hashtableEntry2 != null; hashtableEntry2 = hashtableEntry2.next) {
            if (hashtableEntry2.hash != hashCode || !hashtableEntry2.key.equals(obj)) {
                hashtableEntry = hashtableEntry2;
            } else {
                if (hashtableEntry != null) {
                    hashtableEntry.next = (HashtableEntry<K, V>) hashtableEntry2.next;
                } else {
                    hashtableEntryArr[length] = hashtableEntry2.next;
                }
                this.modCount++;
                this.count--;
                V v = hashtableEntry2.value;
                hashtableEntry2.value = null;
                return v;
            }
        }
        return null;
    }

    public synchronized void putAll(Map<? extends K, ? extends V> t) {
        for (Map.Entry<? extends K, ? extends V> e : t.entrySet()) {
            put(e.getKey(), e.getValue());
        }
    }

    public synchronized void clear() {
        HashtableEntry<?, ?>[] tab = this.table;
        int index = tab.length;
        while (true) {
            index--;
            if (index >= 0) {
                tab[index] = null;
            } else {
                int index2 = this.modCount;
                this.modCount = index2 + 1;
                this.count = 0;
            }
        }
    }

    public synchronized Object clone() {
        Hashtable<?, ?> t;
        t = cloneHashtable();
        t.table = new HashtableEntry[this.table.length];
        int i = this.table.length;
        while (true) {
            int i2 = i - 1;
            HashtableEntry<?, ?> hashtableEntry = null;
            if (i > 0) {
                HashtableEntry<?, ?>[] hashtableEntryArr = t.table;
                if (this.table[i2] != null) {
                    hashtableEntry = (HashtableEntry) this.table[i2].clone();
                }
                hashtableEntryArr[i2] = hashtableEntry;
                i = i2;
            } else {
                t.keySet = null;
                t.entrySet = null;
                t.values = null;
                t.modCount = 0;
            }
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Hashtable<?, ?> cloneHashtable() {
        try {
            return (Hashtable) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new InternalError(e);
        }
    }

    public synchronized String toString() {
        int max = size() - 1;
        if (max == -1) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<Map.Entry<K, V>> it = entrySet().iterator();
        sb.append('{');
        int i = 0;
        while (true) {
            Map.Entry<K, V> e = it.next();
            K key = e.getKey();
            V value = e.getValue();
            sb.append(key == this ? "(this Map)" : key.toString());
            sb.append('=');
            sb.append(value == this ? "(this Map)" : value.toString());
            if (i == max) {
                return sb.append('}').toString();
            }
            sb.append(", ");
            i++;
        }
    }

    private <T> Enumeration<T> getEnumeration(int type) {
        if (this.count == 0) {
            return Collections.emptyEnumeration();
        }
        return new Enumerator(type, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> Iterator<T> getIterator(int type) {
        if (this.count == 0) {
            return Collections.emptyIterator();
        }
        return new Enumerator(type, true);
    }

    public Set<K> keySet() {
        if (this.keySet == null) {
            this.keySet = Collections.synchronizedSet(new KeySet(), this);
        }
        return this.keySet;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class KeySet extends AbstractSet<K> {
        private KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return Hashtable.this.getIterator(0);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Hashtable.this.count;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return Hashtable.this.containsKey(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            return Hashtable.this.remove(o) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Hashtable.this.clear();
        }
    }

    public Set<Map.Entry<K, V>> entrySet() {
        if (this.entrySet == null) {
            this.entrySet = Collections.synchronizedSet(new EntrySet(), this);
        }
        return this.entrySet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class EntrySet extends AbstractSet<Map.Entry<K, V>> {
        private EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return Hashtable.this.getIterator(2);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Map.Entry<K, V> o) {
            return super.add((EntrySet) o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry<?, ?> entry = (Map.Entry) o;
            Object key = entry.getKey();
            HashtableEntry<K, V>[] hashtableEntryArr = Hashtable.this.table;
            int hash = key.hashCode();
            int index = (Integer.MAX_VALUE & hash) % hashtableEntryArr.length;
            for (HashtableEntry<K, V> hashtableEntry = hashtableEntryArr[index]; hashtableEntry != null; hashtableEntry = hashtableEntry.next) {
                if (hashtableEntry.hash == hash && hashtableEntry.equals(entry)) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry<?, ?> entry = (Map.Entry) o;
            Object key = entry.getKey();
            HashtableEntry<K, V>[] hashtableEntryArr = Hashtable.this.table;
            int hash = key.hashCode();
            int index = (Integer.MAX_VALUE & hash) % hashtableEntryArr.length;
            HashtableEntry<K, V> prev = null;
            for (HashtableEntry<K, V> e = hashtableEntryArr[index]; e != null; e = e.next) {
                if (e.hash != hash || !e.equals(entry)) {
                    prev = e;
                } else {
                    if (prev != null) {
                        prev.next = e.next;
                    } else {
                        hashtableEntryArr[index] = e.next;
                    }
                    e.value = null;
                    Hashtable.this.modCount++;
                    Hashtable.this.count--;
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Hashtable.this.count;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Hashtable.this.clear();
        }
    }

    public Collection<V> values() {
        if (this.values == null) {
            this.values = Collections.synchronizedCollection(new ValueCollection(), this);
        }
        return this.values;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    private class ValueCollection extends AbstractCollection<V> {
        private ValueCollection() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<V> iterator() {
            return Hashtable.this.getIterator(1);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return Hashtable.this.count;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object o) {
            return Hashtable.this.containsValue(o);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            Hashtable.this.clear();
        }
    }

    @Override // java.util.Map
    public synchronized boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Map)) {
            return false;
        }
        Map<?, ?> t = (Map) o;
        if (t.size() != size()) {
            return false;
        }
        try {
            try {
                try {
                    for (Map.Entry<K, V> e : entrySet()) {
                        K key = e.getKey();
                        V value = e.getValue();
                        if (value == null) {
                            if (t.get(key) != null || !t.containsKey(key)) {
                                return false;
                            }
                        } else if (!value.equals(t.get(key))) {
                            return false;
                        }
                    }
                    return true;
                } catch (ClassCastException e2) {
                    return false;
                }
            } catch (ClassCastException e3) {
            }
        } catch (NullPointerException e4) {
            return false;
        }
    }

    @Override // java.util.Map
    public synchronized int hashCode() {
        int h = 0;
        if (this.count != 0 && this.loadFactor >= 0.0f) {
            this.loadFactor = -this.loadFactor;
            HashtableEntry<?, ?>[] tab = this.table;
            for (HashtableEntry<?, ?> entry : tab) {
                for (; entry != null; entry = entry.next) {
                    h += entry.hashCode();
                }
            }
            this.loadFactor = -this.loadFactor;
            return h;
        }
        return 0;
    }

    public synchronized V getOrDefault(Object key, V defaultValue) {
        V result;
        result = get(key);
        return result == null ? defaultValue : result;
    }

    public synchronized void forEach(BiConsumer<? super K, ? super V> biConsumer) {
        Objects.requireNonNull(biConsumer);
        int i = this.modCount;
        for (HashtableEntry<?, ?> hashtableEntry : this.table) {
            while (hashtableEntry != null) {
                biConsumer.accept(hashtableEntry.key, hashtableEntry.value);
                hashtableEntry = hashtableEntry.next;
                if (i != this.modCount) {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }

    public synchronized void replaceAll(BiFunction<? super K, ? super V, ? extends V> biFunction) {
        Objects.requireNonNull(biFunction);
        int i = this.modCount;
        for (HashtableEntry<?, ?> hashtableEntry : this.table) {
            while (hashtableEntry != null) {
                hashtableEntry.value = (V) Objects.requireNonNull(biFunction.apply(hashtableEntry.key, hashtableEntry.value));
                hashtableEntry = hashtableEntry.next;
                if (i != this.modCount) {
                    throw new ConcurrentModificationException();
                }
            }
        }
    }

    public synchronized V putIfAbsent(K key, V value) {
        Objects.requireNonNull(value);
        HashtableEntry<?, ?>[] tab = this.table;
        int hash = key.hashCode();
        int index = (Integer.MAX_VALUE & hash) % tab.length;
        for (HashtableEntry<?, ?> hashtableEntry = tab[index]; hashtableEntry != null; hashtableEntry = hashtableEntry.next) {
            if (hashtableEntry.hash == hash && hashtableEntry.key.equals(key)) {
                V old = hashtableEntry.value;
                if (old == null) {
                    hashtableEntry.value = value;
                }
                return old;
            }
        }
        addEntry(hash, key, value, index);
        return null;
    }

    public synchronized boolean remove(Object obj, Object obj2) {
        Objects.requireNonNull(obj2);
        HashtableEntry<?, ?>[] hashtableEntryArr = this.table;
        int hashCode = obj.hashCode();
        int length = (Integer.MAX_VALUE & hashCode) % hashtableEntryArr.length;
        HashtableEntry<?, ?> hashtableEntry = null;
        for (HashtableEntry<?, ?> hashtableEntry2 = hashtableEntryArr[length]; hashtableEntry2 != null; hashtableEntry2 = hashtableEntry2.next) {
            if (hashtableEntry2.hash != hashCode || !hashtableEntry2.key.equals(obj) || !hashtableEntry2.value.equals(obj2)) {
                hashtableEntry = hashtableEntry2;
            } else {
                if (hashtableEntry != null) {
                    hashtableEntry.next = (HashtableEntry<K, V>) hashtableEntry2.next;
                } else {
                    hashtableEntryArr[length] = hashtableEntry2.next;
                }
                hashtableEntry2.value = null;
                this.modCount++;
                this.count--;
                return true;
            }
        }
        return false;
    }

    public synchronized boolean replace(K key, V oldValue, V newValue) {
        Objects.requireNonNull(oldValue);
        Objects.requireNonNull(newValue);
        HashtableEntry<?, ?>[] tab = this.table;
        int hash = key.hashCode();
        int index = (Integer.MAX_VALUE & hash) % tab.length;
        for (HashtableEntry<?, ?> hashtableEntry = tab[index]; hashtableEntry != null; hashtableEntry = hashtableEntry.next) {
            if (hashtableEntry.hash == hash && hashtableEntry.key.equals(key)) {
                if (!hashtableEntry.value.equals(oldValue)) {
                    return false;
                }
                hashtableEntry.value = newValue;
                return true;
            }
        }
        return false;
    }

    public synchronized V replace(K key, V value) {
        Objects.requireNonNull(value);
        HashtableEntry<?, ?>[] tab = this.table;
        int hash = key.hashCode();
        int index = (Integer.MAX_VALUE & hash) % tab.length;
        for (HashtableEntry<?, ?> hashtableEntry = tab[index]; hashtableEntry != null; hashtableEntry = hashtableEntry.next) {
            if (hashtableEntry.hash == hash && hashtableEntry.key.equals(key)) {
                V oldValue = hashtableEntry.value;
                hashtableEntry.value = value;
                return oldValue;
            }
        }
        return null;
    }

    public synchronized V computeIfAbsent(K key, Function<? super K, ? extends V> mappingFunction) {
        Objects.requireNonNull(mappingFunction);
        HashtableEntry<?, ?>[] tab = this.table;
        int hash = key.hashCode();
        int index = (Integer.MAX_VALUE & hash) % tab.length;
        for (HashtableEntry<?, ?> hashtableEntry = tab[index]; hashtableEntry != null; hashtableEntry = hashtableEntry.next) {
            if (hashtableEntry.hash == hash && hashtableEntry.key.equals(key)) {
                return hashtableEntry.value;
            }
        }
        int mc = this.modCount;
        V newValue = mappingFunction.apply(key);
        if (mc != this.modCount) {
            throw new ConcurrentModificationException();
        }
        if (newValue != null) {
            addEntry(hash, key, newValue, index);
        }
        return newValue;
    }

    public synchronized V computeIfPresent(K k, BiFunction<? super K, ? super V, ? extends V> biFunction) {
        Objects.requireNonNull(biFunction);
        HashtableEntry<?, ?>[] hashtableEntryArr = this.table;
        int hashCode = k.hashCode();
        int length = (Integer.MAX_VALUE & hashCode) % hashtableEntryArr.length;
        HashtableEntry<?, ?> hashtableEntry = null;
        for (HashtableEntry<?, ?> hashtableEntry2 = hashtableEntryArr[length]; hashtableEntry2 != null; hashtableEntry2 = hashtableEntry2.next) {
            if (hashtableEntry2.hash != hashCode || !hashtableEntry2.key.equals(k)) {
                hashtableEntry = hashtableEntry2;
            } else {
                int i = this.modCount;
                V apply = biFunction.apply(k, hashtableEntry2.value);
                if (i != this.modCount) {
                    throw new ConcurrentModificationException();
                }
                if (apply == null) {
                    if (hashtableEntry != null) {
                        hashtableEntry.next = (HashtableEntry<K, V>) hashtableEntry2.next;
                    } else {
                        hashtableEntryArr[length] = hashtableEntry2.next;
                    }
                    this.modCount = i + 1;
                    this.count--;
                } else {
                    hashtableEntry2.value = apply;
                }
                return apply;
            }
        }
        return null;
    }

    public synchronized V compute(K k, BiFunction<? super K, ? super V, ? extends V> biFunction) {
        Objects.requireNonNull(biFunction);
        HashtableEntry<?, ?>[] hashtableEntryArr = this.table;
        int hashCode = k.hashCode();
        int length = (Integer.MAX_VALUE & hashCode) % hashtableEntryArr.length;
        HashtableEntry<?, ?> hashtableEntry = null;
        for (HashtableEntry<?, ?> hashtableEntry2 = hashtableEntryArr[length]; hashtableEntry2 != null; hashtableEntry2 = hashtableEntry2.next) {
            if (hashtableEntry2.hash != hashCode || !Objects.equals(hashtableEntry2.key, k)) {
                hashtableEntry = hashtableEntry2;
            } else {
                int i = this.modCount;
                V apply = biFunction.apply(k, hashtableEntry2.value);
                if (i != this.modCount) {
                    throw new ConcurrentModificationException();
                }
                if (apply == null) {
                    if (hashtableEntry != null) {
                        hashtableEntry.next = (HashtableEntry<K, V>) hashtableEntry2.next;
                    } else {
                        hashtableEntryArr[length] = hashtableEntry2.next;
                    }
                    this.modCount = i + 1;
                    this.count--;
                } else {
                    hashtableEntry2.value = apply;
                }
                return apply;
            }
        }
        int i2 = this.modCount;
        V apply2 = biFunction.apply(k, null);
        if (i2 != this.modCount) {
            throw new ConcurrentModificationException();
        }
        if (apply2 != null) {
            addEntry(hashCode, k, apply2, length);
        }
        return apply2;
    }

    public synchronized V merge(K k, V v, BiFunction<? super V, ? super V, ? extends V> biFunction) {
        Objects.requireNonNull(biFunction);
        HashtableEntry<?, ?>[] hashtableEntryArr = this.table;
        int hashCode = k.hashCode();
        int length = (Integer.MAX_VALUE & hashCode) % hashtableEntryArr.length;
        HashtableEntry<?, ?> hashtableEntry = null;
        for (HashtableEntry<?, ?> hashtableEntry2 = hashtableEntryArr[length]; hashtableEntry2 != null; hashtableEntry2 = hashtableEntry2.next) {
            if (hashtableEntry2.hash != hashCode || !hashtableEntry2.key.equals(k)) {
                hashtableEntry = hashtableEntry2;
            } else {
                int i = this.modCount;
                V apply = biFunction.apply(hashtableEntry2.value, v);
                if (i != this.modCount) {
                    throw new ConcurrentModificationException();
                }
                if (apply == null) {
                    if (hashtableEntry != null) {
                        hashtableEntry.next = (HashtableEntry<K, V>) hashtableEntry2.next;
                    } else {
                        hashtableEntryArr[length] = hashtableEntry2.next;
                    }
                    this.modCount = i + 1;
                    this.count--;
                } else {
                    hashtableEntry2.value = apply;
                }
                return apply;
            }
        }
        if (v != null) {
            addEntry(hashCode, k, v, length);
        }
        return v;
    }

    private void writeObject(ObjectOutputStream s) throws IOException {
        writeHashtable(s);
    }

    void writeHashtable(ObjectOutputStream s) throws IOException {
        HashtableEntry<Object, Object> entryStack = null;
        synchronized (this) {
            s.defaultWriteObject();
            s.writeInt(this.table.length);
            s.writeInt(this.count);
            for (HashtableEntry<?, ?> entry : this.table) {
                for (; entry != null; entry = entry.next) {
                    entryStack = new HashtableEntry<>(0, entry.key, entry.value, entryStack);
                }
            }
        }
        while (entryStack != null) {
            s.writeObject(entryStack.key);
            s.writeObject(entryStack.value);
            entryStack = entryStack.next;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void defaultWriteHashtable(ObjectOutputStream s, int length, float loadFactor) throws IOException {
        this.threshold = (int) Math.min(length * loadFactor, 2.14748365E9f);
        this.loadFactor = loadFactor;
        s.defaultWriteObject();
    }

    private void readObject(ObjectInputStream s) throws IOException, ClassNotFoundException {
        readHashtable(s);
    }

    /* JADX WARN: Multi-variable type inference failed */
    void readHashtable(ObjectInputStream s) throws IOException, ClassNotFoundException {
        ObjectInputStream.GetField fields = s.readFields();
        float lf = fields.get("loadFactor", 0.75f);
        if (lf <= 0.0f || Float.isNaN(lf)) {
            throw new StreamCorruptedException("Illegal load factor: " + lf);
        }
        float lf2 = Math.min(Math.max(0.25f, lf), 4.0f);
        int origlength = s.readInt();
        int elements = s.readInt();
        if (elements < 0) {
            throw new StreamCorruptedException("Illegal # of Elements: " + elements);
        }
        int origlength2 = Math.max(origlength, ((int) (elements / lf2)) + 1);
        int length = ((int) (((elements / 20) + elements) / lf2)) + 3;
        if (length > elements && (length & 1) == 0) {
            length--;
        }
        int length2 = Math.min(length, origlength2);
        if (length2 < 0) {
            length2 = origlength2;
        }
        SharedSecrets.getJavaObjectInputStreamAccess().checkArray(s, Map.Entry[].class, length2);
        UnsafeHolder.putLoadFactor(this, lf2);
        this.table = new HashtableEntry[length2];
        this.threshold = (int) Math.min(length2 * lf2, 2.14748365E9f);
        this.count = 0;
        while (elements > 0) {
            reconstitutionPut(this.table, s.readObject(), s.readObject());
            elements--;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static final class UnsafeHolder {
        private static final Unsafe unsafe = Unsafe.getUnsafe();
        private static final long LF_OFFSET = unsafe.objectFieldOffset(Hashtable.class, "loadFactor");

        private UnsafeHolder() {
            throw new InternalError();
        }

        static void putLoadFactor(Hashtable<?, ?> table, float lf) {
            unsafe.putFloat(table, LF_OFFSET, lf);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void reconstitutionPut(HashtableEntry<?, ?>[] hashtableEntryArr, K k, V v) throws StreamCorruptedException {
        if (v == null) {
            throw new StreamCorruptedException();
        }
        int hashCode = k.hashCode();
        int length = (Integer.MAX_VALUE & hashCode) % hashtableEntryArr.length;
        for (HashtableEntry<K, V> hashtableEntry = (HashtableEntry<K, V>) hashtableEntryArr[length]; hashtableEntry != null; hashtableEntry = hashtableEntry.next) {
            if (hashtableEntry.hash == hashCode && hashtableEntry.key.equals(k)) {
                throw new StreamCorruptedException();
            }
        }
        hashtableEntryArr[length] = new HashtableEntry(hashCode, k, v, hashtableEntryArr[length]);
        this.count++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class HashtableEntry<K, V> implements Map.Entry<K, V> {
        final int hash;
        final K key;
        HashtableEntry<K, V> next;
        V value;

        protected HashtableEntry(int hash, K key, V value, HashtableEntry<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }

        protected Object clone() {
            return new HashtableEntry(this.hash, this.key, this.value, this.next == null ? null : (HashtableEntry) this.next.clone());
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
            if (value == null) {
                throw new NullPointerException();
            }
            V oldValue = this.value;
            this.value = value;
            return oldValue;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            Map.Entry<?, ?> e = (Map.Entry) o;
            if (this.key == null) {
                if (e.getKey() != null) {
                    return false;
                }
            } else if (!this.key.equals(e.getKey())) {
                return false;
            }
            if (this.value == null) {
                if (e.getValue() != null) {
                    return false;
                }
            } else if (!this.value.equals(e.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return this.hash ^ Objects.hashCode(this.value);
        }

        public String toString() {
            return this.key.toString() + "=" + this.value.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class Enumerator<T> implements Enumeration<T>, Iterator<T> {
        HashtableEntry<?, ?> entry;
        protected int expectedModCount;
        int index;
        final boolean iterator;
        HashtableEntry<?, ?> lastReturned;
        HashtableEntry<?, ?>[] table;
        final int type;

        Enumerator(int type, boolean iterator) {
            this.table = Hashtable.this.table;
            this.index = this.table.length;
            this.expectedModCount = Hashtable.this.modCount;
            this.type = type;
            this.iterator = iterator;
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            HashtableEntry<?, ?> e = this.entry;
            int i = this.index;
            HashtableEntry<?, ?>[] t = this.table;
            while (e == null && i > 0) {
                i--;
                e = t[i];
            }
            this.entry = e;
            this.index = i;
            return e != null;
        }

        /* JADX WARN: Type inference failed for: r3v1, types: [T, java.util.Hashtable$HashtableEntry, java.util.Hashtable$HashtableEntry<?, ?>] */
        @Override // java.util.Enumeration
        public T nextElement() {
            HashtableEntry<?, ?> hashtableEntry = this.entry;
            int i = this.index;
            HashtableEntry<?, ?>[] hashtableEntryArr = this.table;
            while (hashtableEntry == null && i > 0) {
                i--;
                hashtableEntry = hashtableEntryArr[i];
            }
            this.entry = hashtableEntry;
            this.index = i;
            if (hashtableEntry != null) {
                ?? r3 = (T) this.entry;
                this.lastReturned = r3;
                this.entry = r3.next;
                return this.type == 0 ? r3.key : this.type == 1 ? r3.value : r3;
            }
            throw new NoSuchElementException("Hashtable Enumerator");
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return hasMoreElements();
        }

        @Override // java.util.Iterator
        public T next() {
            if (Hashtable.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            return nextElement();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.iterator) {
                throw new UnsupportedOperationException();
            }
            if (this.lastReturned == null) {
                throw new IllegalStateException("Hashtable Enumerator");
            }
            if (Hashtable.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
            synchronized (Hashtable.this) {
                HashtableEntry<K, V>[] hashtableEntryArr = Hashtable.this.table;
                int index = (this.lastReturned.hash & Integer.MAX_VALUE) % hashtableEntryArr.length;
                HashtableEntry<K, V> prev = null;
                for (HashtableEntry<K, V> e = hashtableEntryArr[index]; e != null; e = e.next) {
                    if (e != this.lastReturned) {
                        prev = e;
                    } else {
                        if (prev == null) {
                            hashtableEntryArr[index] = e.next;
                        } else {
                            prev.next = e.next;
                        }
                        this.expectedModCount++;
                        this.lastReturned = null;
                        Hashtable.this.modCount++;
                        Hashtable hashtable = Hashtable.this;
                        hashtable.count--;
                    }
                }
                throw new ConcurrentModificationException();
            }
        }
    }
}
