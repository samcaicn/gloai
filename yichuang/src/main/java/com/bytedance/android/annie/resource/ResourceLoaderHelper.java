package com.bytedance.android.annie.resource;

import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.service.resource.IResourceLoaderService;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.android.annie.service.resource.RequestTask;
import com.bytedance.android.annie.service.resource.Response;
import com.bytedance.android.annie.service.setting.GeckoMemCacheConfig;
import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: ResourceLoaderHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002J[\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u0014H\u0007J8\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012H\u0007J[\u0010\u001b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00122!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\u00190\u0014H\u0007J8\u0010\u001c\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0012H\u0007J\u0012\u0010\u001d\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/bytedance/android/annie/resource/ResourceLoaderHelper;", "", "()V", "memoryConfig", "Lcom/bytedance/android/annie/service/setting/GeckoMemCacheConfig;", "kotlin.jvm.PlatformType", "disableLoadCdnByForest", "", "getMemSwitch", "containerType", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "loadAllResourceAsync", "Lcom/bytedance/android/annie/service/resource/RequestTask;", "url", "", "resType", "Lcom/bytedance/android/annie/api/resource/AnnieResType;", "extraParams", "", "callback", "Lkotlin/Function1;", "Lcom/bytedance/android/annie/service/resource/Response;", "Lkotlin/ParameterName;", "name", "response", "", "loadAllResourceSync", "loadCdnResourceAsync", "loadLocalResourceSync", "useResourceLoader", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.l, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ResourceLoaderHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final ResourceLoaderHelper f1522a = new ResourceLoaderHelper();

    /* renamed from: b, reason: collision with root package name */
    private static final GeckoMemCacheConfig f1523b;

    static {
        d<GeckoMemCacheConfig> dVar = a.M;
        l.b(dVar, "AnnieConfigSettingKeys.FOREST_MEM_CACHE_CONFIG");
        f1523b = (GeckoMemCacheConfig) ZeusTransformUtils.preCheckCast(dVar.a(), GeckoMemCacheConfig.class, "com.byted.broadcast.lite");
    }

    private ResourceLoaderHelper() {
    }

    @JvmStatic
    public static final RequestTask a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, ? extends Object> map, Function1<? super Response, ab> function1) {
        Map<? extends String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Function1<? super Response, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "containerType");
        l.d(function12, "callback");
        IResourceLoaderService iResourceLoaderService = (IResourceLoaderService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IResourceLoaderService.class), IResourceLoaderService.class, "com.byted.broadcast.lite");
        RequestConfig requestConfig = new RequestConfig(annieResType);
        requestConfig.a(true);
        requestConfig.b(f1522a.a(bVar));
        if (map2 != null) {
            requestConfig.d().putAll(map2);
        }
        return iResourceLoaderService.a(str, requestConfig, function12);
    }

    @JvmStatic
    public static final RequestTask b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, ? extends Object> map, Function1<? super Response, ab> function1) {
        Map<? extends String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Function1<? super Response, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "containerType");
        l.d(function12, "callback");
        IResourceLoaderService iResourceLoaderService = (IResourceLoaderService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IResourceLoaderService.class), IResourceLoaderService.class, "com.byted.broadcast.lite");
        RequestConfig requestConfig = new RequestConfig(annieResType);
        requestConfig.b(f1522a.a(bVar));
        if (map2 != null) {
            requestConfig.d().putAll(map2);
        }
        return iResourceLoaderService.a(str, requestConfig, function12);
    }

    @JvmStatic
    public static final RequestTask a(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, ? extends Object> map) {
        Map<? extends String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "containerType");
        IResourceLoaderService iResourceLoaderService = (IResourceLoaderService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IResourceLoaderService.class), IResourceLoaderService.class, "com.byted.broadcast.lite");
        RequestConfig requestConfig = new RequestConfig(annieResType);
        requestConfig.b(f1522a.a(bVar));
        if (map2 != null) {
            requestConfig.d().putAll(map2);
        }
        return iResourceLoaderService.a(str, requestConfig);
    }

    @JvmStatic
    public static final RequestTask b(String str, AnnieResType annieResType, IHybridComponent.b bVar, Map<String, ? extends Object> map) {
        Map<? extends String, ? extends Object> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(annieResType, "resType");
        l.d(bVar, "containerType");
        IResourceLoaderService iResourceLoaderService = (IResourceLoaderService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IResourceLoaderService.class), IResourceLoaderService.class, "com.byted.broadcast.lite");
        RequestConfig requestConfig = new RequestConfig(annieResType);
        requestConfig.b(f1522a.a(bVar));
        requestConfig.c(true);
        if (map2 != null) {
            requestConfig.d().putAll(map2);
        }
        return iResourceLoaderService.a(str, requestConfig);
    }

    private final boolean a(IHybridComponent.b bVar) {
        int i = m.f1524a[bVar.ordinal()];
        if (i == 1) {
            return f1523b.getF1897b();
        }
        if (i == 2) {
            return f1523b.getF1896a();
        }
        throw new kotlin.l();
    }

    @JvmStatic
    public static final boolean a(String str) {
        if (str != null) {
            d<Boolean> dVar = a.G;
            l.b(dVar, "AnnieConfigSettingKeys.FORCE_USE_FOREST");
            Boolean a2 = dVar.a();
            l.b(a2, "AnnieConfigSettingKeys.FORCE_USE_FOREST.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return true;
            }
            d<Boolean> dVar2 = a.C;
            l.b(dVar2, "AnnieConfigSettingKeys.DISABLE_FOREST_LOADER");
            Boolean a3 = dVar2.a();
            l.b(a3, "AnnieConfigSettingKeys.DISABLE_FOREST_LOADER.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(a3, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                return false;
            }
            d<List<String>> dVar3 = a.D;
            l.b(dVar3, "AnnieConfigSettingKeys.GECKO_LOADER_WHITE_LIST");
            Iterator it = ((List) ZeusTransformUtils.preCheckCast(dVar3.a(), List.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
                l.b(str2, "regex");
                if (n.c(charSequence, (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean a() {
        d<Integer> dVar = a.ae;
        l.b(dVar, "AnnieConfigSettingKeys.RL_FOREST_RESOLUTION");
        return ((Number) ZeusTransformUtils.preCheckCast(dVar.a(), Number.class, "com.byted.broadcast.lite")).intValue() % 2 != 0;
    }
}
