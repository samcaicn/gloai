package com.ss.ugc.effectplatform.algorithm;

import com.ss.ugc.effectplatform.cache.AlgorithmModelCache;
import com.ss.ugc.effectplatform.model.LoadedModelList;
import com.ss.ugc.effectplatform.model.LocalModelInfo;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.util.PlatformType;
import com.ss.ugc.effectplatform.util.PlatformUtil;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: AlgorithmModelInfoMemoryCache.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\rH\u0007J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0014\u001a\u00020\u0004J\b\u0010\n\u001a\u00020\u0015H\u0007J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0007J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001aH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/AlgorithmModelInfoMemoryCache;", "", "()V", "TAG", "", "cache", "Lbytekn/foundation/collections/SharedMutableMap;", "Lcom/ss/ugc/effectplatform/algorithm/ModelInfoCache;", "classLock", "Lbytekn/foundation/concurrent/lock/Lock;", "hasBuiltCache", "Lbytekn/foundation/concurrent/lock/AtomicBoolean;", "buildCache", "", "serverModelInfos", "Lcom/ss/ugc/effectplatform/model/LoadedModelList;", "localCache", "Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;", "clear", "getModelMemoryInfo", "name", "", "isModelReady", "modelName", "updateModelInfo", "serverModelInfo", "Lcom/ss/ugc/effectplatform/model/algorithm/ModelInfo;", "localModelInfo", "Lcom/ss/ugc/effectplatform/model/LocalModelInfo;", "writeModelInfo", "modelInfo", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.ss.ugc.effectplatform.algorithm.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class AlgorithmModelInfoMemoryCache {
    public static final AlgorithmModelInfoMemoryCache a = new AlgorithmModelInfoMemoryCache();
    private static final c.a.b.c.g b = new c.a.b.c.g();
    private static final c.a.a.b<String, ModelInfoCache> c = new c.a.a.b<>(false, 1, (kotlin.jvm.internal.g) null);

    /* renamed from: d, reason: collision with root package name */
    private static final c.a.b.c.a f1084d = new c.a.b.c.a(false);

    private AlgorithmModelInfoMemoryCache() {
    }

    public final void a(LoadedModelList serverModelInfos, AlgorithmModelCache localCache) {
        l.d(serverModelInfos, "serverModelInfos");
        l.d(localCache, "localCache");
        if (PlatformUtil.a.b() == PlatformType.PC) {
            return;
        }
        Map<String, ModelInfo> b2 = serverModelInfos.b();
        if (b2 == null || b2.isEmpty()) {
            f1084d.a(false);
            return;
        }
        Map<String, LocalModelInfo> b3 = localCache.b();
        if (b3 == null || b3.isEmpty()) {
            f1084d.a(false);
            return;
        }
        c.a.b.c.g gVar = b;
        gVar.a();
        try {
            Iterator<Map.Entry<String, ModelInfo>> it = b2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                LocalModelInfo localModelInfo = (LocalModelInfo) ZeusTransformUtils.preCheckCast(b3.get(str), LocalModelInfo.class, "com.byted.broadcast.lite");
                if (localModelInfo != null) {
                    ((Map) ZeusTransformUtils.preCheckCast(c, Map.class, "com.byted.broadcast.lite")).put(str, new ModelInfoCache(localModelInfo, (ModelInfo) ZeusTransformUtils.preCheckCast(entry.getValue(), ModelInfo.class, "com.byted.broadcast.lite")));
                }
            }
            ab abVar = ab.a;
            gVar.b();
            f1084d.a(true);
        } catch (Throwable th) {
            gVar.b();
            throw th;
        }
    }

    @JvmStatic
    public static final void a(ModelInfo modelInfo) {
        l.d(modelInfo, "modelInfo");
        if (PlatformUtil.a.b() == PlatformType.PC) {
            return;
        }
        String name = modelInfo.getName();
        LocalModelInfo a2 = LocalModelInfo.a.a("");
        a2.a(name);
        String a3 = com.ss.ugc.effectplatform.model.algorithm.c.a(modelInfo);
        a2.c(a3 != null ? a3 : "");
        a2.a(modelInfo.getType());
        a2.b(modelInfo.getVersion());
        a2.a(false);
        ModelInfoCache modelInfoCache = new ModelInfoCache(a2, modelInfo);
        c.a.b.c.g gVar = b;
        gVar.a();
        try {
            c.a.e.b.a.a("AlgorithmModelInfoMemoryCache", "model: " + name + " write in cache!");
            ((Map) ZeusTransformUtils.preCheckCast(c, Map.class, "com.byted.broadcast.lite")).put(name, modelInfoCache);
            ab abVar = ab.a;
        } finally {
            gVar.b();
        }
    }

    @JvmStatic
    public static final boolean a(String str) {
        if (PlatformUtil.a.b() == PlatformType.PC || str == null) {
            return false;
        }
        c.a.b.c.g gVar = b;
        gVar.a();
        try {
            ModelInfoCache modelInfoCache = (ModelInfoCache) ZeusTransformUtils.preCheckCast(c.get(str), ModelInfoCache.class, "com.byted.broadcast.lite");
            gVar.b();
            if (modelInfoCache == null) {
                c.a.e.b.a(c.a.e.b.a, "AlgorithmModelInfoMemoryCache", "model: " + str + " not in cache!", (Throwable) null, 4, (Object) null);
                return false;
            }
            LocalModelInfo localModelInfo = modelInfoCache.getLocalModelInfo();
            ModelInfo serverModelInfo = modelInfoCache.getServerModelInfo();
            if (!l.a((Object) localModelInfo.c(), (Object) serverModelInfo.getVersion())) {
                c.a.e.b.a(c.a.e.b.a, "AlgorithmModelInfoMemoryCache", "model: " + str + " version not match. local version: " + localModelInfo.c() + ", server version: " + serverModelInfo.getVersion(), (Throwable) null, 4, (Object) null);
                return false;
            }
            if (localModelInfo.getF1139f()) {
                return true;
            }
            if (localModelInfo.d() != serverModelInfo.getType()) {
                c.a.e.b.a(c.a.e.b.a, "AlgorithmModelInfoMemoryCache", "model: " + str + " size not match. local size: " + localModelInfo.d() + ", server size: " + serverModelInfo.getType(), (Throwable) null, 4, (Object) null);
                return false;
            }
            if (!(!l.a((Object) localModelInfo.e(), (Object) com.ss.ugc.effectplatform.model.algorithm.c.a(serverModelInfo)))) {
                return true;
            }
            c.a.e.b.a(c.a.e.b.a, "AlgorithmModelInfoMemoryCache", "model: " + str + " md5 not match. local md5: " + localModelInfo.e() + ", server md5: " + com.ss.ugc.effectplatform.model.algorithm.c.a(serverModelInfo), (Throwable) null, 4, (Object) null);
            return false;
        } catch (Throwable th) {
            gVar.b();
            throw th;
        }
    }

    @JvmStatic
    public static final boolean a() {
        return f1084d.a();
    }

    @JvmStatic
    public static final void b() {
        c.a.b.c.g gVar = b;
        gVar.a();
        try {
            c.clear();
            f1084d.a(false);
            ab abVar = ab.a;
        } finally {
            gVar.b();
        }
    }
}
