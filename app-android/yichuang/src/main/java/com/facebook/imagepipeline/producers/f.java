package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BitmapMemoryCacheGetProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f extends h {
    @Override // com.facebook.imagepipeline.producers.h
    public Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a(Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer, com.facebook.cache.a.d dVar, boolean z) {
        Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return consumer2;
    }

    @Override // com.facebook.imagepipeline.producers.h
    public String a() {
        return "BitmapMemoryCacheGetProducer";
    }

    public f(com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar, com.facebook.imagepipeline.c.f fVar, aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        super((com.facebook.imagepipeline.c.p) ZeusTransformUtils.wrapperContextForParams(pVar, com.facebook.imagepipeline.c.p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }
}
