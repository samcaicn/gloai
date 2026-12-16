package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.k.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BitmapMemoryCacheProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h implements aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
    private final com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> a;
    private final com.facebook.imagepipeline.c.f b;
    private final aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> c;

    public String a() {
        return "BitmapMemoryCacheProducer";
    }

    public h(com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar, com.facebook.imagepipeline.c.f fVar, aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar) {
        com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c> pVar2 = (com.facebook.imagepipeline.c.p) ZeusTransformUtils.wrapperContextForParams(pVar, com.facebook.imagepipeline.c.p.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.c.f fVar2 = (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = pVar2;
        this.b = fVar2;
        this.c = ajVar2;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer, ak akVar) {
        boolean b;
        Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("BitmapMemoryCacheProducer#produceResults");
            }
            am c = akVar2.c();
            String b2 = akVar2.b();
            c.a(b2, a());
            com.facebook.cache.a.d a = this.b.a(akVar2.a(), akVar2.d());
            com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a2 = this.a.a((com.facebook.imagepipeline.c.p<com.facebook.cache.a.d, com.facebook.imagepipeline.g.c>) a);
            if (a2 != null) {
                boolean c2 = ((com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(a2.a(), com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h().c();
                if (c2) {
                    c.a(b2, a(), c.c(b2) ? com.facebook.common.internal.e.a("cached_value_found", "true") : null);
                    c.a(b2, a(), true);
                    consumer2.b(1.0f);
                }
                consumer2.b(a2, b.a(c2));
                a2.close();
                if (c2) {
                    if (b) {
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (akVar2.e().a() >= b.EnumC0128b.BITMAP_MEMORY_CACHE.a()) {
                c.a(b2, a(), c.c(b2) ? com.facebook.common.internal.e.a("cached_value_found", "false") : null);
                c.a(b2, a(), false);
                consumer2.b(null, 1);
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                    return;
                }
                return;
            }
            Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a3 = a(consumer2, a, akVar2.a().r());
            c.a(b2, a(), c.c(b2) ? com.facebook.common.internal.e.a("cached_value_found", "false") : null);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("mInputProducer.produceResult");
            }
            this.c.a(a3, akVar2);
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    public Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a(Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer, com.facebook.cache.a.d dVar, boolean z) {
        return new m<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>, com.facebook.common.g.a<com.facebook.imagepipeline.g.c>>(this, (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z) { // from class: com.facebook.imagepipeline.producers.h.1
            final /* synthetic */ com.facebook.cache.a.d a;
            final /* synthetic */ boolean b;
            final /* synthetic */ h c;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                /*
                    r2 = this;
                    java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    com.facebook.imagepipeline.producers.Consumer r4 = (com.facebook.imagepipeline.producers.Consumer) r4
                    java.lang.Class<com.facebook.cache.a.d> r0 = com.facebook.cache.a.d.class
                    java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                    com.facebook.cache.a.d r5 = (com.facebook.cache.a.d) r5
                    r2.c = r3
                    r2.a = r5
                    r2.b = r6
                    r2.<init>(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.h.AnonymousClass1.<init>(com.facebook.imagepipeline.producers.h, com.facebook.imagepipeline.producers.Consumer, com.facebook.cache.a.d, boolean):void");
            }

            @Override // com.facebook.imagepipeline.producers.b
            public /* synthetic */ void a(Object obj, int i) {
                a((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
            }

            public void a(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar, int i) {
                com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a;
                boolean b;
                try {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a("BitmapMemoryCacheProducer#onNewResultImpl");
                    }
                    boolean a2 = a(i);
                    if (aVar == null) {
                        if (a2) {
                            d().b(null, i);
                        }
                        if (b) {
                            return;
                        } else {
                            return;
                        }
                    }
                    if (!((com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).e() && !b(i, 8)) {
                        if (!a2 && (a = this.c.a.a((com.facebook.imagepipeline.c.p) this.a)) != null) {
                            try {
                                com.facebook.imagepipeline.g.i h = ((com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h();
                                com.facebook.imagepipeline.g.i h2 = ((com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(a.a(), com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h();
                                if (h2.c() || h2.a() >= h.a()) {
                                    d().b(a, i);
                                    if (com.facebook.imagepipeline.l.b.b()) {
                                        com.facebook.imagepipeline.l.b.a();
                                        return;
                                    }
                                    return;
                                }
                            } finally {
                                com.facebook.common.g.a.c(a);
                            }
                        }
                        com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a3 = this.b ? this.c.a.a(this.a, aVar) : null;
                        if (a2) {
                            try {
                                d().b(1.0f);
                            } finally {
                                com.facebook.common.g.a.c(a3);
                            }
                        }
                        Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> d = d();
                        if (a3 != null) {
                            aVar = a3;
                        }
                        d.b(aVar, i);
                        if (com.facebook.imagepipeline.l.b.b()) {
                            com.facebook.imagepipeline.l.b.a();
                            return;
                        }
                        return;
                    }
                    d().b(aVar, i);
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                } finally {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                    }
                }
            }
        };
    }
}
