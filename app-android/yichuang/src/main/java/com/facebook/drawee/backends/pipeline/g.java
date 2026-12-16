package com.facebook.drawee.backends.pipeline;

import android.content.res.Resources;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.k;
import com.facebook.imagepipeline.c.p;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* compiled from: PipelineDraweeControllerFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    private Resources a;
    private com.facebook.drawee.a.a b;
    private com.facebook.imagepipeline.f.a c;
    private Executor d;
    private p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> e;

    @Nullable
    private com.facebook.common.internal.d<com.facebook.imagepipeline.f.a> f;

    @Nullable
    private k<Boolean> g;

    @Nullable
    private Set<com.facebook.drawee.b.e> h;

    public void a(Resources resources, com.facebook.drawee.a.a aVar, com.facebook.imagepipeline.f.a aVar2, Executor executor, p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar, @Nullable com.facebook.common.internal.d<com.facebook.imagepipeline.f.a> dVar, @Nullable k<Boolean> kVar, @Nullable Set<com.facebook.drawee.b.e> set) {
        com.facebook.imagepipeline.f.a aVar3 = (com.facebook.imagepipeline.f.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.facebook.imagepipeline.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar2 = (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        k<Boolean> kVar2 = (k) ZeusTransformUtils.wrapperContextForParams(kVar, k.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Set<com.facebook.drawee.b.e> set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = resources;
        this.b = aVar;
        this.c = aVar3;
        this.d = executor2;
        this.e = pVar2;
        this.f = dVar;
        this.g = kVar2;
        this.h = set2;
    }

    public d a() {
        d a = a(this.a, this.b, this.c, this.d, this.e, this.f);
        k<Boolean> kVar = this.g;
        if (kVar != null) {
            a.a(((Boolean) ZeusTransformUtils.preCheckCast(kVar.get(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue());
        }
        return a;
    }

    public d a(Resources resources, com.facebook.drawee.a.a aVar, com.facebook.imagepipeline.f.a aVar2, Executor executor, p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar, @Nullable com.facebook.common.internal.d<com.facebook.imagepipeline.f.a> dVar) {
        return new d(resources, aVar, (com.facebook.imagepipeline.f.a) ZeusTransformUtils.wrapperContextForParams(aVar2, com.facebook.imagepipeline.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (p) ZeusTransformUtils.wrapperContextForParams(pVar, p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), dVar);
    }

    @Nullable
    public Set<com.facebook.drawee.b.e> b() {
        return this.h;
    }
}
