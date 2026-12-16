package com.ss.android.ugc.effectmanager;

import com.ss.android.ugc.effectmanager.c;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;

/* compiled from: DownloadableModelSupport.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class b {
    static c a = new c.a();
    private static b b;
    private a c;

    /* renamed from: d, reason: collision with root package name */
    private DownloadableModelSupportEffectFetcher f308d;

    private b() {
    }

    public static void a(a aVar) {
        AlgorithmResourceManager.a(aVar.a());
        b bVar = new b();
        b = bVar;
        bVar.c = aVar;
    }

    public static boolean a() {
        return AlgorithmResourceManager.e();
    }

    public static b b() {
        b bVar = b;
        if (bVar != null) {
            return bVar;
        }
        throw new IllegalStateException("downloadableModelSupport not initialize");
    }

    public boolean a(e eVar, Effect effect) {
        return AlgorithmResourceManager.d().a(eVar.a(), effect);
    }

    public com.ss.android.ugc.effectmanager.effect.a.a c() {
        if (this.f308d == null) {
            this.f308d = new DownloadableModelSupportEffectFetcher();
        }
        return this.f308d;
    }
}
