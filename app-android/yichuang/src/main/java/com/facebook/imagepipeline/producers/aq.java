package com.facebook.imagepipeline.producers;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ResizedImageCacheKeyMultiplexProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class aq extends q {
    private final com.facebook.imagepipeline.c.f b;

    @Override // com.facebook.imagepipeline.producers.q, com.facebook.imagepipeline.producers.ad
    public /* synthetic */ Pair<com.facebook.cache.a.d, String> b(ak akVar) {
        return a((ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public aq(com.facebook.imagepipeline.c.f r3, com.facebook.imagepipeline.producers.aj r4) {
        /*
            r2 = this;
            java.lang.Class<com.facebook.imagepipeline.c.f> r0 = com.facebook.imagepipeline.c.f.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            com.facebook.imagepipeline.c.f r3 = (com.facebook.imagepipeline.c.f) r3
            java.lang.Class<com.facebook.imagepipeline.producers.aj> r0 = com.facebook.imagepipeline.producers.aj.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            com.facebook.imagepipeline.producers.aj r4 = (com.facebook.imagepipeline.producers.aj) r4
            r2.<init>(r3, r4)
            r2.b = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.aq.<init>(com.facebook.imagepipeline.c.f, com.facebook.imagepipeline.producers.aj):void");
    }

    @Override // com.facebook.imagepipeline.producers.q
    public Pair<com.facebook.cache.a.d, String> a(ak akVar) {
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return Pair.create(this.b.d(akVar2.a(), akVar2.d()), c(akVar2));
    }

    private String c(ak akVar) {
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!akVar2.a().w()) {
            return akVar2.b();
        }
        return String.valueOf(akVar2.e().a());
    }
}
