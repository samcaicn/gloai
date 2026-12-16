package io.netty.util.collection;

import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface ShortObjectMap<V> extends Map<Short, V> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface PrimitiveEntry<V> {
        short key();

        void setValue(V v);

        V value();
    }

    boolean containsKey(short s2);

    Iterable<PrimitiveEntry<V>> entries();

    V get(short s2);

    V put(short s2, V v);

    V remove(short s2);
}
