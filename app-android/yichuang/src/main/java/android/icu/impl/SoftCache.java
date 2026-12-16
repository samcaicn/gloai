package android.icu.impl;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_24_039.dex */
public abstract class SoftCache<K, V, D> extends CacheBase<K, V, D> {
    private ConcurrentHashMap<K, Object> map = new ConcurrentHashMap<>();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v9, types: [V, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [V, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [V, java.lang.Object] */
    @Override // android.icu.impl.CacheBase
    public final V getInstance(K k, D d) {
        V v = (V) this.map.get(k);
        if (v != 0) {
            if (!(v instanceof CacheValue)) {
                return v;
            }
            CacheValue cacheValue = (CacheValue) v;
            if (cacheValue.isNull()) {
                return null;
            }
            ?? r2 = cacheValue.get();
            if (r2 != null) {
                return r2;
            }
            return cacheValue.resetIfCleared(createInstance(k, d));
        }
        V createInstance = createInstance(k, d);
        V v2 = (V) this.map.putIfAbsent(k, (createInstance == null || !CacheValue.futureInstancesWillBeStrong()) ? CacheValue.getInstance(createInstance) : createInstance);
        if (v2 == 0) {
            return createInstance;
        }
        if (!(v2 instanceof CacheValue)) {
            return v2;
        }
        return ((CacheValue) v2).resetIfCleared(createInstance);
    }
}
