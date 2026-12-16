package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.k.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* compiled from: ResizedImageDiskCacheWriteProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class as implements aj<com.facebook.imagepipeline.g.e> {
    private final Executor a;
    private final com.facebook.common.f.i b;
    private final aj<com.facebook.imagepipeline.g.e> c;
    private final boolean d;
    private final com.facebook.imagepipeline.transcoder.c e;
    private final com.facebook.imagepipeline.c.e f;
    private final com.facebook.imagepipeline.c.e g;
    private final com.facebook.imagepipeline.c.f h;

    static /* synthetic */ com.facebook.common.j.e a(com.facebook.imagepipeline.k.b bVar, com.facebook.imagepipeline.g.e eVar, com.facebook.imagepipeline.transcoder.b bVar2) {
        return b(bVar, eVar, (com.facebook.imagepipeline.transcoder.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.facebook.imagepipeline.transcoder.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public as(Executor executor, com.facebook.common.f.i iVar, aj<com.facebook.imagepipeline.g.e> ajVar, boolean z, com.facebook.imagepipeline.transcoder.c cVar, com.facebook.imagepipeline.c.e eVar, com.facebook.imagepipeline.c.e eVar2, com.facebook.imagepipeline.c.f fVar) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.i iVar2 = (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aj ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.transcoder.c cVar2 = (com.facebook.imagepipeline.transcoder.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.transcoder.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.c.f fVar2 = (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = (Executor) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(executor2), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (com.facebook.common.f.i) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(iVar2), com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (aj) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(ajVar2), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e = (com.facebook.imagepipeline.transcoder.c) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(cVar2), com.facebook.imagepipeline.transcoder.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = z;
        this.f = eVar;
        this.g = eVar2;
        this.h = fVar2;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c.a(new a(this, consumer2, akVar2, this.d, this.e, this.f, this.g, this.h), akVar2);
    }

    /* compiled from: ResizedImageDiskCacheWriteProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a extends m<com.facebook.imagepipeline.g.e, com.facebook.imagepipeline.g.e> {
        final /* synthetic */ as a;
        private final boolean b;
        private final com.facebook.imagepipeline.transcoder.c c;
        private final ak d;
        private final com.facebook.imagepipeline.c.e e;
        private final com.facebook.imagepipeline.c.e f;
        private final com.facebook.imagepipeline.c.f g;
        private boolean h;
        private final u i;

        static /* synthetic */ void a(a aVar, com.facebook.imagepipeline.g.e eVar, int i, com.facebook.imagepipeline.transcoder.b bVar) {
            aVar.a(eVar, i, (com.facebook.imagepipeline.transcoder.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.imagepipeline.transcoder.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(@Nullable Object obj, int i) {
            a((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        a(final com.facebook.imagepipeline.producers.as r3, com.facebook.imagepipeline.producers.Consumer<com.facebook.imagepipeline.g.e> r4, com.facebook.imagepipeline.producers.ak r5, boolean r6, com.facebook.imagepipeline.transcoder.c r7, com.facebook.imagepipeline.c.e r8, com.facebook.imagepipeline.c.e r9, com.facebook.imagepipeline.c.f r10) {
            /*
                r2 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.facebook.imagepipeline.producers.Consumer r4 = (com.facebook.imagepipeline.producers.Consumer) r4
                java.lang.Class<com.facebook.imagepipeline.producers.ak> r0 = com.facebook.imagepipeline.producers.ak.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                com.facebook.imagepipeline.producers.ak r5 = (com.facebook.imagepipeline.producers.ak) r5
                java.lang.Class<com.facebook.imagepipeline.transcoder.c> r0 = com.facebook.imagepipeline.transcoder.c.class
                java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
                com.facebook.imagepipeline.transcoder.c r7 = (com.facebook.imagepipeline.transcoder.c) r7
                java.lang.Class<com.facebook.imagepipeline.c.f> r0 = com.facebook.imagepipeline.c.f.class
                java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
                com.facebook.imagepipeline.c.f r10 = (com.facebook.imagepipeline.c.f) r10
                r2.a = r3
                r2.<init>(r4)
                r0 = 0
                r2.h = r0
                r2.d = r5
                r2.b = r6
                r2.c = r7
                r2.e = r8
                r2.f = r9
                r2.g = r10
                com.facebook.imagepipeline.producers.as$a$1 r6 = new com.facebook.imagepipeline.producers.as$a$1
                r6.<init>()
                com.facebook.imagepipeline.producers.u r7 = new com.facebook.imagepipeline.producers.u
                java.util.concurrent.Executor r8 = com.facebook.imagepipeline.producers.as.a(r3)
                r9 = 100
                r7.<init>(r8, r6, r9)
                r2.i = r7
                com.facebook.imagepipeline.producers.as$a$2 r6 = new com.facebook.imagepipeline.producers.as$a$2
                r6.<init>(r2, r3, r4)
                r5.a(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.as.a.<init>(com.facebook.imagepipeline.producers.as, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.ak, boolean, com.facebook.imagepipeline.transcoder.c, com.facebook.imagepipeline.c.e, com.facebook.imagepipeline.c.e, com.facebook.imagepipeline.c.f):void");
        }

        public void a(@Nullable com.facebook.imagepipeline.g.e eVar, int i) {
            if (this.h) {
                return;
            }
            boolean a = a(i);
            if (eVar == null) {
                if (a) {
                    d().b(null, 1);
                    return;
                }
                return;
            }
            com.facebook.common.j.e a2 = as.a(this.d.a(), eVar, (com.facebook.imagepipeline.transcoder.b) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(this.c.a(eVar.k(), this.b)), com.facebook.imagepipeline.transcoder.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (a || a2 != com.facebook.common.j.e.UNSET) {
                if (a2 != com.facebook.common.j.e.YES) {
                    if (!this.d.a().h().g() && eVar.l() != 0 && eVar.l() != -1) {
                        eVar = a(eVar);
                        eVar.c(0);
                    }
                    d().b(eVar, i);
                    return;
                }
                if (this.i.a(eVar, i)) {
                    if (a || this.d.h()) {
                        this.i.b();
                    }
                }
            }
        }

        private com.facebook.imagepipeline.g.e a(com.facebook.imagepipeline.g.e eVar) {
            com.facebook.imagepipeline.g.e a = com.facebook.imagepipeline.g.e.a(eVar);
            eVar.close();
            return a;
        }

        private void a(com.facebook.imagepipeline.g.e eVar, int i, com.facebook.imagepipeline.transcoder.b bVar) {
            com.facebook.imagepipeline.transcoder.b bVar2 = (com.facebook.imagepipeline.transcoder.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.facebook.imagepipeline.transcoder.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.d.c().a(this.d.b(), "ResizedImageDiskCacheWriteProducer");
            com.facebook.imagepipeline.k.b a = this.d.a();
            com.facebook.common.f.k a2 = this.a.b.a();
            try {
                com.facebook.imagepipeline.transcoder.a a3 = bVar2.a(eVar, a2, a.h(), a.g(), null, 85);
                if (a3.a() == 2) {
                    throw new RuntimeException("Error while transcoding the image");
                }
                Map<String, String> a4 = a(eVar, a.g(), a3, bVar2.getIdentifier());
                com.facebook.common.g.a a5 = com.facebook.common.g.a.a(a2.a());
                try {
                    com.facebook.imagepipeline.g.e eVar2 = new com.facebook.imagepipeline.g.e((com.facebook.common.g.a<com.facebook.common.f.h>) a5);
                    eVar2.a(com.facebook.d.b.a);
                    try {
                        eVar2.t();
                        b(eVar2, i);
                        this.d.c().a(this.d.b(), "ResizedImageDiskCacheWriteProducer", a4);
                        if (a3.a() != 1) {
                            i |= 16;
                        }
                        d().b(eVar2, i);
                    } finally {
                        com.facebook.imagepipeline.g.e.d(eVar2);
                    }
                } finally {
                    com.facebook.common.g.a.c(a5);
                }
            } catch (Exception e) {
                this.d.c().a(this.d.b(), "ResizedImageDiskCacheWriteProducer", e, null);
                if (a(i)) {
                    d().b(e);
                }
            } finally {
                a2.close();
            }
        }

        private Map<String, String> a(com.facebook.imagepipeline.g.e eVar, @Nullable com.facebook.imagepipeline.common.d dVar, @Nullable com.facebook.imagepipeline.transcoder.a aVar, @Nullable String str) {
            String str2;
            if (!this.d.c().c(this.d.b())) {
                return null;
            }
            String str3 = eVar.n() + "x" + eVar.o();
            if (dVar != null) {
                str2 = dVar.a + "x" + dVar.b;
            } else {
                str2 = "Unspecified";
            }
            HashMap hashMap = new HashMap();
            hashMap.put("Image format", String.valueOf(eVar.k()));
            hashMap.put("Original size", str3);
            hashMap.put("Requested size", str2);
            hashMap.put("queueTime", String.valueOf(this.i.c()));
            hashMap.put("Transcoder id", str);
            hashMap.put("Transcoding result", String.valueOf(aVar));
            return com.facebook.common.internal.e.a(hashMap);
        }

        private void b(com.facebook.imagepipeline.g.e eVar, int i) {
            if (b(i) || eVar == null || c(i, 10) || eVar.k() == com.facebook.d.c.a) {
                return;
            }
            com.facebook.imagepipeline.k.b a = this.d.a();
            if (a.s()) {
                com.facebook.cache.a.d d = this.g.d(a, this.d.d());
                if (a.a() == b.a.SMALL) {
                    this.f.a(d, eVar);
                } else {
                    this.e.a(d, eVar);
                }
            }
        }
    }

    private static com.facebook.common.j.e b(com.facebook.imagepipeline.k.b bVar, com.facebook.imagepipeline.g.e eVar, com.facebook.imagepipeline.transcoder.b bVar2) {
        com.facebook.imagepipeline.transcoder.b bVar3 = (com.facebook.imagepipeline.transcoder.b) ZeusTransformUtils.wrapperContextForParams(bVar2, com.facebook.imagepipeline.transcoder.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (eVar == null || eVar.k() == com.facebook.d.c.a) {
            return com.facebook.common.j.e.UNSET;
        }
        if (!bVar3.a(eVar.k())) {
            return com.facebook.common.j.e.NO;
        }
        return com.facebook.common.j.e.a(a(bVar.h(), eVar) || bVar3.a(eVar, bVar.h(), bVar.g()));
    }

    private static boolean a(RotationOptions rotationOptions, com.facebook.imagepipeline.g.e eVar) {
        return !rotationOptions.g() && (com.facebook.imagepipeline.transcoder.d.a(rotationOptions, eVar) != 0 || b(rotationOptions, eVar));
    }

    private static boolean b(RotationOptions rotationOptions, com.facebook.imagepipeline.g.e eVar) {
        if (!rotationOptions.e() || rotationOptions.g()) {
            eVar.d(0);
            return false;
        }
        return com.facebook.imagepipeline.transcoder.d.a.contains(Integer.valueOf(eVar.m()));
    }
}
