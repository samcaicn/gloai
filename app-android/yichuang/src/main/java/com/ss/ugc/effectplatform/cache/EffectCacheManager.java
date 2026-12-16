package com.ss.ugc.effectplatform.cache;

import c.a.a.b;
import com.ss.ugc.effectplatform.util.TextUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: EffectCacheManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0005J\u0018\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u0006R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/ss/ugc/effectplatform/cache/EffectCacheManager;", "", "()V", "caches", "Lbytekn/foundation/collections/SharedMutableMap;", "", "Lcom/ss/ugc/effectplatform/cache/ICache;", "clearCache", "", "dirPath", "getCache", "setCache", "cache", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.b.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class EffectCacheManager {
    public static final EffectCacheManager a = new EffectCacheManager();
    private static b<String, ICache> b = new b<>(true);

    private EffectCacheManager() {
    }

    public final ICache a(String dirPath) {
        l.d(dirPath, "dirPath");
        if (!TextUtils.a.a(dirPath) && b.containsKey(dirPath)) {
            return (ICache) ZeusTransformUtils.preCheckCast(b.get(dirPath), ICache.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public final void a(String dirPath, ICache iCache) {
        ICache iCache2 = (ICache) ZeusTransformUtils.wrapperContextForParams(iCache, ICache.class, "com.byted.broadcast.lite");
        l.d(dirPath, "dirPath");
        ((Map) ZeusTransformUtils.preCheckCast(b, Map.class, "com.byted.broadcast.lite")).put(dirPath, iCache2);
    }
}
