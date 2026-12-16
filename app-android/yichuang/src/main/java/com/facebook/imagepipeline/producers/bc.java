package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.InputStream;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* compiled from: WebpTranscodeProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class bc implements aj<com.facebook.imagepipeline.g.e> {
    private final Executor a;
    private final com.facebook.common.f.i b;
    private final aj<com.facebook.imagepipeline.g.e> c;

    static /* synthetic */ void a(bc bcVar, com.facebook.imagepipeline.g.e eVar, Consumer consumer, ak akVar) {
        bcVar.a(eVar, (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public bc(Executor executor, com.facebook.common.f.i iVar, aj<com.facebook.imagepipeline.g.e> ajVar) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.i iVar2 = (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aj ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = (Executor) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(executor2), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (com.facebook.common.f.i) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(iVar2), com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (aj) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(ajVar2), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c.a(new a(this, consumer2, akVar2), akVar2);
    }

    /* compiled from: WebpTranscodeProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a extends m<com.facebook.imagepipeline.g.e, com.facebook.imagepipeline.g.e> {
        final /* synthetic */ bc a;
        private final ak b;
        private com.facebook.common.j.e c;

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(@Nullable Object obj, int i) {
            a((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.facebook.imagepipeline.producers.bc r3, com.facebook.imagepipeline.producers.Consumer<com.facebook.imagepipeline.g.e> r4, com.facebook.imagepipeline.producers.ak r5) {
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
                com.facebook.common.j.e r3 = com.facebook.common.j.e.UNSET
                r2.c = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.bc.a.<init>(com.facebook.imagepipeline.producers.bc, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.ak):void");
        }

        public void a(@Nullable com.facebook.imagepipeline.g.e eVar, int i) {
            if (this.c == com.facebook.common.j.e.UNSET && eVar != null) {
                this.c = bc.b(eVar);
            }
            if (this.c == com.facebook.common.j.e.NO) {
                d().b(eVar, i);
                return;
            }
            if (a(i)) {
                if (this.c == com.facebook.common.j.e.YES && eVar != null) {
                    bc.a(this.a, eVar, d(), this.b);
                } else {
                    d().b(eVar, i);
                }
            }
        }
    }

    private void a(com.facebook.imagepipeline.g.e eVar, Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.internal.h.a(eVar);
        String str = "WebpTranscodeProducer";
        this.a.execute(new au<com.facebook.imagepipeline.g.e>(this, consumer2, akVar2.c(), str, akVar2.b(), com.facebook.imagepipeline.g.e.a(eVar)) { // from class: com.facebook.imagepipeline.producers.bc.1
            final /* synthetic */ com.facebook.imagepipeline.g.e b;
            final /* synthetic */ bc c;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.facebook.imagepipeline.producers.Consumer r4 = (com.facebook.imagepipeline.producers.Consumer) r4
                    java.lang.Class<com.facebook.imagepipeline.producers.am> r0 = com.facebook.imagepipeline.producers.am.class
                    java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                    com.facebook.imagepipeline.producers.am r5 = (com.facebook.imagepipeline.producers.am) r5
                    r2.c = r3
                    r2.b = r8
                    r2.<init>(r4, r5, r6, r7)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.bc.AnonymousClass1.<init>(com.facebook.imagepipeline.producers.bc, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.am, java.lang.String, java.lang.String, com.facebook.imagepipeline.g.e):void");
            }

            @Override // com.facebook.imagepipeline.producers.au, com.facebook.common.b.h
            public /* synthetic */ void a(Object obj) {
                b((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.facebook.common.b.h
            public /* synthetic */ void b(Object obj) {
                a((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.facebook.common.b.h
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public com.facebook.imagepipeline.g.e c() throws Exception {
                com.facebook.common.f.k a2 = this.c.b.a();
                try {
                    bc.b(this.b, a2);
                    com.facebook.common.g.a a3 = com.facebook.common.g.a.a(a2.a());
                    try {
                        com.facebook.imagepipeline.g.e eVar2 = new com.facebook.imagepipeline.g.e((com.facebook.common.g.a<com.facebook.common.f.h>) a3);
                        eVar2.b(this.b);
                        return eVar2;
                    } finally {
                        com.facebook.common.g.a.c(a3);
                    }
                } finally {
                    a2.close();
                }
            }

            public void a(com.facebook.imagepipeline.g.e eVar2) {
                com.facebook.imagepipeline.g.e.d(eVar2);
            }

            public void b(com.facebook.imagepipeline.g.e eVar2) {
                com.facebook.imagepipeline.g.e.d(this.b);
                super.a((AnonymousClass1) eVar2);
            }

            @Override // com.facebook.imagepipeline.producers.au, com.facebook.common.b.h
            public void a(Exception exc) {
                com.facebook.imagepipeline.g.e.d(this.b);
                super.a(exc);
            }

            @Override // com.facebook.imagepipeline.producers.au, com.facebook.common.b.h
            public void b() {
                com.facebook.imagepipeline.g.e.d(this.b);
                super.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static com.facebook.common.j.e b(com.facebook.imagepipeline.g.e eVar) {
        com.facebook.common.internal.h.a(eVar);
        com.facebook.d.c c = com.facebook.d.d.c(eVar.d());
        if (com.facebook.d.b.b(c)) {
            if (com.facebook.imagepipeline.nativecode.f.a() == null) {
                return com.facebook.common.j.e.NO;
            }
            return com.facebook.common.j.e.a(!r0.a(c));
        }
        if (c == com.facebook.d.c.a) {
            return com.facebook.common.j.e.UNSET;
        }
        return com.facebook.common.j.e.NO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(com.facebook.imagepipeline.g.e eVar, com.facebook.common.f.k kVar) throws Exception {
        InputStream d = eVar.d();
        com.facebook.d.c c = com.facebook.d.d.c(d);
        if (c == com.facebook.d.b.f || c == com.facebook.d.b.h) {
            com.facebook.imagepipeline.nativecode.f.a().a(d, kVar, 80);
            eVar.a(com.facebook.d.b.a);
        } else {
            if (c == com.facebook.d.b.g || c == com.facebook.d.b.i) {
                com.facebook.imagepipeline.nativecode.f.a().a(d, kVar);
                eVar.a(com.facebook.d.b.b);
                return;
            }
            throw new IllegalArgumentException("Wrong image format");
        }
    }
}
