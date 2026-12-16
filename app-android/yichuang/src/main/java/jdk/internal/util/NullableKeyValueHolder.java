package jdk.internal.util;

import java.util.Map;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class NullableKeyValueHolder<K, V> implements Map.Entry<K, V> {
    final K key;
    final V value;

    public NullableKeyValueHolder(K k, V v) {
        this.key = k;
        this.value = v;
    }

    public NullableKeyValueHolder(Map.Entry<K, V> entry) {
        Objects.requireNonNull(entry);
        this.key = entry.getKey();
        this.value = entry.getValue();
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
        throw new UnsupportedOperationException("not supported");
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

    private int hash(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return hash(this.key) ^ hash(this.value);
    }

    public String toString() {
        return ((Object) this.key) + "=" + ((Object) this.value);
    }
}
