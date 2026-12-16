package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BitmapPrepareProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class i implements aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
    private final aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a;
    private final int b;
    private final int c;
    private final boolean d;

    public i(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar, int i, int i2, boolean z) {
        aj ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(i <= i2);
        this.a = (aj) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(ajVar2), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = i;
        this.c = i2;
        this.d = z;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer, ak akVar) {
        Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (akVar2.f() && !this.d) {
            this.a.a(consumer2, akVar2);
        } else {
            this.a.a(new a(consumer2, this.b, this.c), akVar2);
        }
    }

    /* compiled from: BitmapPrepareProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a extends m<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>, com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
        private final int a;
        private final int b;

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            a((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        a(Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer, int i, int i2) {
            super((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.a = i;
            this.b = i2;
        }

        public void a(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar, int i) {
            a(aVar);
            d().b(aVar, i);
        }

        private void a(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
            com.facebook.imagepipeline.g.c cVar;
            Bitmap f;
            int rowBytes;
            if (aVar == null || !aVar.d() || (cVar = (com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) == null || cVar.c() || !ZeusTransformUtils.instanceOf(cVar, com.facebook.imagepipeline.g.d.class) || (f = ((com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(cVar, com.facebook.imagepipeline.g.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f()) == null || (rowBytes = f.getRowBytes() * f.getHeight()) < this.a || rowBytes > this.b) {
                return;
            }
            f.prepareToDraw();
        }
    }
}
