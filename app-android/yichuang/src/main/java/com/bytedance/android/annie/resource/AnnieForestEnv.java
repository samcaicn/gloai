package com.bytedance.android.annie.resource;

import android.os.AsyncTask;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.service.IAnnieService;
import com.bytedance.android.annie.service.params.IAnnieParamsService;
import com.bytedance.android.annie.service.params.UrlParamsProvider;
import com.bytedance.android.annie.service.resource.IResourceLoaderService;
import com.bytedance.android.annie.service.setting.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.l;

/* compiled from: AnnieForestEnv.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\nH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Lcom/bytedance/android/annie/resource/AnnieForestEnv;", "", "()V", "hasInit", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getHasInit", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setHasInit", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "init", "", "initDefaultDomain", "annie-forest_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.h.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieForestEnv {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieForestEnv f1495a = new AnnieForestEnv();

    /* renamed from: b, reason: collision with root package name */
    private static volatile AtomicBoolean f1496b = new AtomicBoolean(false);

    private AnnieForestEnv() {
    }

    public final void a() {
        if (f1496b.compareAndSet(false, true)) {
            b();
            ((IAnnieParamsService) ZeusTransformUtils.preCheckCast(AnnieEnv.f1249c.a(IAnnieParamsService.class), IAnnieParamsService.class, "com.byted.broadcast.lite")).a((UrlParamsProvider) ZeusTransformUtils.preCheckCast(new a(), UrlParamsProvider.class, "com.byted.broadcast.lite"));
            AnnieEnv.f1249c.a(IResourceLoaderService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new AnnieForestResourceLoader(), IAnnieService.class, "com.byted.broadcast.lite"));
            d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.ai;
            l.b(dVar, "AnnieConfigSettingKeys.PRE_INIT_FOREST_CLIENT");
            Boolean a2 = dVar.a();
            l.b(a2, "AnnieConfigSettingKeys.P…_INIT_FOREST_CLIENT.value");
            if (((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                AsyncTask.THREAD_POOL_EXECUTOR.execute((Runnable) ZeusTransformUtils.preCheckCast(b.f1497a, Runnable.class, "com.byted.broadcast.lite"));
            }
        }
    }

    /* compiled from: AnnieForestEnv.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/annie/resource/AnnieForestEnv$init$1", "Lcom/bytedance/android/annie/service/params/UrlParamsProvider;", "provide", "", "", "url", "type", "Lcom/bytedance/android/annie/api/card/IHybridComponent$HybridType;", "annie-forest_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.h.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements UrlParamsProvider {
        a() {
        }

        @Override // com.bytedance.android.annie.service.params.UrlParamsProvider
        public Map<String, String> a(String str, IHybridComponent.b bVar) {
            l.d(str, "url");
            l.d(bVar, "type");
            if (bVar == IHybridComponent.b.H5) {
                d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.ad;
                l.b(dVar, "AnnieConfigSettingKeys.DISABLE_MULTI_VERSION_QUERY");
                if (!((Boolean) ZeusTransformUtils.preCheckCast(dVar.a(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !ResourceLoaderHelper.a(str) && com.bytedance.forest.chain.fetchers.a.a.a(str)) {
                    return com.bytedance.forest.chain.fetchers.a.a.a();
                }
            }
            return (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnnieForestEnv.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.h.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public static final b f1497a = new b();

        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ForestLoader.f1512a.a();
        }
    }

    private final void b() {
        com.bytedance.forest.chain.fetchers.a.a.a(s.b(new String[]{"lf-webcast-gr-sourcecdn.bytegecko.com", "lf-dy-gr-sourcecdn.bytegecko.com", "lf-tt-gr-sourcecdn.bytegecko.com", "lf-hs-gr-sourcecdn.bytegecko.com", "lf-xg-gr-sourcecdn.bytegecko.com", "lf-normal-gr-sourcecdn.bytegecko.com"}));
    }
}
