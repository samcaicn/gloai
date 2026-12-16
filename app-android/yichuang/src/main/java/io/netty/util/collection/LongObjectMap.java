package io.netty.util.collection;

import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public interface LongObjectMap<V> extends Map<Long, V> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public interface PrimitiveEntry<V> {
        long key();

        void setValue(V v);

        V value();
    }

    boolean containsKey(long j2);

    Iterable<PrimitiveEntry<V>> entries();

    V get(long j2);

    V put(long j2, V v);

    V remove(long j2);
}
