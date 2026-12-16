package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.k.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: EncodedMemoryCacheProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class r implements aj<com.facebook.imagepipeline.g.e> {
    private final com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.common.f.h> a;
    private final com.facebook.imagepipeline.c.f b;
    private final aj<com.facebook.imagepipeline.g.e> c;

    public r(com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.common.f.h> pVar, com.facebook.imagepipeline.c.f fVar, aj<com.facebook.imagepipeline.g.e> ajVar) {
        com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.common.f.h> pVar2 = (com.facebook.imagepipeline.c.p) ZeusTransformUtils.wrapperContextForParams(pVar, com.facebook.imagepipeline.c.p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.c.f fVar2 = (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aj<com.facebook.imagepipeline.g.e> ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = pVar2;
        this.b = fVar2;
        this.c = ajVar2;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        boolean b;
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("EncodedMemoryCacheProducer#produceResults");
            }
            String b2 = akVar2.b();
            am c = akVar2.c();
            c.a(b2, "EncodedMemoryCacheProducer");
            com.facebook.cache.a.d c2 = this.b.c(akVar2.a(), akVar2.d());
            com.facebook.common.g.a<com.facebook.common.f.h> a2 = this.a.a((com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.common.f.h>) c2);
            try {
                if (a2 != null) {
                    com.facebook.imagepipeline.g.e eVar = new com.facebook.imagepipeline.g.e(a2);
                    try {
                        c.a(b2, "EncodedMemoryCacheProducer", c.c(b2) ? com.facebook.common.internal.e.a("cached_value_found", "true") : null);
                        c.a(b2, "EncodedMemoryCacheProducer", true);
                        consumer2.b(1.0f);
                        consumer2.b(eVar, 1);
                        if (b) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        com.facebook.imagepipeline.g.e.d(eVar);
                    }
                }
                if (akVar2.e().a() >= b.EnumC0128b.ENCODED_MEMORY_CACHE.a()) {
                    c.a(b2, "EncodedMemoryCacheProducer", c.c(b2) ? com.facebook.common.internal.e.a("cached_value_found", "false") : null);
                    c.a(b2, "EncodedMemoryCacheProducer", false);
                    consumer2.b(null, 1);
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                        return;
                    }
                    return;
                }
                a aVar = new a(consumer2, this.a, c2, akVar2.a().r());
                c.a(b2, "EncodedMemoryCacheProducer", c.c(b2) ? com.facebook.common.internal.e.a("cached_value_found", "false") : null);
                this.c.a(aVar, akVar2);
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
            } finally {
                com.facebook.common.g.a.c(a2);
            }
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    /* compiled from: EncodedMemoryCacheProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a extends m<com.facebook.imagepipeline.g.e, com.facebook.imagepipeline.g.e> {
        private final com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.common.f.h> a;
        private final com.facebook.cache.a.d b;
        private final boolean c;

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            a((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.facebook.imagepipeline.producers.Consumer<com.facebook.imagepipeline.g.e> r3, com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.common.f.h> r4, com.facebook.cache.a.d r5, boolean r6) {
            /*
                r2 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                com.facebook.imagepipeline.producers.Consumer r3 = (com.facebook.imagepipeline.producers.Consumer) r3
                java.lang.Class<com.facebook.imagepipeline.c.p> r0 = com.facebook.imagepipeline.c.p.class
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.facebook.imagepipeline.c.p r4 = (com.facebook.imagepipeline.c.p) r4
                java.lang.Class<com.facebook.cache.a.d> r0 = com.facebook.cache.a.d.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                com.facebook.cache.a.d r5 = (com.facebook.cache.a.d) r5
                r2.<init>(r3)
                r2.a = r4
                r2.b = r5
                r2.c = r6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.r.a.<init>(com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.c.p, com.facebook.cache.a.d, boolean):void");
        }

        public void a(com.facebook.imagepipeline.g.e eVar, int i) {
            boolean b;
            try {
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a("EncodedMemoryCacheProducer#onNewResultImpl");
                }
                if (!b(i) && eVar != null && !c(i, 10) && eVar.k() != com.facebook.d.c.a) {
                    com.facebook.common.g.a<com.facebook.common.f.h> c = eVar.c();
                    if (c != null) {
                        try {
                            com.facebook.common.g.a<com.facebook.common.f.h> a = this.c ? this.a.a(this.b, c) : null;
                            if (a != null) {
                                try {
                                    com.facebook.imagepipeline.g.e eVar2 = new com.facebook.imagepipeline.g.e(a);
                                    eVar2.b(eVar);
                                    try {
                                        d().b(1.0f);
                                        d().b(eVar2, i);
                                        if (b) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    } finally {
                                        com.facebook.imagepipeline.g.e.d(eVar2);
                                    }
                                } finally {
                                    com.facebook.common.g.a.c(a);
                                }
                            }
                        } finally {
                            com.facebook.common.g.a.c(c);
                        }
                    }
                    d().b(eVar, i);
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                        return;
                    }
                    return;
                }
                d().b(eVar, i);
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
            } finally {
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
            }
        }
    }
}
