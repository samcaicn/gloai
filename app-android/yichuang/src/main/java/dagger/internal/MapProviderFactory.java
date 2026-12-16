package dagger.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class MapProviderFactory<K, V> implements dagger.a<Map<K, javax.inject.a<V>>>, Factory<Map<K, javax.inject.a<V>>> {
    private final Map<K, javax.inject.a<V>> contributingMap;

    public static <K, V> a<K, V> builder(int i) {
        return new a<>(i);
    }

    private MapProviderFactory(Map<K, javax.inject.a<V>> map) {
        this.contributingMap = Collections.unmodifiableMap((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    @Override // javax.inject.a
    public Map<K, javax.inject.a<V>> get() {
        return this.contributingMap;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a<K, V> {
        private final LinkedHashMap<K, javax.inject.a<V>> a;

        private a(int i) {
            this.a = dagger.internal.a.c(i);
        }
    }
}
