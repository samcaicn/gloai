package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: PostprocessedBitmapMemoryCacheProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ah implements aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
    private final com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> a;
    private final com.facebook.imagepipeline.c.f b;
    private final aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> c;

    public String a() {
        return "PostprocessedBitmapMemoryCacheProducer";
    }

    public ah(com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar, com.facebook.imagepipeline.c.f fVar, aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar2 = (com.facebook.imagepipeline.c.p) ZeusTransformUtils.wrapperContextForParams(pVar, com.facebook.imagepipeline.c.p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.c.f fVar2 = (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = pVar2;
        this.b = fVar2;
        this.c = ajVar2;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer, ak akVar) {
        Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        am c = akVar2.c();
        String b = akVar2.b();
        com.facebook.imagepipeline.k.b a2 = akVar2.a();
        Object d = akVar2.d();
        com.facebook.imagepipeline.k.d u = a2.u();
        if (u == null || u.b() == null) {
            this.c.a(consumer2, akVar2);
            return;
        }
        c.a(b, a());
        com.facebook.cache.a.d b2 = this.b.b(a2, d);
        com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a3 = this.a.a((com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c>) b2);
        if (a3 != null) {
            c.a(b, a(), c.c(b) ? com.facebook.common.internal.e.a("cached_value_found", "true") : null);
            c.a(b, "PostprocessedBitmapMemoryCacheProducer", true);
            consumer2.b(1.0f);
            consumer2.b(a3, 1);
            a3.close();
            return;
        }
        a aVar = new a(consumer2, b2, ZeusTransformUtils.instanceOf(u, com.facebook.imagepipeline.k.e.class), this.a, akVar2.a().r());
        c.a(b, a(), c.c(b) ? com.facebook.common.internal.e.a("cached_value_found", "false") : null);
        this.c.a(aVar, akVar2);
    }

    /* compiled from: PostprocessedBitmapMemoryCacheProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends m<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>, com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
        private final com.facebook.cache.a.d a;
        private final boolean b;
        private final com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> c;
        private final boolean d;

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            a((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.facebook.imagepipeline.producers.Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> r3, com.facebook.cache.a.d r4, boolean r5, com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> r6, boolean r7) {
            /*
                r2 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                com.facebook.imagepipeline.producers.Consumer r3 = (com.facebook.imagepipeline.producers.Consumer) r3
                java.lang.Class<com.facebook.cache.a.d> r0 = com.facebook.cache.a.d.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.facebook.cache.a.d r4 = (com.facebook.cache.a.d) r4
                java.lang.Class<com.facebook.imagepipeline.c.p> r0 = com.facebook.imagepipeline.c.p.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                com.facebook.imagepipeline.c.p r6 = (com.facebook.imagepipeline.c.p) r6
                r2.<init>(r3)
                r2.a = r4
                r2.b = r5
                r2.c = r6
                r2.d = r7
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.ah.a.<init>(com.facebook.imagepipeline.producers.Consumer, com.facebook.cache.a.d, boolean, com.facebook.imagepipeline.c.p, boolean):void");
        }

        public void a(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar, int i) {
            if (aVar == null) {
                if (a(i)) {
                    d().b(null, i);
                }
            } else if (!b(i) || this.b) {
                com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a = this.d ? this.c.a(this.a, aVar) : null;
                try {
                    d().b(1.0f);
                    Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> d = d();
                    if (a != null) {
                        aVar = a;
                    }
                    d.b(aVar, i);
                } finally {
                    com.facebook.common.g.a.c(a);
                }
            }
        }
    }
}
