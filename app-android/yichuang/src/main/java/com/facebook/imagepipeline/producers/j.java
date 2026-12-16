package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BranchOnSeparateImagesProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j implements aj<com.facebook.imagepipeline.g.e> {
    private final aj<com.facebook.imagepipeline.g.e> a;
    private final aj<com.facebook.imagepipeline.g.e> b;

    public j(aj<com.facebook.imagepipeline.g.e> ajVar, aj<com.facebook.imagepipeline.g.e> ajVar2) {
        aj<com.facebook.imagepipeline.g.e> ajVar3 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aj<com.facebook.imagepipeline.g.e> ajVar4 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar2, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = ajVar3;
        this.b = ajVar4;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a.a(new a(consumer2, akVar2), akVar2);
    }

    /* compiled from: BranchOnSeparateImagesProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a extends m<com.facebook.imagepipeline.g.e, com.facebook.imagepipeline.g.e> {
        final /* synthetic */ j a;
        private ak b;

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            a((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private a(com.facebook.imagepipeline.producers.j r3, com.facebook.imagepipeline.producers.Consumer<com.facebook.imagepipeline.g.e> r4, com.facebook.imagepipeline.producers.ak r5) {
            /*
                r2 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.facebook.imagepipeline.producers.Consumer r4 = (com.facebook.imagepipeline.producers.Consumer) r4
                java.lang.Class<com.facebook.imagepipeline.producers.ak> r0 = com.facebook.imagepipeline.producers.ak.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                com.facebook.imagepipeline.producers.ak r5 = (com.facebook.imagepipeline.producers.ak) r5
                r2.a = r3
                r2.<init>(r4)
                r2.b = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.j.a.<init>(com.facebook.imagepipeline.producers.j, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.ak):void");
        }

        public void a(com.facebook.imagepipeline.g.e eVar, int i) {
            com.facebook.imagepipeline.k.b a = this.b.a();
            boolean a2 = a(i);
            boolean a3 = bb.a(eVar, a.g());
            if (eVar != null && (a3 || a.l())) {
                if (a2 && a3) {
                    d().b(eVar, i);
                } else {
                    d().b(eVar, a(i, 1));
                }
            }
            if (!a2 || a3) {
                return;
            }
            com.facebook.imagepipeline.g.e.d(eVar);
            this.a.b.a(d(), this.b);
        }

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a(Throwable th) {
            this.a.b.a(d(), this.b);
        }
    }
}
