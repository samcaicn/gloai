package com.facebook.imagepipeline.producers;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.k.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: DiskCacheWriteProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class o implements aj<com.facebook.imagepipeline.g.e> {
    private final com.facebook.imagepipeline.c.e a;
    private final com.facebook.imagepipeline.c.e b;
    private final HashMap<String, com.facebook.imagepipeline.c.e> c;
    private final com.facebook.imagepipeline.c.f d;
    private final aj<com.facebook.imagepipeline.g.e> e;

    public o(com.facebook.imagepipeline.c.e eVar, com.facebook.imagepipeline.c.e eVar2, HashMap<String, com.facebook.imagepipeline.c.e> hashMap, com.facebook.imagepipeline.c.f fVar, aj<com.facebook.imagepipeline.g.e> ajVar) {
        com.facebook.imagepipeline.c.f fVar2 = (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aj<com.facebook.imagepipeline.g.e> ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = eVar;
        this.b = eVar2;
        this.c = hashMap;
        this.d = fVar2;
        this.e = ajVar2;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        b((Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private void b(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer<com.facebook.imagepipeline.g.e> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (akVar2.e().a() >= b.EnumC0128b.DISK_CACHE.a()) {
            consumer2.b(null, 1);
            return;
        }
        if (akVar2.a().p()) {
            consumer2 = new a(consumer2, akVar2, this.a, this.b, this.c, this.d);
        }
        this.e.a(consumer2, akVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DiskCacheWriteProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends m<com.facebook.imagepipeline.g.e, com.facebook.imagepipeline.g.e> {
        private final ak a;
        private final com.facebook.imagepipeline.c.e b;
        private final com.facebook.imagepipeline.c.e c;
        private final HashMap<String, com.facebook.imagepipeline.c.e> d;
        private final com.facebook.imagepipeline.c.f e;

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            a((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private a(com.facebook.imagepipeline.producers.Consumer<com.facebook.imagepipeline.g.e> r3, com.facebook.imagepipeline.producers.ak r4, com.facebook.imagepipeline.c.e r5, com.facebook.imagepipeline.c.e r6, java.util.HashMap<java.lang.String, com.facebook.imagepipeline.c.e> r7, com.facebook.imagepipeline.c.f r8) {
            /*
                r2 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                com.facebook.imagepipeline.producers.Consumer r3 = (com.facebook.imagepipeline.producers.Consumer) r3
                java.lang.Class<com.facebook.imagepipeline.producers.ak> r0 = com.facebook.imagepipeline.producers.ak.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.facebook.imagepipeline.producers.ak r4 = (com.facebook.imagepipeline.producers.ak) r4
                java.lang.Class<com.facebook.imagepipeline.c.f> r0 = com.facebook.imagepipeline.c.f.class
                java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
                com.facebook.imagepipeline.c.f r8 = (com.facebook.imagepipeline.c.f) r8
                r2.<init>(r3)
                r2.a = r4
                r2.b = r5
                r2.c = r6
                r2.d = r7
                r2.e = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.o.a.<init>(com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.ak, com.facebook.imagepipeline.c.e, com.facebook.imagepipeline.c.e, java.util.HashMap, com.facebook.imagepipeline.c.f):void");
        }

        public void a(com.facebook.imagepipeline.g.e eVar, int i) {
            if (b(i) || eVar == null || c(i, 10) || eVar.k() == com.facebook.d.c.a) {
                d().b(eVar, i);
                return;
            }
            com.facebook.imagepipeline.k.b a = this.a.a();
            com.facebook.cache.a.d c = this.e.c(a, this.a.d());
            if (a.a() == b.a.SMALL) {
                this.c.a(c, eVar);
            } else if (a.a() == b.a.CUSTOM && !TextUtils.isEmpty(a.o())) {
                com.facebook.imagepipeline.c.e eVar2 = (com.facebook.imagepipeline.c.e) ZeusTransformUtils.preCheckCast(this.d.get(a.o()), com.facebook.imagepipeline.c.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (eVar2 != null) {
                    eVar2.a(c, eVar);
                } else {
                    this.b.a(c, eVar);
                }
            } else {
                this.b.a(c, eVar);
            }
            d().b(eVar, i);
        }
    }
}
