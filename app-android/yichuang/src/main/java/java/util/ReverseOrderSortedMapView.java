package java.util;

import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public class ReverseOrderSortedMapView<K, V> extends AbstractMap<K, V> implements SortedMap<K, V> {
    final SortedMap<K, V> base;
    final Comparator<? super K> cmp;

    private ReverseOrderSortedMapView(SortedMap<K, V> map) {
        this.base = map;
        this.cmp = Collections.reverseOrder(map.comparator());
    }

    public static <K, V> SortedMap<K, V> of(SortedMap<K, V> map) {
        if (map instanceof ReverseOrderSortedMapView) {
            ReverseOrderSortedMapView<K, V> rosmv = (ReverseOrderSortedMapView) map;
            return rosmv.base;
        }
        return new ReverseOrderSortedMapView(map);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return toString(this, descendingEntryIterator(this.base));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.base.clear();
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
    public boolean isEmpty() {
        return this.base.isEmpty();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K key, V value) {
        return this.base.put(key, value);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> m) {
        this.base.putAll(m);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object key) {
        return this.base.remove(key);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.base.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        return new AbstractSet<K>() { // from class: java.util.ReverseOrderSortedMapView.1
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<K> iterator() {
                return ReverseOrderSortedMapView.descendingKeyIterator(ReverseOrderSortedMapView.this.base);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return ReverseOrderSortedMapView.this.base.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                ReverseOrderSortedMapView.this.base.keySet().clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                return ReverseOrderSortedMapView.this.base.keySet().contains(o);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                return ReverseOrderSortedMapView.this.base.keySet().remove(o);
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        return new AbstractCollection<V>() { // from class: java.util.ReverseOrderSortedMapView.2
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<V> iterator() {
                return ReverseOrderSortedMapView.descendingValueIterator(ReverseOrderSortedMapView.this.base);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return ReverseOrderSortedMapView.this.base.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                ReverseOrderSortedMapView.this.base.values().clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                return ReverseOrderSortedMapView.this.base.values().contains(o);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                return ReverseOrderSortedMapView.this.base.values().remove(o);
            }
        };
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return new AbstractSet<Map.Entry<K, V>>() { // from class: java.util.ReverseOrderSortedMapView.3
            @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
            public Iterator<Map.Entry<K, V>> iterator() {
                return ReverseOrderSortedMapView.descendingEntryIterator(ReverseOrderSortedMapView.this.base);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public int size() {
                return ReverseOrderSortedMapView.this.base.size();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public void clear() {
                ReverseOrderSortedMapView.this.base.entrySet().clear();
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean contains(Object o) {
                return ReverseOrderSortedMapView.this.base.entrySet().contains(o);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
            public boolean remove(Object o) {
                return ReverseOrderSortedMapView.this.base.entrySet().remove(o);
            }
        };
    }

    @Override // java.util.SortedMap, java.util.SequencedMap
    public SortedMap<K, V> reversed() {
        return this.base;
    }

    @Override // java.util.SortedMap
    public K firstKey() {
        return this.base.lastKey();
    }

    @Override // java.util.SortedMap
    public K lastKey() {
        return this.base.firstKey();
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

    @Override // java.util.SortedMap, java.util.SequencedMap
    public V putFirst(K k, V v) {
        return this.base.putLast(k, v);
    }

    @Override // java.util.SortedMap, java.util.SequencedMap
    public V putLast(K k, V v) {
        return this.base.putFirst(k, v);
    }

    @Override // java.util.SortedMap
    public Comparator<? super K> comparator() {
        return this.cmp;
    }

    @Override // java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> subMap(K fromKey, K toKey) {
        if (this.cmp.compare(fromKey, toKey) <= 0) {
            return new Submap(fromKey, toKey);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> headMap(K toKey) {
        return new Submap(null, toKey);
    }

    @Override // java.util.SortedMap, java.util.NavigableMap
    public SortedMap<K, V> tailMap(K fromKey) {
        return new Submap(fromKey, null);
    }

    static <K, V> Iterator<K> descendingKeyIterator(final SortedMap<K, V> map) {
        return new Iterator<K>() { // from class: java.util.ReverseOrderSortedMapView.4
            K prev = null;
            SortedMap<K, V> root;
            SortedMap<K, V> view;

            {
                this.root = SortedMap.this;
                this.view = SortedMap.this;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return !this.view.isEmpty();
            }

            @Override // java.util.Iterator
            public K next() {
                if (this.view.isEmpty()) {
                    throw new NoSuchElementException();
                }
                K k = this.view.lastKey();
                this.prev = k;
                this.view = this.root.headMap(k);
                return k;
            }

            @Override // java.util.Iterator
            public void remove() {
                if (this.prev == null) {
                    throw new IllegalStateException();
                }
                this.root.remove(this.prev);
                this.prev = null;
            }
        };
    }

    static <K, V> Iterator<V> descendingValueIterator(final SortedMap<K, V> map) {
        return new Iterator<V>() { // from class: java.util.ReverseOrderSortedMapView.5
            Iterator<K> keyIterator;

            {
                this.keyIterator = ReverseOrderSortedMapView.descendingKeyIterator(SortedMap.this);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.keyIterator.hasNext();
            }

            @Override // java.util.Iterator
            public V next() {
                return SortedMap.this.get(this.keyIterator.next());
            }

            @Override // java.util.Iterator
            public void remove() {
                this.keyIterator.remove();
            }
        };
    }

    static <K, V> Iterator<Map.Entry<K, V>> descendingEntryIterator(final SortedMap<K, V> map) {
        return new Iterator<Map.Entry<K, V>>() { // from class: java.util.ReverseOrderSortedMapView.6
            Iterator<K> keyIterator;

            {
                this.keyIterator = ReverseOrderSortedMapView.descendingKeyIterator(SortedMap.this);
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.keyIterator.hasNext();
            }

            @Override // java.util.Iterator
            public Map.Entry<K, V> next() {
                K key = this.keyIterator.next();
                return new ViewEntry(SortedMap.this, key, SortedMap.this.get(key));
            }

            @Override // java.util.Iterator
            public void remove() {
                this.keyIterator.remove();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public static class ViewEntry<K, V> implements Map.Entry<K, V> {
        final K key;
        final Map<K, V> map;
        final V value;

        ViewEntry(Map<K, V> map, K key, V value) {
            this.map = map;
            this.key = key;
            this.value = value;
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
        public V setValue(V newValue) {
            return this.map.put(this.key, newValue);
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object o) {
            if (o instanceof Map.Entry) {
                Map.Entry<?, ?> e = (Map.Entry) o;
                if (Objects.equals(this.key, e.getKey()) && Objects.equals(this.value, e.getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            return Objects.hashCode(this.key) ^ Objects.hashCode(this.value);
        }

        public String toString() {
            return ((Object) this.key) + "=" + ((Object) this.value);
        }
    }

    static <K, V> String toString(Map<K, V> thisMap, Iterator<Map.Entry<K, V>> i) {
        if (!i.hasNext()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        while (true) {
            Map.Entry<K, V> e = i.next();
            K key = e.getKey();
            V value = e.getValue();
            sb.append(key == thisMap ? "(this Map)" : key);
            sb.append('=');
            sb.append(value != thisMap ? value : "(this Map)");
            if (!i.hasNext()) {
                return sb.append('}').toString();
            }
            sb.append(',').append(' ');
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class Submap extends AbstractMap<K, V> implements SortedMap<K, V> {
        final K head;
        final K tail;

        Submap(K head, K tail) {
            this.head = head;
            this.tail = tail;
        }

        boolean aboveHead(K k) {
            return this.head == null || ReverseOrderSortedMapView.this.cmp.compare(k, this.head) >= 0;
        }

        boolean belowTail(K k) {
            return this.tail == null || ReverseOrderSortedMapView.this.cmp.compare(k, this.tail) < 0;
        }

        Iterator<Map.Entry<K, V>> entryIterator() {
            return new Iterator<Map.Entry<K, V>>() { // from class: java.util.ReverseOrderSortedMapView.Submap.1
                Iterator<Map.Entry<K, V>> it;
                Map.Entry<K, V> cache = null;
                K prevKey = null;
                boolean dead = false;

                {
                    this.it = ReverseOrderSortedMapView.descendingEntryIterator(ReverseOrderSortedMapView.this.base);
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    if (this.dead) {
                        return false;
                    }
                    if (this.cache != null) {
                        return true;
                    }
                    while (this.it.hasNext()) {
                        Map.Entry<K, V> e = this.it.next();
                        if (Submap.this.aboveHead(e.getKey())) {
                            if (!Submap.this.belowTail(e.getKey())) {
                                this.dead = true;
                                return false;
                            }
                            this.cache = e;
                            return true;
                        }
                    }
                    return false;
                }

                @Override // java.util.Iterator
                public Map.Entry<K, V> next() {
                    if (hasNext()) {
                        Map.Entry<K, V> e = this.cache;
                        this.cache = null;
                        this.prevKey = e.getKey();
                        return e;
                    }
                    throw new NoSuchElementException();
                }

                @Override // java.util.Iterator
                public void remove() {
                    if (this.prevKey == null) {
                        throw new IllegalStateException();
                    }
                    ReverseOrderSortedMapView.this.base.remove(this.prevKey);
                }
            };
        }

        @Override // java.util.AbstractMap
        public String toString() {
            return ReverseOrderSortedMapView.toString(this, entryIterator());
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<K, V>> entrySet() {
            return new AbstractSet<Map.Entry<K, V>>() { // from class: java.util.ReverseOrderSortedMapView.Submap.2
                @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
                public Iterator<Map.Entry<K, V>> iterator() {
                    return Submap.this.entryIterator();
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
                public int size() {
                    int sz = 0;
                    Iterator<Map.Entry<K, V>> it = Submap.this.entryIterator();
                    while (it.hasNext()) {
                        it.next();
                        sz++;
                    }
                    return sz;
                }
            };
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V put(K key, V value) {
            if (aboveHead(key) && belowTail(key)) {
                return ReverseOrderSortedMapView.this.base.put(key, value);
            }
            throw new IllegalArgumentException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public V remove(Object o) {
            if (aboveHead(o) && belowTail(o)) {
                return ReverseOrderSortedMapView.this.base.remove(o);
            }
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return entrySet().size();
        }

        @Override // java.util.SortedMap
        public Comparator<? super K> comparator() {
            return ReverseOrderSortedMapView.this.cmp;
        }

        @Override // java.util.SortedMap
        public K firstKey() {
            return entryIterator().next().getKey();
        }

        @Override // java.util.SortedMap
        public K lastKey() {
            Iterator<Map.Entry<K, V>> it = entryIterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Map.Entry<K, V> last = it.next();
            while (true) {
                Map.Entry<K, V> last2 = last;
                if (it.hasNext()) {
                    last = it.next();
                } else {
                    return last2.getKey();
                }
            }
        }

        @Override // java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> subMap(K from, K to) {
            if (aboveHead(from) && belowTail(from) && aboveHead(to) && belowTail(to) && ReverseOrderSortedMapView.this.cmp.compare(from, to) <= 0) {
                return new Submap(from, to);
            }
            throw new IllegalArgumentException();
        }

        @Override // java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> headMap(K to) {
            if (aboveHead(to) && belowTail(to)) {
                return new Submap(this.head, to);
            }
            throw new IllegalArgumentException();
        }

        @Override // java.util.SortedMap, java.util.NavigableMap
        public SortedMap<K, V> tailMap(K from) {
            if (aboveHead(from) && belowTail(from)) {
                return new Submap(from, this.tail);
            }
            throw new IllegalArgumentException();
        }
    }
}
