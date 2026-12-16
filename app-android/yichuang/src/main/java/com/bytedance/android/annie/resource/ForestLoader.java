package com.bytedance.android.annie.resource;

import android.app.Application;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.service.alog.ALogger;
import com.bytedance.android.annie.service.setting.GeckoMemCacheConfig;
import com.bytedance.android.annie.service.setting.d;
import com.bytedance.forest.b.i;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.g;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.o;
import kotlin.p;

/* compiled from: ForestLoader.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0010\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R#\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/bytedance/android/annie/resource/ForestLoader;", "", "()V", "MEMORY_M_SIZE", "", "Tag", "", "forestClient", "Lcom/bytedance/forest/Forest;", "memoryConfig", "Lcom/bytedance/android/annie/service/setting/GeckoMemCacheConfig;", "kotlin.jvm.PlatformType", "getMemoryConfig", "()Lcom/bytedance/android/annie/service/setting/GeckoMemCacheConfig;", "memoryConfig$delegate", "Lkotlin/Lazy;", "getOrInitForestClient", "annie-forest_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ForestLoader {

    /* renamed from: a, reason: collision with root package name */
    public static final ForestLoader f1512a = new ForestLoader();

    /* renamed from: b, reason: collision with root package name */
    private static final g f1513b = h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1515a, Function0.class, "com.byted.broadcast.lite"));

    /* renamed from: c, reason: collision with root package name */
    private static volatile com.bytedance.forest.a f1514c;

    private final GeckoMemCacheConfig b() {
        return (GeckoMemCacheConfig) ZeusTransformUtils.preCheckCast(f1513b.a(), GeckoMemCacheConfig.class, "com.byted.broadcast.lite");
    }

    /* compiled from: ForestLoader.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/service/setting/GeckoMemCacheConfig;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.h.g$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a extends m implements Function0<GeckoMemCacheConfig> {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1515a = new a();

        a() {
            super(0);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final GeckoMemCacheConfig invoke() {
            d<GeckoMemCacheConfig> dVar = com.bytedance.android.annie.service.setting.a.M;
            l.b(dVar, "AnnieConfigSettingKeys.FOREST_MEM_CACHE_CONFIG");
            return (GeckoMemCacheConfig) ZeusTransformUtils.preCheckCast(dVar.a(), GeckoMemCacheConfig.class, "com.byted.broadcast.lite");
        }
    }

    private ForestLoader() {
    }

    public final com.bytedance.forest.a a() {
        Object f;
        if (f1514c == null) {
            try {
                o.a aVar = o.a;
                Application application = (Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(AnnieEnv.f1249c.a().getF976a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite");
                if (application == null) {
                    l.a();
                }
                com.bytedance.forest.b.g gVar = new com.bytedance.forest.b.g(CJPayConstant.TT_CJ_PAY_GECKO_HOST, new i(ResourceHelper.a(null, 1, null), ResourceHelper.a(), AnnieEnv.f1249c.a().getE(), AnnieEnv.f1249c.a().getG(), ResourceHelper.b(), "cn", false), (Map) null, 4, (kotlin.jvm.internal.g) null);
                ForestLoader forestLoader = f1512a;
                if (forestLoader.b().getF1898c() > 0) {
                    gVar.a(forestLoader.b().getF1898c() * 1048576);
                }
                gVar.a(true);
                f1514c = new com.bytedance.forest.a(application, gVar);
                f = o.f(ab.a);
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            Throwable c2 = o.c(f);
            if (c2 != null) {
                ALogger.f1693a.a("ForestLoader", c2);
            }
        }
        return f1514c;
    }
}
