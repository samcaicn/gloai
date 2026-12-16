package java.util;

import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface SortedMap<K, V> extends SequencedMap<K, V>, Map<K, V> {
    Comparator<? super K> comparator();

    @Override // java.util.Map
    Set<Map.Entry<K, V>> entrySet();

    K firstKey();

    SortedMap<K, V> headMap(K k);

    @Override // java.util.Map
    Set<K> keySet();

    K lastKey();

    SortedMap<K, V> subMap(K k, K k2);

    SortedMap<K, V> tailMap(K k);

    @Override // java.util.Map
    Collection<V> values();

    @Override // java.util.SequencedMap
    default V putFirst(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SequencedMap
    default V putLast(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.SequencedMap
    default SortedMap<K, V> reversed() {
        return ReverseOrderSortedMapView.of(this);
    }
}
