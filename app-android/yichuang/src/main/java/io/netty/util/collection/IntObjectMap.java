package io.netty.util.collection;

import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface IntObjectMap<V> extends Map<Integer, V> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface PrimitiveEntry<V> {
        int key();

        void setValue(V v);

        V value();
    }

    boolean containsKey(int i2);

    Iterable<PrimitiveEntry<V>> entries();

    V get(int i2);

    V put(int i2, V v);

    V remove(int i2);
}
