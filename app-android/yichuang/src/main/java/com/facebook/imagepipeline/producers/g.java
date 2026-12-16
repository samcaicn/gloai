package com.facebook.imagepipeline.producers;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;

/* compiled from: BitmapMemoryCacheKeyMultiplexProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g extends ad<Pair<com.facebook.cache.a.d, String>, com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
    private final com.facebook.imagepipeline.c.f b;

    @Override // com.facebook.imagepipeline.producers.ad
    public /* synthetic */ com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        return a2((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast((Closeable) ZeusTransformUtils.wrapperContextForParams(aVar, Closeable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    @Override // com.facebook.imagepipeline.producers.ad
    public /* synthetic */ Pair<com.facebook.cache.a.d, String> b(ak akVar) {
        return a((ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.facebook.imagepipeline.c.f fVar, aj ajVar) {
        super((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        com.facebook.imagepipeline.c.f fVar2 = (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = fVar2;
    }

    public Pair<com.facebook.cache.a.d, String> a(ak akVar) {
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return Pair.create(this.b.a(akVar2.a(), akVar2.d()), c(akVar2));
    }

    /* renamed from: a, reason: avoid collision after fix types in other method */
    public com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a2(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
        return com.facebook.common.g.a.b(aVar);
    }

    private String c(ak akVar) {
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!akVar2.a().w()) {
            return akVar2.b();
        }
        return String.valueOf(akVar2.e().a());
    }
}
