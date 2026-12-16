package dagger.internal;

import java.util.Collections;
import java.util.Map;

/* compiled from: MapBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b<K, V> {
    private final Map<K, V> a;

    private b(int i) {
        this.a = a.c(i);
    }

    public static <K, V> b<K, V> a(int i) {
        return new b<>(i);
    }

    public b<K, V> a(K k, V v) {
        this.a.put(k, v);
        return this;
    }

    public Map<K, V> a() {
        if (this.a.size() == 0) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(this.a);
    }
}
