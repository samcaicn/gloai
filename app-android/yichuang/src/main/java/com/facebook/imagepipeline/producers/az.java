package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: ThumbnailBranchProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class az implements aj<com.facebook.imagepipeline.g.e> {
    private final ba<com.facebook.imagepipeline.g.e>[] a;

    static /* synthetic */ boolean a(az azVar, int i, Consumer consumer, ak akVar) {
        return azVar.a(i, (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public az(ba<com.facebook.imagepipeline.g.e>... baVarArr) {
        ba<com.facebook.imagepipeline.g.e>[] baVarArr2 = (ba[]) com.facebook.common.internal.h.a(baVarArr);
        this.a = baVarArr2;
        com.facebook.common.internal.h.a(0, baVarArr2.length);
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer<com.facebook.imagepipeline.g.e> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (akVar2.a().g() == null) {
            consumer2.b(null, 1);
        } else {
            if (a(0, consumer2, akVar2)) {
                return;
            }
            consumer2.b(null, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ThumbnailBranchProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a extends m<com.facebook.imagepipeline.g.e, com.facebook.imagepipeline.g.e> {
        final /* synthetic */ az a;
        private final ak b;
        private final int c;
        private final com.facebook.imagepipeline.common.d d;

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            a((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.facebook.imagepipeline.producers.az r3, com.facebook.imagepipeline.producers.Consumer<com.facebook.imagepipeline.g.e> r4, com.facebook.imagepipeline.producers.ak r5, int r6) {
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
                r2.c = r6
                com.facebook.imagepipeline.k.b r3 = r5.a()
                com.facebook.imagepipeline.common.d r3 = r3.g()
                r2.d = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.az.a.<init>(com.facebook.imagepipeline.producers.az, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.ak, int):void");
        }

        public void a(com.facebook.imagepipeline.g.e eVar, int i) {
            if (eVar != null && (b(i) || bb.a(eVar, this.d))) {
                d().b(eVar, i);
            } else if (a(i)) {
                com.facebook.imagepipeline.g.e.d(eVar);
                if (az.a(this.a, this.c + 1, d(), this.b)) {
                    return;
                }
                d().b(null, 1);
            }
        }

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a(Throwable th) {
            if (az.a(this.a, this.c + 1, d(), this.b)) {
                return;
            }
            d().b(th);
        }
    }

    private boolean a(int i, Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        int a2 = a(i, akVar2.a().g());
        if (a2 == -1) {
            return false;
        }
        this.a[a2].a(new a(this, consumer2, akVar2, a2), akVar2);
        return true;
    }

    private int a(int i, com.facebook.imagepipeline.common.d dVar) {
        while (true) {
            ba<com.facebook.imagepipeline.g.e>[] baVarArr = this.a;
            if (i >= baVarArr.length) {
                return -1;
            }
            if (baVarArr[i].a(dVar)) {
                return i;
            }
            i++;
        }
    }
}
