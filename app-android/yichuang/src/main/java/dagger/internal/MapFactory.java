package dagger.internal;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class MapFactory<K, V> implements Factory<Map<K, V>> {
    private static final javax.inject.a<Map<Object, Object>> EMPTY = InstanceFactory.create(Collections.emptyMap());
    private final Map<K, javax.inject.a<V>> contributingMap;

    public static <K, V> a<K, V> builder(int i) {
        return new a<>(i);
    }

    public static <K, V> javax.inject.a<Map<K, V>> emptyMapProvider() {
        return (javax.inject.a<Map<K, V>>) EMPTY;
    }

    private MapFactory(Map<K, javax.inject.a<V>> map) {
        this.contributingMap = Collections.unmodifiableMap((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.inject.a
    public Map<K, V> get() {
        LinkedHashMap c = dagger.internal.a.c(this.contributingMap.size());
        Iterator<Map.Entry<K, javax.inject.a<V>>> it = this.contributingMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            c.put(entry.getKey(), ((javax.inject.a) ZeusTransformUtils.preCheckCast(entry.getValue(), javax.inject.a.class, "com.byted.broadcast.lite")).get());
        }
        return Collections.unmodifiableMap(c);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class a<K, V> {
        private final LinkedHashMap<K, javax.inject.a<V>> a;

        private a(int i) {
            this.a = dagger.internal.a.c(i);
        }
    }
}
