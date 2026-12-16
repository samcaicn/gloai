package com.facebook.imagepipeline.producers;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Executor;

/* compiled from: LocalFetchProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class z implements aj<com.facebook.imagepipeline.g.e> {
    private final Executor a;
    private final com.facebook.common.f.i b;

    public abstract com.facebook.imagepipeline.g.e a(com.facebook.imagepipeline.k.b bVar) throws IOException;

    public abstract String a();

    public z(Executor executor, com.facebook.common.f.i iVar) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.common.f.i iVar2 = (com.facebook.common.f.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.common.f.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = executor2;
        this.b = iVar2;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.imagepipeline.g.e> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        am c = akVar2.c();
        String b = akVar2.b();
        final au<com.facebook.imagepipeline.g.e> auVar = new au<com.facebook.imagepipeline.g.e>(this, consumer2, c, a(), b, akVar2.a(), c, b) { // from class: com.facebook.imagepipeline.producers.z.1
            final /* synthetic */ com.facebook.imagepipeline.k.b b;
            final /* synthetic */ am c;
            final /* synthetic */ String d;
            final /* synthetic */ z e;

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
                    java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
                    com.facebook.imagepipeline.producers.am r9 = (com.facebook.imagepipeline.producers.am) r9
                    r2.e = r3
                    r2.b = r8
                    r2.c = r9
                    r2.d = r10
                    r2.<init>(r4, r5, r6, r7)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.z.AnonymousClass1.<init>(com.facebook.imagepipeline.producers.z, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.am, java.lang.String, java.lang.String, com.facebook.imagepipeline.k.b, com.facebook.imagepipeline.producers.am, java.lang.String):void");
            }

            @Override // com.facebook.common.b.h
            public /* synthetic */ void b(Object obj) {
                a((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // com.facebook.common.b.h
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public com.facebook.imagepipeline.g.e c() throws Exception {
                com.facebook.imagepipeline.g.e a = this.e.a(this.b);
                if (a == null) {
                    this.c.a(this.d, this.e.a(), false);
                    return null;
                }
                a.t();
                this.c.a(this.d, this.e.a(), true);
                return a;
            }

            public void a(com.facebook.imagepipeline.g.e eVar) {
                com.facebook.imagepipeline.g.e.d(eVar);
            }
        };
        akVar2.a(new e() { // from class: com.facebook.imagepipeline.producers.z.2
            @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
            public void a() {
                auVar.a();
            }
        });
        this.a.execute(auVar);
    }

    public com.facebook.imagepipeline.g.e a(InputStream inputStream, int i) throws IOException {
        com.facebook.common.g.a a;
        com.facebook.common.g.a aVar = null;
        try {
            if (i <= 0) {
                a = com.facebook.common.g.a.a(this.b.a(inputStream));
            } else {
                a = com.facebook.common.g.a.a(this.b.a(inputStream, i));
            }
            aVar = a;
            return new com.facebook.imagepipeline.g.e((com.facebook.common.g.a<com.facebook.common.f.h>) aVar);
        } finally {
            com.facebook.common.internal.b.a(inputStream);
            com.facebook.common.g.a.c(aVar);
        }
    }

    public com.facebook.imagepipeline.g.e b(InputStream inputStream, int i) throws IOException {
        return a(inputStream, i);
    }
}
