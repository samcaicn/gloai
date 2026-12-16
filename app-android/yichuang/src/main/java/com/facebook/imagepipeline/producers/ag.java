package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* compiled from: PartialDiskCacheProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ag implements aj<com.facebook.imagepipeline.g.e> {
    private final com.facebook.imagepipeline.c.e a;
    private final com.facebook.imagepipeline.c.f b;
    private final com.facebook.common.f.i c;
    private final com.facebook.common.f.a d;
    private final aj<com.facebook.imagepipeline.g.e> e;

    static /* synthetic */ void a(ag agVar, Consumer consumer, ak akVar, com.facebook.cache.a.d dVar, com.facebook.imagepipeline.g.e eVar) {
        agVar.a((Consumer<com.facebook.imagepipeline.g.e>) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), eVar);
    }

    public ag(com.facebook.imagepipeline.c.e eVar, com.facebook.imagepipeline.c.f fVar, com.facebook.common.f.i iVar, com.facebook.common.f.a aVar, aj<com.facebook.imagepipeline.g.e> ajVar) {
        com.facebook.imagepipeline.c.f fVar2 = (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.i iVar2 = (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.a aVar2 = (com.facebook.common.f.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.common.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aj<com.facebook.imagepipeline.g.e> ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = eVar;
        this.b = fVar2;
        this.c = iVar2;
        this.d = aVar2;
        this.e = ajVar2;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer<com.facebook.imagepipeline.g.e> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.k.b a2 = akVar2.a();
        if (!a2.p()) {
            this.e.a(consumer2, akVar2);
            return;
        }
        akVar2.c().a(akVar2.b(), "PartialDiskCacheProducer");
        com.facebook.cache.a.d a3 = this.b.a(a2, a(a2), akVar2.d());
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.a.a(a3, atomicBoolean).a(a(consumer2, akVar2, a3));
        a(atomicBoolean, akVar2);
    }

    private a.f<com.facebook.imagepipeline.g.e, Void> a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar, com.facebook.cache.a.d dVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.cache.a.d dVar2 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return new a.f<com.facebook.imagepipeline.g.e, Void>(this, akVar2.c(), akVar2.b(), consumer2, akVar2, dVar2) { // from class: com.facebook.imagepipeline.producers.ag.1
            final /* synthetic */ am a;
            final /* synthetic */ String b;
            final /* synthetic */ Consumer c;
            final /* synthetic */ ak d;
            final /* synthetic */ com.facebook.cache.a.d e;
            final /* synthetic */ ag f;

            {
                am amVar = (am) ZeusTransformUtils.wrapperContextForParams(r4, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Consumer consumer3 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer2, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                ak akVar3 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar2, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                com.facebook.cache.a.d dVar3 = (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar2, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.f = this;
                this.a = amVar;
                this.b = r5;
                this.c = consumer3;
                this.d = akVar3;
                this.e = dVar3;
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(a.h<com.facebook.imagepipeline.g.e> hVar) throws Exception {
                if (ag.b(hVar)) {
                    this.a.b(this.b, "PartialDiskCacheProducer", null);
                    this.c.b();
                } else if (hVar.d()) {
                    this.a.a(this.b, "PartialDiskCacheProducer", hVar.f(), null);
                    ag.a(this.f, this.c, this.d, this.e, null);
                } else {
                    com.facebook.imagepipeline.g.e eVar = (com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(hVar.e(), com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (eVar != null) {
                        am amVar = this.a;
                        String str = this.b;
                        amVar.a(str, "PartialDiskCacheProducer", ag.a(amVar, str, true, eVar.s()));
                        com.facebook.imagepipeline.common.a b = com.facebook.imagepipeline.common.a.b(eVar.s() - 1);
                        eVar.a(b);
                        int s = eVar.s();
                        com.facebook.imagepipeline.k.b a2 = this.d.a();
                        if (b.a(a2.i())) {
                            this.a.a(this.b, "PartialDiskCacheProducer", true);
                            this.c.b(eVar, 9);
                        } else {
                            this.c.b(eVar, 8);
                            ag.a(this.f, this.c, new at(com.facebook.imagepipeline.k.c.a(a2).a(com.facebook.imagepipeline.common.a.a(s - 1)).s(), this.d), this.e, eVar);
                        }
                    } else {
                        am amVar2 = this.a;
                        String str2 = this.b;
                        amVar2.a(str2, "PartialDiskCacheProducer", ag.a(amVar2, str2, false, 0));
                        ag.a(this.f, this.c, this.d, this.e, eVar);
                    }
                }
                return null;
            }
        };
    }

    private void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar, com.facebook.cache.a.d dVar, @Nullable com.facebook.imagepipeline.g.e eVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.e.a(new a(consumer2, this.a, (com.facebook.cache.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.cache.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.c, this.d, eVar), akVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(a.h<?> hVar) {
        return hVar.c() || (hVar.d() && ZeusTransformUtils.instanceOf(hVar.f(), CancellationException.class));
    }

    @Nullable
    static Map<String, String> a(am amVar, String str, boolean z, int i) {
        if (!((am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).c(str)) {
            return null;
        }
        if (z) {
            return com.facebook.common.internal.e.a("cached_value_found", String.valueOf(z), "encodedImageSize", String.valueOf(i));
        }
        return com.facebook.common.internal.e.a("cached_value_found", String.valueOf(z));
    }

    private void a(final AtomicBoolean atomicBoolean, ak akVar) {
        ((ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new e() { // from class: com.facebook.imagepipeline.producers.ag.2
            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
            public void a() {
                atomicBoolean.set(true);
            }
        });
    }

    private static Uri a(com.facebook.imagepipeline.k.b bVar) {
        return bVar.b().buildUpon().appendQueryParameter("fresco_partial", "true").build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PartialDiskCacheProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a extends m<com.facebook.imagepipeline.g.e, com.facebook.imagepipeline.g.e> {
        private final com.facebook.imagepipeline.c.e a;
        private final com.facebook.cache.a.d b;
        private final com.facebook.common.f.i c;
        private final com.facebook.common.f.a d;

        @Nullable
        private final com.facebook.imagepipeline.g.e e;

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            a((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private a(com.facebook.imagepipeline.producers.Consumer<com.facebook.imagepipeline.g.e> r3, com.facebook.imagepipeline.c.e r4, com.facebook.cache.a.d r5, com.facebook.common.f.i r6, com.facebook.common.f.a r7, @javax.annotation.Nullable com.facebook.imagepipeline.g.e r8) {
            /*
                r2 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
                com.facebook.imagepipeline.producers.Consumer r3 = (com.facebook.imagepipeline.producers.Consumer) r3
                java.lang.Class<com.facebook.cache.a.d> r0 = com.facebook.cache.a.d.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                com.facebook.cache.a.d r5 = (com.facebook.cache.a.d) r5
                java.lang.Class<com.facebook.common.f.i> r0 = com.facebook.common.f.i.class
                java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
                com.facebook.common.f.i r6 = (com.facebook.common.f.i) r6
                java.lang.Class<com.facebook.common.f.a> r0 = com.facebook.common.f.a.class
                java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
                com.facebook.common.f.a r7 = (com.facebook.common.f.a) r7
                r2.<init>(r3)
                r2.a = r4
                r2.b = r5
                r2.c = r6
                r2.d = r7
                r2.e = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.ag.a.<init>(com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.c.e, com.facebook.cache.a.d, com.facebook.common.f.i, com.facebook.common.f.a, com.facebook.imagepipeline.g.e):void");
        }

        public void a(com.facebook.imagepipeline.g.e eVar, int i) {
            if (b(i)) {
                return;
            }
            if (this.e != null) {
                try {
                    if (eVar.r() != null) {
                        try {
                            a(a(this.e, eVar));
                        } catch (IOException e) {
                            com.facebook.common.d.a.b("PartialDiskCacheProducer", "Error while merging image data", e);
                            d().b(e);
                        }
                        this.a.d(this.b);
                        return;
                    }
                } finally {
                    eVar.close();
                    this.e.close();
                }
            }
            if (b(i, 8) && a(i) && eVar.k() != com.facebook.d.c.a) {
                this.a.a(this.b, eVar);
                d().b(eVar, i);
            } else {
                d().b(eVar, i);
            }
        }

        private com.facebook.common.f.k a(com.facebook.imagepipeline.g.e eVar, com.facebook.imagepipeline.g.e eVar2) throws IOException {
            com.facebook.common.f.k a = this.c.a(eVar2.s() + eVar2.r().a);
            a(eVar.d(), a, eVar2.r().a);
            a(eVar2.d(), a, eVar2.s());
            return a;
        }

        private void a(InputStream inputStream, OutputStream outputStream, int i) throws IOException {
            byte[] a = this.d.a(16384);
            int i2 = i;
            while (i2 > 0) {
                try {
                    int read = inputStream.read(a, 0, Math.min(16384, i2));
                    if (read < 0) {
                        break;
                    } else if (read > 0) {
                        outputStream.write(a, 0, read);
                        i2 -= read;
                    }
                } finally {
                    this.d.a((com.facebook.common.f.a) a);
                }
            }
            if (i2 > 0) {
                throw new IOException(String.format((Locale) ZeusTransformUtils.preCheckCast((Object) null, Locale.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "Failed to read %d bytes - finished %d short", Integer.valueOf(i), Integer.valueOf(i2)));
            }
        }

        private void a(com.facebook.common.f.k kVar) {
            com.facebook.imagepipeline.g.e eVar;
            Throwable th;
            com.facebook.common.g.a a = com.facebook.common.g.a.a(kVar.a());
            try {
                eVar = new com.facebook.imagepipeline.g.e((com.facebook.common.g.a<com.facebook.common.f.h>) a);
                try {
                    eVar.t();
                    d().b(eVar, 1);
                    com.facebook.imagepipeline.g.e.d(eVar);
                    com.facebook.common.g.a.c(a);
                } catch (Throwable th2) {
                    th = th2;
                    com.facebook.imagepipeline.g.e.d(eVar);
                    com.facebook.common.g.a.c(a);
                    throw th;
                }
            } catch (Throwable th3) {
                eVar = null;
                th = th3;
            }
        }
    }
}
