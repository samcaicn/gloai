package com.facebook.imagepipeline.producers;

import android.util.Pair;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* compiled from: ThrottlingProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ay<T> implements aj<T> {
    private final aj<T> a;
    private final int b;
    private int c;
    private final ConcurrentLinkedQueue<Pair<Consumer<T>, ak>> d;
    private final Executor e;

    static /* synthetic */ int b(ay ayVar) {
        int i = ayVar.c;
        ayVar.c = i - 1;
        return i;
    }

    public ay(int i, Executor executor, aj<T> ajVar) {
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aj ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = i;
        this.e = (Executor) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(executor2), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = (aj) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(ajVar2), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = new ConcurrentLinkedQueue<>();
        this.c = 0;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<T> consumer, ak akVar) {
        boolean z;
        Consumer<T> consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        akVar2.c().a(akVar2.b(), "ThrottlingProducer");
        synchronized (this) {
            int i = this.c;
            z = true;
            if (i >= this.b) {
                this.d.add(Pair.create(consumer2, akVar2));
            } else {
                this.c = i + 1;
                z = false;
            }
        }
        if (z) {
            return;
        }
        b(consumer2, akVar2);
    }

    void b(Consumer<T> consumer, ak akVar) {
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        akVar2.c().a(akVar2.b(), "ThrottlingProducer", (Map<String, String>) null);
        this.a.a(new a(consumer2), akVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ThrottlingProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a extends m<T, T> {
        final /* synthetic */ ay a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private a(com.facebook.imagepipeline.producers.ay r3, com.facebook.imagepipeline.producers.Consumer<T> r4) {
            /*
                r2 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.facebook.imagepipeline.producers.Consumer r4 = (com.facebook.imagepipeline.producers.Consumer) r4
                r2.a = r3
                r2.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.ay.a.<init>(com.facebook.imagepipeline.producers.ay, com.facebook.imagepipeline.producers.Consumer):void");
        }

        @Override // com.facebook.imagepipeline.producers.b
        public void a(T t, int i) {
            d().b(t, i);
            if (a(i)) {
                c();
            }
        }

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a(Throwable th) {
            d().b(th);
            c();
        }

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a() {
            d().b();
            c();
        }

        private void c() {
            final Pair pair;
            synchronized (this.a) {
                pair = (Pair) ZeusTransformUtils.preCheckCast(this.a.d.poll(), Pair.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (pair == null) {
                    ay.b(this.a);
                }
            }
            if (pair != null) {
                this.a.e.execute(new Runnable() { // from class: com.facebook.imagepipeline.producers.ay.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.a.b((Consumer) ZeusTransformUtils.preCheckCast(pair.first, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (ak) ZeusTransformUtils.preCheckCast(pair.second, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    }
                });
            }
        }
    }
}
