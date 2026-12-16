package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* compiled from: PostprocessorProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ai implements aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
    private final aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> a;
    private final com.facebook.imagepipeline.b.f b;
    private final Executor c;

    public ai(aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> ajVar, com.facebook.imagepipeline.b.f fVar, Executor executor) {
        aj ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = (aj) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(ajVar2), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = fVar;
        this.c = (Executor) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(executor2), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer, ak akVar) {
        Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> cVar;
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        am c2 = akVar2.c();
        com.facebook.imagepipeline.k.d u = akVar2.a().u();
        a aVar = new a(this, consumer2, c2, akVar2.b(), u, akVar2);
        if (ZeusTransformUtils.instanceOf(u, com.facebook.imagepipeline.k.e.class)) {
            cVar = new b(aVar, (com.facebook.imagepipeline.k.e) ZeusTransformUtils.preCheckCast(u, com.facebook.imagepipeline.k.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), akVar2);
        } else {
            cVar = new c(aVar);
        }
        this.a.a(cVar, akVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: PostprocessorProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class a extends m<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>, com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
        final /* synthetic */ ai a;
        private final am b;
        private final String c;
        private final com.facebook.imagepipeline.k.d d;
        private boolean e;

        @Nullable
        private com.facebook.common.g.a<com.facebook.imagepipeline.g.c> f;
        private int g;
        private boolean h;
        private boolean i;

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            a((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(final com.facebook.imagepipeline.producers.ai r3, com.facebook.imagepipeline.producers.Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> r4, com.facebook.imagepipeline.producers.am r5, java.lang.String r6, com.facebook.imagepipeline.k.d r7, com.facebook.imagepipeline.producers.ak r8) {
            /*
                r2 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.facebook.imagepipeline.producers.Consumer r4 = (com.facebook.imagepipeline.producers.Consumer) r4
                java.lang.Class<com.facebook.imagepipeline.producers.am> r0 = com.facebook.imagepipeline.producers.am.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                com.facebook.imagepipeline.producers.am r5 = (com.facebook.imagepipeline.producers.am) r5
                java.lang.Class<com.facebook.imagepipeline.k.d> r0 = com.facebook.imagepipeline.k.d.class
                java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
                com.facebook.imagepipeline.k.d r7 = (com.facebook.imagepipeline.k.d) r7
                java.lang.Class<com.facebook.imagepipeline.producers.ak> r0 = com.facebook.imagepipeline.producers.ak.class
                java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
                com.facebook.imagepipeline.producers.ak r8 = (com.facebook.imagepipeline.producers.ak) r8
                r2.a = r3
                r2.<init>(r4)
                r4 = 0
                r2.f = r4
                r4 = 0
                r2.g = r4
                r2.h = r4
                r2.i = r4
                r2.b = r5
                r2.c = r6
                r2.d = r7
                com.facebook.imagepipeline.producers.ai$a$1 r4 = new com.facebook.imagepipeline.producers.ai$a$1
                r4.<init>()
                r8.a(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.ai.a.<init>(com.facebook.imagepipeline.producers.ai, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.am, java.lang.String, com.facebook.imagepipeline.k.d, com.facebook.imagepipeline.producers.ak):void");
        }

        public void a(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar, int i) {
            if (!com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar)) {
                if (a(i)) {
                    d(null, i);
                    return;
                }
                return;
            }
            b(aVar, i);
        }

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a(Throwable th) {
            c(th);
        }

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a() {
            g();
        }

        private void b(@Nullable com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar, int i) {
            synchronized (this) {
                if (this.e) {
                    return;
                }
                com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar2 = this.f;
                this.f = com.facebook.common.g.a.b(aVar);
                this.g = i;
                this.h = true;
                boolean f = f();
                com.facebook.common.g.a.c(aVar2);
                if (f) {
                    c();
                }
            }
        }

        private void c() {
            this.a.c.execute(new Runnable() { // from class: com.facebook.imagepipeline.producers.ai.a.2
                @Override // java.lang.Runnable
                public void run() {
                    com.facebook.common.g.a aVar;
                    int i;
                    synchronized (a.this) {
                        aVar = a.this.f;
                        i = a.this.g;
                        a.this.f = null;
                        a.this.h = false;
                    }
                    if (com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar)) {
                        try {
                            a.this.c((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) aVar, i);
                        } finally {
                            com.facebook.common.g.a.c(aVar);
                        }
                    }
                    a.this.e();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e() {
            boolean f;
            synchronized (this) {
                this.i = false;
                f = f();
            }
            if (f) {
                c();
            }
        }

        private synchronized boolean f() {
            if (this.e || !this.h || this.i || !com.facebook.common.g.a.a((com.facebook.common.g.a<?>) this.f)) {
                return false;
            }
            this.i = true;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar, int i) {
            com.facebook.common.internal.h.a(com.facebook.common.g.a.a((com.facebook.common.g.a<?>) aVar));
            if (!a((com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                d(aVar, i);
                return;
            }
            this.b.a(this.c, "PostprocessorProducer");
            try {
                try {
                    com.facebook.common.g.a<com.facebook.imagepipeline.g.c> b = b((com.facebook.imagepipeline.g.c) ZeusTransformUtils.preCheckCast(aVar.a(), com.facebook.imagepipeline.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                    am amVar = this.b;
                    String str = this.c;
                    amVar.a(str, "PostprocessorProducer", a(amVar, str, this.d));
                    d(b, i);
                    com.facebook.common.g.a.c(b);
                } catch (Exception e) {
                    am amVar2 = this.b;
                    String str2 = this.c;
                    amVar2.a(str2, "PostprocessorProducer", e, a(amVar2, str2, this.d));
                    c(e);
                    com.facebook.common.g.a.c(null);
                }
            } catch (Throwable th) {
                com.facebook.common.g.a.c(null);
                throw th;
            }
        }

        private Map<String, String> a(am amVar, String str, com.facebook.imagepipeline.k.d dVar) {
            am amVar2 = (am) ZeusTransformUtils.wrapperContextForParams(amVar, am.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.facebook.imagepipeline.k.d dVar2 = (com.facebook.imagepipeline.k.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.facebook.imagepipeline.k.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (amVar2.c(str)) {
                return com.facebook.common.internal.e.a("Postprocessor", dVar2.a());
            }
            return null;
        }

        private boolean a(com.facebook.imagepipeline.g.c cVar) {
            return ZeusTransformUtils.instanceOf(cVar, com.facebook.imagepipeline.g.d.class);
        }

        private com.facebook.common.g.a<com.facebook.imagepipeline.g.c> b(com.facebook.imagepipeline.g.c cVar) {
            com.facebook.imagepipeline.g.d dVar = (com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(cVar, com.facebook.imagepipeline.g.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            com.facebook.common.g.a<Bitmap> a = this.d.a(dVar.f(), this.a.b);
            try {
                return com.facebook.common.g.a.a(new com.facebook.imagepipeline.g.d(a, cVar.h(), dVar.k(), dVar.l()));
            } finally {
                com.facebook.common.g.a.c(a);
            }
        }

        private void d(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar, int i) {
            boolean a = a(i);
            if ((a || h()) && !(a && i())) {
                return;
            }
            d().b(aVar, i);
        }

        private void c(Throwable th) {
            if (i()) {
                d().b(th);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() {
            if (i()) {
                d().b();
            }
        }

        private synchronized boolean h() {
            return this.e;
        }

        private boolean i() {
            synchronized (this) {
                if (this.e) {
                    return false;
                }
                com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar = this.f;
                this.f = null;
                this.e = true;
                com.facebook.common.g.a.c(aVar);
                return true;
            }
        }
    }

    /* compiled from: PostprocessorProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class c extends m<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>, com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            a((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        private c(a aVar) {
            super(aVar);
        }

        public void a(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar, int i) {
            if (b(i)) {
                return;
            }
            d().b(aVar, i);
        }
    }

    /* compiled from: PostprocessorProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class b extends m<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>, com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> implements com.facebook.imagepipeline.k.f {
        final /* synthetic */ ai a;
        private boolean b;

        @Nullable
        private com.facebook.common.g.a<com.facebook.imagepipeline.g.c> c;

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            a((com.facebook.common.g.a<com.facebook.imagepipeline.g.c>) ZeusTransformUtils.preCheckCast(obj, com.facebook.common.g.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private b(final ai aiVar, a aVar, com.facebook.imagepipeline.k.e eVar, ak akVar) {
            super(aVar);
            com.facebook.imagepipeline.k.e eVar2 = (com.facebook.imagepipeline.k.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.facebook.imagepipeline.k.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = aiVar;
            this.b = false;
            this.c = null;
            eVar2.a(this);
            akVar2.a(new e() { // from class: com.facebook.imagepipeline.producers.ai.b.1
                @Override // com.facebook.imagepipeline.producers.e, com.facebook.imagepipeline.producers.al
                public void a() {
                    if (b.this.e()) {
                        b.this.d().b();
                    }
                }
            });
        }

        public void a(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar, int i) {
            if (b(i)) {
                return;
            }
            a(aVar);
            c();
        }

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a(Throwable th) {
            if (e()) {
                d().b(th);
            }
        }

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a() {
            if (e()) {
                d().b();
            }
        }

        @Override // com.facebook.imagepipeline.k.f
        public synchronized void update() {
            c();
        }

        private void c() {
            synchronized (this) {
                if (this.b) {
                    return;
                }
                com.facebook.common.g.a<com.facebook.imagepipeline.g.c> b = com.facebook.common.g.a.b(this.c);
                try {
                    d().b(b, 0);
                } finally {
                    com.facebook.common.g.a.c(b);
                }
            }
        }

        private void a(com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar) {
            synchronized (this) {
                if (this.b) {
                    return;
                }
                com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar2 = this.c;
                this.c = com.facebook.common.g.a.b(aVar);
                com.facebook.common.g.a.c(aVar2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean e() {
            synchronized (this) {
                if (this.b) {
                    return false;
                }
                com.facebook.common.g.a<com.facebook.imagepipeline.g.c> aVar = this.c;
                this.c = null;
                this.b = true;
                com.facebook.common.g.a.c(aVar);
                return true;
            }
        }
    }
}
