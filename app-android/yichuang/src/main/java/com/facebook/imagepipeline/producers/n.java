package com.facebook.imagepipeline.producers;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.k.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: DiskCacheReadProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class n implements aj<com.facebook.imagepipeline.g.e> {
    private final com.facebook.imagepipeline.c.e a;
    private final com.facebook.imagepipeline.c.e b;
    private final HashMap<String, com.facebook.imagepipeline.c.e> c;
    private final com.facebook.imagepipeline.c.f d;
    private final aj<com.facebook.imagepipeline.g.e> e;

    public n(com.facebook.imagepipeline.c.e eVar, com.facebook.imagepipeline.c.e eVar2, HashMap<String, com.facebook.imagepipeline.c.e> hashMap, com.facebook.imagepipeline.c.f fVar, aj<com.facebook.imagepipeline.g.e> ajVar) {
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
        Consumer<com.facebook.imagepipeline.g.e> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.k.b a = akVar2.a();
        if (!a(akVar2)) {
            c(consumer2, akVar2);
            return;
        }
        akVar2.c().a(akVar2.b(), "DiskCacheProducer");
        com.facebook.cache.a.d a2 = a(this.d, akVar2);
        boolean z = a.a() == b.a.SMALL;
        com.facebook.imagepipeline.c.e eVar = a.a() == b.a.CUSTOM && !TextUtils.isEmpty(a.o()) ? (com.facebook.imagepipeline.c.e) ZeusTransformUtils.preCheckCast(this.c.get(a.o()), com.facebook.imagepipeline.c.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        if (eVar == null) {
            eVar = z ? this.b : this.a;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        eVar.a(a2, atomicBoolean).a(b(consumer2, akVar2));
        a(atomicBoolean, akVar2);
    }

    public com.facebook.cache.a.d a(com.facebook.imagepipeline.c.f fVar, ak akVar) {
        com.facebook.imagepipeline.c.f fVar2 = (com.facebook.imagepipeline.c.f) ZeusTransformUtils.wrapperContextForParams(fVar, com.facebook.imagepipeline.c.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return fVar2.c(akVar2.a(), akVar2.d());
    }

    public boolean a(ak akVar) {
        return ((ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a().p();
    }

    private a.f<com.facebook.imagepipeline.g.e, Void> b(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return new a.f<com.facebook.imagepipeline.g.e, Void>(this, akVar2.c(), akVar2.b(), consumer2, akVar2) { // from class: com.facebook.imagepipeline.producers.n.1
            final /* synthetic */ am a;
            final /* synthetic */ String b;
            final /* synthetic */ Consumer c;
            final /* synthetic */ ak d;
            final /* synthetic */ n e;

            {
                am amVar = (am) ZeusTransformUtils.wrapperContextForParams(r4, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                Consumer consumer3 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer2, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                ak akVar3 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar2, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                this.e = this;
                this.a = amVar;
                this.b = r5;
                this.c = consumer3;
                this.d = akVar3;
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Void a(a.h<com.facebook.imagepipeline.g.e> hVar) throws Exception {
                if (n.b(hVar)) {
                    this.a.b(this.b, "DiskCacheProducer", null);
                    this.c.b();
                } else if (hVar.d()) {
                    this.a.a(this.b, "DiskCacheProducer", hVar.f(), null);
                    this.e.e.a(this.c, this.d);
                } else {
                    com.facebook.imagepipeline.g.e eVar = (com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(hVar.e(), com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    if (eVar != null) {
                        eVar.h();
                        am amVar = this.a;
                        String str = this.b;
                        amVar.a(str, "DiskCacheProducer", n.a(amVar, str, true, eVar.s()));
                        this.a.a(this.b, "DiskCacheProducer", true);
                        this.c.b(1.0f);
                        this.c.b(eVar, 1);
                        eVar.close();
                    } else {
                        am amVar2 = this.a;
                        String str2 = this.b;
                        amVar2.a(str2, "DiskCacheProducer", n.a(amVar2, str2, false, 0));
                        this.e.e.a(this.c, this.d);
                    }
                }
                return null;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(a.h<?> hVar) {
        return hVar.c() || (hVar.d() && ZeusTransformUtils.instanceOf(hVar.f(), CancellationException.class));
    }

    private void c(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer<com.facebook.imagepipeline.g.e> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (akVar2.e().a() >= b.EnumC0128b.DISK_CACHE.a()) {
            consumer2.b(null, 1);
        } else {
            this.e.a(consumer2, akVar2);
        }
    }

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
        ((ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(new e() { // from class: com.facebook.imagepipeline.producers.n.2
            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
            public void a() {
                atomicBoolean.set(true);
            }
        });
    }
}
