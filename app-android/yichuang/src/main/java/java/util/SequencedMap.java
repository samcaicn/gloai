package java.util;

import java.util.AbstractMap;
import java.util.Map;
import jdk.internal.util.NullableKeyValueHolder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface SequencedMap<K, V> extends Map<K, V> {
    SequencedMap<K, V> reversed();

    default Map.Entry<K, V> firstEntry() {
        Iterator<Map.Entry<K, V>> it = entrySet().iterator();
        if (it.hasNext()) {
            return new NullableKeyValueHolder(it.next());
        }
        return null;
    }

    default Map.Entry<K, V> lastEntry() {
        Iterator<Map.Entry<K, V>> it = reversed().entrySet().iterator();
        if (it.hasNext()) {
            return new NullableKeyValueHolder(it.next());
        }
        return null;
    }

    default Map.Entry<K, V> pollFirstEntry() {
        Iterator<Map.Entry<K, V>> it = entrySet().iterator();
        if (it.hasNext()) {
            NullableKeyValueHolder<K, V> entry = new NullableKeyValueHolder<>(it.next());
            it.remove();
            return entry;
        }
        return null;
    }

    default Map.Entry<K, V> pollLastEntry() {
        Iterator<Map.Entry<K, V>> it = reversed().entrySet().iterator();
        if (it.hasNext()) {
            NullableKeyValueHolder<K, V> entry = new NullableKeyValueHolder<>(it.next());
            it.remove();
            return entry;
        }
        return null;
    }

    default V putFirst(K k, V v) {
        throw new UnsupportedOperationException();
    }

    default V putLast(K k, V v) {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: java.util.SequencedMap$1SeqKeySet, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class C1SeqKeySet extends AbstractMap.ViewCollection<K> implements SequencedSet<K> {
        C1SeqKeySet() {
        }

        @Override // java.util.AbstractMap.ViewCollection
        Collection<K> view() {
            return SequencedMap.this.keySet();
        }

        @Override // java.util.SequencedSet, java.util.SequencedCollection
        public SequencedSet<K> reversed() {
            return SequencedMap.this.reversed().sequencedKeySet();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object other) {
            return view().equals(other);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return view().hashCode();
        }
    }

    default SequencedSet<K> sequencedKeySet() {
        return new C1SeqKeySet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: java.util.SequencedMap$1SeqValues, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class C1SeqValues extends AbstractMap.ViewCollection<V> implements SequencedCollection<V> {
        C1SeqValues() {
        }

        @Override // java.util.AbstractMap.ViewCollection
        Collection<V> view() {
            return SequencedMap.this.values();
        }

        @Override // java.util.SequencedCollection
        public SequencedCollection<V> reversed() {
            return SequencedMap.this.reversed().sequencedValues();
        }
    }

    default SequencedCollection<V> sequencedValues() {
        return new C1SeqValues();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: java.util.SequencedMap$1SeqEntrySet, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
    public class C1SeqEntrySet extends AbstractMap.ViewCollection<Map.Entry<K, V>> implements SequencedSet<Map.Entry<K, V>> {
        C1SeqEntrySet() {
        }

        @Override // java.util.AbstractMap.ViewCollection
        Collection<Map.Entry<K, V>> view() {
            return SequencedMap.this.entrySet();
        }

        @Override // java.util.SequencedSet, java.util.SequencedCollection
        public SequencedSet<Map.Entry<K, V>> reversed() {
            return SequencedMap.this.reversed().sequencedEntrySet();
        }

        @Override // java.util.Collection, java.util.Set
        public boolean equals(Object other) {
            return view().equals(other);
        }

        @Override // java.util.Collection, java.util.Set
        public int hashCode() {
            return view().hashCode();
        }
    }

    default SequencedSet<Map.Entry<K, V>> sequencedEntrySet() {
        return new C1SeqEntrySet();
    }
}
