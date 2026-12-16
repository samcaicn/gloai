package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: ThreadHandoffProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class aw<T> implements aj<T> {
    private final aj<T> a;
    private final ax b;

    public aw(aj<T> ajVar, ax axVar) {
        this.a = (aj) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a((aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = axVar;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<T> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        am c = akVar2.c();
        String b = akVar2.b();
        final au<T> auVar = new au<T>(this, consumer2, c, "BackgroundThreadHandoffProducer", b, c, b, consumer2, akVar2) { // from class: com.facebook.imagepipeline.producers.aw.1
            final /* synthetic */ am b;
            final /* synthetic */ String c;
            final /* synthetic */ Consumer d;
            final /* synthetic */ ak e;
            final /* synthetic */ aw f;

            @Override // com.facebook.common.b.h
            public void b(T t) {
            }

            @Override // com.facebook.common.b.h
            public T c() throws Exception {
                return null;
            }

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
                    java.lang.Class<com.facebook.imagepipeline.producers.am> r0 = com.facebook.imagepipeline.producers.am.class
                    java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
                    com.facebook.imagepipeline.producers.am r8 = (com.facebook.imagepipeline.producers.am) r8
                    java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                    java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
                    com.facebook.imagepipeline.producers.Consumer r10 = (com.facebook.imagepipeline.producers.Consumer) r10
                    java.lang.Class<com.facebook.imagepipeline.producers.ak> r0 = com.facebook.imagepipeline.producers.ak.class
                    java.lang.Object r11 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r0, r1)
                    com.facebook.imagepipeline.producers.ak r11 = (com.facebook.imagepipeline.producers.ak) r11
                    r2.f = r3
                    r2.b = r8
                    r2.c = r9
                    r2.d = r10
                    r2.e = r11
                    r2.<init>(r4, r5, r6, r7)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.aw.AnonymousClass1.<init>(com.facebook.imagepipeline.producers.aw, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.am, java.lang.String, java.lang.String, com.facebook.imagepipeline.producers.am, java.lang.String, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.ak):void");
            }

            @Override // com.facebook.imagepipeline.producers.au, com.facebook.common.b.h
            public void a(T t) {
                this.b.a(this.c, "BackgroundThreadHandoffProducer", (Map<String, String>) null);
                this.f.a.a(this.d, this.e);
            }
        };
        akVar2.a(new e() { // from class: com.facebook.imagepipeline.producers.aw.2
            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
            public void a() {
                auVar.a();
                aw.this.b.b(auVar);
            }
        });
        this.b.a(auVar);
    }
}
