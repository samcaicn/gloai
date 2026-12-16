package com.ss.ugc.effectplatform.algorithm;

import com.bef.effectsdk.AssetResourceFinder;
import com.bef.effectsdk.ResourceFinder;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.cache.AlgorithmModelCache;
import com.ss.ugc.effectplatform.listener.IModelDownloadEventListener;
import com.ss.ugc.effectplatform.monitor.IMonitorReport;
import com.ss.ugc.effectplatform.util.ModelNameProcessor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;
import kotlin.p;
import kotlin.text.n;

/* compiled from: AlgorithmModelResourceFinder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0014J\b\u0010\u0014\u001a\u00020\u000fH\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0014J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0012H\u0002J\u0018\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0012H\u0002J\u0011\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0082 J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0012H\u0014J\u0018\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0012H\u0014J\u0010\u0010 \u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/AlgorithmModelResourceFinder;", "Lcom/ss/ugc/effectplatform/algorithm/AlgorithmResourceFinder;", "Lcom/bef/effectsdk/ResourceFinder;", "algorithmModelCache", "Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;", "buildInAssetsManager", "Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;", "eventListener", "Lcom/ss/ugc/effectplatform/listener/IModelDownloadEventListener;", "effectConfig", "Lcom/ss/ugc/effectplatform/EffectConfig;", "(Lcom/ss/ugc/effectplatform/cache/AlgorithmModelCache;Lcom/ss/ugc/effectplatform/algorithm/BuiltInResourceManager;Lcom/ss/ugc/effectplatform/listener/IModelDownloadEventListener;Lcom/ss/ugc/effectplatform/EffectConfig;)V", "assetResourceFinder", "Lcom/bef/effectsdk/AssetResourceFinder;", "effectHandle", "", "createNativeResourceFinder", "getBuiltInResourceUrl", "", "nameStr", "getEffectHandle", "isExactBuiltInResource", "", "mobModelFound", "", "modelName", "mobModelNotFound", "errorMsg", "nativeCreateResourceFinder", "onModelFound", "onModelNotFound", "errorMessage", "release", "Companion", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class AlgorithmModelResourceFinder extends AlgorithmResourceFinder implements ResourceFinder {
    private static final String TAG = "ResourceFinder";
    private final AlgorithmModelCache algorithmModelCache;
    private final AssetResourceFinder assetResourceFinder;
    private final BuiltInResourceManager buildInAssetsManager;
    private final EffectConfig effectConfig;
    private long effectHandle;
    private final IModelDownloadEventListener eventListener;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ConcurrentHashMap<String, Boolean> modelsNotFoundRecord = new ConcurrentHashMap<>();

    @JvmStatic
    public static final String findResourceUri(String str, String str2) {
        return INSTANCE.a(str, str2);
    }

    @JvmStatic
    public static final void modelNotFound(String str) {
        INSTANCE.a(str);
    }

    private final native long nativeCreateResourceFinder(long effectHandle);

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AlgorithmModelResourceFinder(com.ss.ugc.effectplatform.cache.AlgorithmModelCache r3, com.ss.ugc.effectplatform.algorithm.BuiltInResourceManager r4, com.ss.ugc.effectplatform.listener.IModelDownloadEventListener r5, com.ss.ugc.effectplatform.EffectConfig r6) {
        /*
            r2 = this;
            java.lang.Class<com.ss.ugc.effectplatform.g.e> r0 = com.ss.ugc.effectplatform.listener.IModelDownloadEventListener.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            com.ss.ugc.effectplatform.g.e r5 = (com.ss.ugc.effectplatform.listener.IModelDownloadEventListener) r5
            java.lang.String r0 = "algorithmModelCache"
            kotlin.jvm.internal.l.d(r3, r0)
            java.lang.String r0 = "buildInAssetsManager"
            kotlin.jvm.internal.l.d(r4, r0)
            java.lang.String r0 = "effectConfig"
            kotlin.jvm.internal.l.d(r6, r0)
            r2.<init>(r3, r4, r5)
            r2.algorithmModelCache = r3
            r2.buildInAssetsManager = r4
            r2.eventListener = r5
            r2.effectConfig = r6
            java.lang.Object r4 = r4.getA()
            if (r4 == 0) goto L57
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.content.Context r4 = (android.content.Context) r4
            android.content.Context r4 = r4.getApplicationContext()
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r5 = "(buildInAssetsManager.ap…ntext).applicationContext"
            kotlin.jvm.internal.l.b(r4, r5)
            android.content.res.AssetManager r4 = r4.getAssets()
            com.bef.effectsdk.AssetResourceFinder r5 = new com.bef.effectsdk.AssetResourceFinder
            java.lang.String r3 = r3.getF1109d()
            r5.<init>(r4, r3)
            r2.assetResourceFinder = r5
            return
        L57:
            kotlin.u r3 = new kotlin.u
            java.lang.String r4 = "null cannot be cast to non-null type android.content.Context"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.effectplatform.algorithm.AlgorithmModelResourceFinder.<init>(com.ss.ugc.effectplatform.b.a, com.ss.ugc.effectplatform.algorithm.f, com.ss.ugc.effectplatform.g.e, com.ss.ugc.effectplatform.a):void");
    }

    public long createNativeResourceFinder(long effectHandle) {
        AlgorithmLibraryLoader.a.a();
        this.effectHandle = effectHandle;
        this.assetResourceFinder.createNativeResourceFinder(effectHandle);
        return nativeCreateResourceFinder(effectHandle);
    }

    public void release(long effectHandle) {
        this.effectHandle = 0L;
        this.assetResourceFinder.release(effectHandle);
    }

    /* compiled from: AlgorithmModelResourceFinder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/ss/ugc/effectplatform/algorithm/AlgorithmModelResourceFinder$Companion;", "", "()V", "TAG", "", "modelsNotFoundRecord", "Ljava/util/concurrent/ConcurrentHashMap;", "", "findResourceUri", "dir", "nameStr", "modelNotFound", "", "effectplatform_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.ss.ugc.effectplatform.algorithm.AlgorithmModelResourceFinder$a, reason: from kotlin metadata */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final String a(String str, String nameStr) {
            l.d(nameStr, "nameStr");
            if (!AlgorithmResourceManager.a.b()) {
                return AlgorithmResourceFinder.RESOURCE_MANAGER_NOT_INITIALIZED;
            }
            long a = c.a.b.a.a.a.a();
            String realFindResourceUri = AlgorithmResourceManager.a.a().a().realFindResourceUri(0, str, nameStr);
            c.a.e.b.a.a("checkEffect", "findResourceUri name: " + nameStr + ", result: " + realFindResourceUri + ", time cost: " + (c.a.b.a.a.a.a() - a) + " ms");
            return realFindResourceUri;
        }

        @JvmStatic
        public final void a(String nameStr) {
            l.d(nameStr, "nameStr");
            c.a.e.b.a(c.a.e.b.a, AlgorithmModelResourceFinder.TAG, "modelNotFound:nameStr=" + nameStr, (Throwable) null, 4, (Object) null);
            AlgorithmResourceManager.a.a().a().onModelNotFound(nameStr, AlgorithmResourceFinder.NOT_FOUND);
        }
    }

    @Override // com.ss.ugc.effectplatform.algorithm.AlgorithmResourceFinder
    public boolean isExactBuiltInResource(String nameStr) {
        Object f2;
        l.d(nameStr, "nameStr");
        try {
            Result.a aVar = Result.a;
            String substring = nameStr.substring(0, n.b((CharSequence) ZeusTransformUtils.preCheckCast(nameStr, CharSequence.class, "com.byted.broadcast.lite"), "/", 0, false, 6, (Object) null));
            l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            f2 = Result.f(substring);
        } catch (Throwable th) {
            Result.a aVar2 = Result.a;
            f2 = Result.f(p.a(th));
        }
        String str = "";
        if (Result.b(f2)) {
            f2 = "";
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(f2, String.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append("model");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            str = '/' + str2;
        }
        sb.append(str);
        List<String> c = this.buildInAssetsManager.c(sb.toString());
        String a = ModelNameProcessor.a.a(nameStr);
        if (c != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                if (l.a((Object) ModelNameProcessor.a.a((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite")), (Object) a)) {
                    return true;
                }
            }
        }
        return super.isExactBuiltInResource(nameStr);
    }

    @Override // com.ss.ugc.effectplatform.algorithm.AlgorithmResourceFinder
    public String getBuiltInResourceUrl(String nameStr) {
        Object f2;
        l.d(nameStr, "nameStr");
        try {
            Result.a aVar = Result.a;
            String substring = nameStr.substring(0, n.b((CharSequence) ZeusTransformUtils.preCheckCast(nameStr, CharSequence.class, "com.byted.broadcast.lite"), "/", 0, false, 6, (Object) null));
            l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            f2 = Result.f(substring);
        } catch (Throwable th) {
            Result.a aVar2 = Result.a;
            f2 = Result.f(p.a(th));
        }
        String str = "";
        if (Result.b(f2)) {
            f2 = "";
        }
        String str2 = (String) ZeusTransformUtils.preCheckCast(f2, String.class, "com.byted.broadcast.lite");
        StringBuilder sb = new StringBuilder();
        sb.append("model");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
            str = '/' + str2;
        }
        sb.append(str);
        String sb2 = sb.toString();
        List<String> c = this.buildInAssetsManager.c(sb2);
        String a = ModelNameProcessor.a.a(nameStr);
        if (c != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(c, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str3 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (l.a((Object) ModelNameProcessor.a.a(str3), (Object) a)) {
                    return "asset://" + sb2 + '/' + str3;
                }
            }
        }
        return super.getBuiltInResourceUrl(nameStr);
    }

    private final void mobModelFound(String modelName) {
        IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.effectConfig.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
        if (iMonitorReport != null) {
            com.ss.ugc.effectplatform.monitor.b.a(iMonitorReport, true, this.effectConfig, modelName, (String) null, 8, (Object) null);
        }
    }

    private final void mobModelNotFound(String modelName, String errorMsg) {
        ConcurrentHashMap<String, Boolean> concurrentHashMap = modelsNotFoundRecord;
        if (concurrentHashMap.contains(modelName)) {
            return;
        }
        ((Map) ZeusTransformUtils.preCheckCast(concurrentHashMap, Map.class, "com.byted.broadcast.lite")).put(modelName, true);
        IMonitorReport iMonitorReport = (IMonitorReport) ZeusTransformUtils.preCheckCast(this.effectConfig.s().a(), IMonitorReport.class, "com.byted.broadcast.lite");
        if (iMonitorReport != null) {
            com.ss.ugc.effectplatform.monitor.b.a(iMonitorReport, false, this.effectConfig, modelName, errorMsg);
        }
    }

    @Override // com.ss.ugc.effectplatform.algorithm.AlgorithmResourceFinder
    public long getEffectHandle() {
        return this.effectHandle;
    }

    @Override // com.ss.ugc.effectplatform.algorithm.AlgorithmResourceFinder
    public void onModelNotFound(String modelName, String errorMessage) {
        l.d(modelName, "modelName");
        l.d(errorMessage, "errorMessage");
        super.onModelNotFound(modelName, errorMessage);
        mobModelNotFound(modelName, errorMessage);
    }

    @Override // com.ss.ugc.effectplatform.algorithm.AlgorithmResourceFinder
    public void onModelFound(String modelName) {
        l.d(modelName, "modelName");
        mobModelFound(modelName);
    }
}
