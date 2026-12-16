package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.producers.af;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* compiled from: NetworkFetchProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ae implements aj<com.facebook.imagepipeline.g.e> {
    private final com.facebook.common.f.i a;
    private final com.facebook.common.f.a b;
    private final af c;

    public ae(com.facebook.common.f.i iVar, com.facebook.common.f.a aVar, af afVar) {
        com.facebook.common.f.i iVar2 = (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.a aVar2 = (com.facebook.common.f.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.common.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        af afVar2 = (af) ZeusTransformUtils.wrapperContextForParams(afVar, af.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = iVar2;
        this.b = aVar2;
        this.c = afVar2;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer<com.facebook.imagepipeline.g.e> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        akVar2.c().a(akVar2.b(), "NetworkFetchProducer");
        final s b = this.c.b(consumer2, akVar2);
        this.c.a((af) b, new af.a() { // from class: com.facebook.imagepipeline.producers.ae.1
            @Override // com.facebook.imagepipeline.producers.af.a
            public void a(InputStream inputStream, int i) throws IOException {
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a("NetworkFetcher->onResponse");
                }
                ae.this.a(b, inputStream, i);
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a();
                }
            }

            @Override // com.facebook.imagepipeline.producers.af.a
            public void a(Throwable th) {
                ae.this.a(b, th);
            }

            @Override // com.facebook.imagepipeline.producers.af.a
            public void a() {
                ae.this.a(b);
            }
        });
    }

    public void a(s sVar, InputStream inputStream, int i) throws IOException {
        com.facebook.common.f.k a;
        if (i > 0) {
            a = this.a.a(i);
        } else {
            a = this.a.a();
        }
        byte[] a2 = this.b.a(16384);
        while (true) {
            try {
                int read = inputStream.read(a2);
                if (read < 0) {
                    this.c.b((af) sVar, a.b());
                    b(a, sVar);
                    return;
                } else if (read > 0) {
                    a.write(a2, 0, read);
                    a(a, sVar);
                    sVar.a().b(a(a.b(), i));
                }
            } finally {
                this.b.a((com.facebook.common.f.a) a2);
                a.close();
            }
        }
    }

    public static float a(int i, int i2) {
        return i2 > 0 ? i / i2 : 1.0f - ((float) Math.exp((-i) / 50000.0d));
    }

    public void a(com.facebook.common.f.k kVar, s sVar) {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (!b(sVar) || uptimeMillis - sVar.f() < 100) {
            return;
        }
        sVar.a(uptimeMillis);
        sVar.c().a(sVar.b(), "NetworkFetchProducer", "intermediate_result");
        a(kVar, sVar.g(), sVar.h(), sVar.a());
    }

    public void b(com.facebook.common.f.k kVar, s sVar) {
        Map<String, String> a = a(sVar, kVar.b());
        am c = sVar.c();
        c.a(sVar.b(), "NetworkFetchProducer", a);
        c.a(sVar.b(), "NetworkFetchProducer", true);
        a(kVar, sVar.g() | 1, sVar.h(), sVar.a());
    }

    public static void a(com.facebook.common.f.k kVar, int i, @Nullable com.facebook.imagepipeline.common.a aVar, Consumer<com.facebook.imagepipeline.g.e> consumer) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.g.a a = com.facebook.common.g.a.a(kVar.a());
        com.facebook.imagepipeline.g.e eVar = null;
        try {
            com.facebook.imagepipeline.g.e eVar2 = new com.facebook.imagepipeline.g.e((com.facebook.common.g.a<com.facebook.common.f.h>) a);
            try {
                eVar2.a(aVar);
                eVar2.t();
                eVar2.f();
                consumer2.b(eVar2, i);
                com.facebook.imagepipeline.g.e.d(eVar2);
                com.facebook.common.g.a.c(a);
            } catch (Throwable th) {
                th = th;
                eVar = eVar2;
                com.facebook.imagepipeline.g.e.d(eVar);
                com.facebook.common.g.a.c(a);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(s sVar, Throwable th) {
        String str;
        Map<String, String> a = a(sVar, -1);
        if (a == null) {
            a = new HashMap<>(1);
        }
        if (this.c == null) {
            str = "null";
        } else {
            str = this.c.getClass().getName() + ", " + this.c.toString();
        }
        a.put("NetworkFetcher", str);
        sVar.c().a(sVar.b(), "NetworkFetchProducer", th, a);
        sVar.c().a(sVar.b(), "NetworkFetchProducer", false);
        sVar.a().b(th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(s sVar) {
        sVar.c().b(sVar.b(), "NetworkFetchProducer", a(sVar, -1));
        sVar.a().b();
    }

    private boolean b(s sVar) {
        if (sVar.getContext().h()) {
            return this.c.a(sVar);
        }
        return false;
    }

    @Nullable
    private Map<String, String> a(s sVar, int i) {
        if (sVar.c().c(sVar.b())) {
            return this.c.a((af) sVar, i);
        }
        return null;
    }
}
