package com.facebook.imagepipeline.producers;

import android.graphics.Bitmap;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;

/* compiled from: DecodeProducer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l implements aj<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
    private final com.facebook.common.f.a a;
    private final Executor b;
    private final com.facebook.imagepipeline.e.c c;
    private final com.facebook.imagepipeline.e.e d;
    private final aj<com.facebook.imagepipeline.g.e> e;
    private final boolean f;
    private final boolean g;
    private final boolean h;
    private final int i;

    public l(com.facebook.common.f.a aVar, Executor executor, com.facebook.imagepipeline.e.c cVar, com.facebook.imagepipeline.e.e eVar, boolean z, boolean z2, boolean z3, aj<com.facebook.imagepipeline.g.e> ajVar, int i) {
        com.facebook.common.f.a aVar2 = (com.facebook.common.f.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.common.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Executor executor2 = (Executor) ZeusTransformUtils.wrapperContextForParams(executor, Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.e.c cVar2 = (com.facebook.imagepipeline.e.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.facebook.imagepipeline.e.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.facebook.imagepipeline.e.e eVar2 = (com.facebook.imagepipeline.e.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.facebook.imagepipeline.e.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aj ajVar2 = (aj) ZeusTransformUtils.wrapperContextForParams(ajVar, aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = (com.facebook.common.f.a) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(aVar2), com.facebook.common.f.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.b = (Executor) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(executor2), Executor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.c = (com.facebook.imagepipeline.e.c) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(cVar2), com.facebook.imagepipeline.e.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.d = (com.facebook.imagepipeline.e.e) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(eVar2), com.facebook.imagepipeline.e.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.f = z;
        this.g = z2;
        this.e = (aj) ZeusTransformUtils.preCheckCast(com.facebook.common.internal.h.a(ajVar2), aj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.h = z3;
        this.i = i;
    }

    @Override // com.facebook.imagepipeline.producers.aj
    public void a(Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> consumer, ak akVar) {
        Consumer<com.facebook.imagepipeline.g.e> bVar;
        Consumer consumer2 = (Consumer) ZeusTransformUtils.wrapperContextForParams(consumer, Consumer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ak akVar2 = (ak) ZeusTransformUtils.wrapperContextForParams(akVar, ak.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        try {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a("DecodeProducer#produceResults");
            }
            if (!com.facebook.common.j.f.b(akVar2.a().b())) {
                bVar = new a(this, consumer2, akVar2, this.h, this.i);
            } else {
                bVar = new b(this, consumer2, akVar2, new com.facebook.imagepipeline.e.f(this.a), this.d, this.h, this.i);
            }
            this.e.a(bVar, akVar2);
        } finally {
            if (com.facebook.imagepipeline.l.b.b()) {
                com.facebook.imagepipeline.l.b.a();
            }
        }
    }

    /* compiled from: DecodeProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private abstract class c extends m<com.facebook.imagepipeline.g.e, com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> {
        private final String a;
        final /* synthetic */ l b;
        private final ak c;
        private final am d;
        private final com.facebook.imagepipeline.common.b e;
        private boolean f;
        private final u g;

        public abstract int a(com.facebook.imagepipeline.g.e eVar);

        public abstract com.facebook.imagepipeline.g.i c();

        @Override // com.facebook.imagepipeline.producers.b
        public /* synthetic */ void a(Object obj, int i) {
            b((com.facebook.imagepipeline.g.e) ZeusTransformUtils.preCheckCast(obj, com.facebook.imagepipeline.g.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), i);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public c(final com.facebook.imagepipeline.producers.l r3, com.facebook.imagepipeline.producers.Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> r4, com.facebook.imagepipeline.producers.ak r5, final boolean r6, int r7) {
            /*
                r2 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.facebook.imagepipeline.producers.Consumer r4 = (com.facebook.imagepipeline.producers.Consumer) r4
                java.lang.Class<com.facebook.imagepipeline.producers.ak> r0 = com.facebook.imagepipeline.producers.ak.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                com.facebook.imagepipeline.producers.ak r5 = (com.facebook.imagepipeline.producers.ak) r5
                r2.b = r3
                r2.<init>(r4)
                java.lang.String r4 = "ProgressiveDecoder"
                r2.a = r4
                r2.c = r5
                com.facebook.imagepipeline.producers.am r4 = r5.c()
                r2.d = r4
                com.facebook.imagepipeline.k.b r4 = r5.a()
                com.facebook.imagepipeline.common.b r4 = r4.j()
                r2.e = r4
                r0 = 0
                r2.f = r0
                com.facebook.imagepipeline.producers.l$c$1 r0 = new com.facebook.imagepipeline.producers.l$c$1
                r0.<init>(r2, r3, r5, r7)
                com.facebook.imagepipeline.producers.u r7 = new com.facebook.imagepipeline.producers.u
                java.util.concurrent.Executor r1 = com.facebook.imagepipeline.producers.l.c(r3)
                int r4 = r4.a
                r7.<init>(r1, r0, r4)
                r2.g = r7
                com.facebook.imagepipeline.producers.l$c$2 r4 = new com.facebook.imagepipeline.producers.l$c$2
                r4.<init>()
                r5.a(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.l.c.<init>(com.facebook.imagepipeline.producers.l, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.ak, boolean, int):void");
        }

        public void b(com.facebook.imagepipeline.g.e eVar, int i) {
            boolean b;
            try {
                if (com.facebook.imagepipeline.l.b.b()) {
                    com.facebook.imagepipeline.l.b.a("DecodeProducer#onNewResultImpl");
                }
                boolean a = a(i);
                if (a && !com.facebook.imagepipeline.g.e.e(eVar)) {
                    c(new com.facebook.common.j.a("Encoded image is not valid."));
                    if (b) {
                        return;
                    } else {
                        return;
                    }
                }
                if (!a(eVar, i)) {
                    if (com.facebook.imagepipeline.l.b.b()) {
                        com.facebook.imagepipeline.l.b.a();
                        return;
                    }
                    return;
                }
                boolean b2 = b(i, 4);
                if (a || b2 || this.c.h()) {
                    this.g.b();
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

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a(float f) {
            super.a(f * 0.99f);
        }

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a(Throwable th) {
            c(th);
        }

        @Override // com.facebook.imagepipeline.producers.m, com.facebook.imagepipeline.producers.b
        public void a() {
            f();
        }

        public boolean a(com.facebook.imagepipeline.g.e eVar, int i) {
            return this.g.a(eVar, i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:38:0x00d4 A[Catch: Exception -> 0x015a, a -> 0x015d, all -> 0x01b2, TryCatch #0 {all -> 0x01b2, blocks: (B:24:0x0091, B:28:0x00aa, B:33:0x00ba, B:34:0x00c1, B:36:0x00ce, B:38:0x00d4, B:40:0x00da, B:42:0x00ea, B:44:0x00f2, B:47:0x011e, B:49:0x012a, B:54:0x0138, B:56:0x0149, B:57:0x014c, B:64:0x019c, B:70:0x015f, B:73:0x016a, B:74:0x0190, B:82:0x0111, B:87:0x00bf, B:88:0x00af), top: B:23:0x0091 }] */
        /* JADX WARN: Removed duplicated region for block: B:52:0x0131  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x0149 A[Catch: all -> 0x01b2, TryCatch #0 {all -> 0x01b2, blocks: (B:24:0x0091, B:28:0x00aa, B:33:0x00ba, B:34:0x00c1, B:36:0x00ce, B:38:0x00d4, B:40:0x00da, B:42:0x00ea, B:44:0x00f2, B:47:0x011e, B:49:0x012a, B:54:0x0138, B:56:0x0149, B:57:0x014c, B:64:0x019c, B:70:0x015f, B:73:0x016a, B:74:0x0190, B:82:0x0111, B:87:0x00bf, B:88:0x00af), top: B:23:0x0091 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void c(com.facebook.imagepipeline.g.e r20, int r21) {
            /*
                Method dump skipped, instructions count: 440
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.l.c.c(com.facebook.imagepipeline.g.e, int):void");
        }

        private Map<String, String> a(@Nullable com.facebook.imagepipeline.g.c cVar, long j, com.facebook.imagepipeline.g.i iVar, boolean z, String str, String str2, String str3, String str4) {
            com.facebook.imagepipeline.g.i iVar2 = (com.facebook.imagepipeline.g.i) ZeusTransformUtils.wrapperContextForParams(iVar, com.facebook.imagepipeline.g.i.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!this.d.c(this.c.b())) {
                return null;
            }
            String valueOf = String.valueOf(j);
            String valueOf2 = String.valueOf(iVar2.b());
            String valueOf3 = String.valueOf(z);
            if (ZeusTransformUtils.instanceOf(cVar, com.facebook.imagepipeline.g.d.class)) {
                Bitmap f = ((com.facebook.imagepipeline.g.d) ZeusTransformUtils.preCheckCast(cVar, com.facebook.imagepipeline.g.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).f();
                String str5 = f.getWidth() + "x" + f.getHeight();
                HashMap hashMap = new HashMap(8);
                hashMap.put("bitmapSize", str5);
                hashMap.put("queueTime", valueOf);
                hashMap.put("hasGoodQuality", valueOf2);
                hashMap.put("isFinal", valueOf3);
                hashMap.put("encodedImageSize", str2);
                hashMap.put("imageFormat", str);
                hashMap.put("requestedImageSize", str3);
                hashMap.put("sampleSize", str4);
                return com.facebook.common.internal.e.a(hashMap);
            }
            HashMap hashMap2 = new HashMap(7);
            hashMap2.put("queueTime", valueOf);
            hashMap2.put("hasGoodQuality", valueOf2);
            hashMap2.put("isFinal", valueOf3);
            hashMap2.put("encodedImageSize", str2);
            hashMap2.put("imageFormat", str);
            hashMap2.put("requestedImageSize", str3);
            hashMap2.put("sampleSize", str4);
            return com.facebook.common.internal.e.a(hashMap2);
        }

        private synchronized boolean e() {
            return this.f;
        }

        private void b(boolean z) {
            synchronized (this) {
                if (z) {
                    if (!this.f) {
                        d().b(1.0f);
                        this.f = true;
                        this.g.a();
                    }
                }
            }
        }

        private void a(com.facebook.imagepipeline.g.c cVar, int i) {
            com.facebook.common.g.a<com.facebook.imagepipeline.g.c> a = com.facebook.common.g.a.a(cVar);
            try {
                b(a(i));
                d().b(a, i);
            } finally {
                com.facebook.common.g.a.c(a);
            }
        }

        private void c(Throwable th) {
            b(true);
            d().b(th);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            b(true);
            d().b();
        }
    }

    /* compiled from: DecodeProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class a extends c {
        final /* synthetic */ l a;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(com.facebook.imagepipeline.producers.l r9, com.facebook.imagepipeline.producers.Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> r10, com.facebook.imagepipeline.producers.ak r11, boolean r12, int r13) {
            /*
                r8 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
                r4 = r10
                com.facebook.imagepipeline.producers.Consumer r4 = (com.facebook.imagepipeline.producers.Consumer) r4
                java.lang.Class<com.facebook.imagepipeline.producers.ak> r10 = com.facebook.imagepipeline.producers.ak.class
                java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r10, r1)
                r5 = r10
                com.facebook.imagepipeline.producers.ak r5 = (com.facebook.imagepipeline.producers.ak) r5
                r8.a = r9
                r2 = r8
                r3 = r9
                r6 = r12
                r7 = r13
                r2.<init>(r3, r4, r5, r6, r7)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.l.a.<init>(com.facebook.imagepipeline.producers.l, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.ak, boolean, int):void");
        }

        @Override // com.facebook.imagepipeline.producers.l.c
        public synchronized boolean a(com.facebook.imagepipeline.g.e eVar, int i) {
            if (b(i)) {
                return false;
            }
            return super.a(eVar, i);
        }

        @Override // com.facebook.imagepipeline.producers.l.c
        public int a(com.facebook.imagepipeline.g.e eVar) {
            return eVar.s();
        }

        @Override // com.facebook.imagepipeline.producers.l.c
        public com.facebook.imagepipeline.g.i c() {
            return com.facebook.imagepipeline.g.g.a(0, false, false);
        }
    }

    /* compiled from: DecodeProducer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private class b extends c {
        final /* synthetic */ l a;
        private final com.facebook.imagepipeline.e.f c;
        private final com.facebook.imagepipeline.e.e d;
        private int e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public b(com.facebook.imagepipeline.producers.l r9, com.facebook.imagepipeline.producers.Consumer<com.facebook.common.g.a<com.facebook.imagepipeline.g.c>> r10, com.facebook.imagepipeline.producers.ak r11, com.facebook.imagepipeline.e.f r12, com.facebook.imagepipeline.e.e r13, boolean r14, int r15) {
            /*
                r8 = this;
                java.lang.Class<com.facebook.imagepipeline.producers.Consumer> r0 = com.facebook.imagepipeline.producers.Consumer.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
                r4 = r10
                com.facebook.imagepipeline.producers.Consumer r4 = (com.facebook.imagepipeline.producers.Consumer) r4
                java.lang.Class<com.facebook.imagepipeline.producers.ak> r10 = com.facebook.imagepipeline.producers.ak.class
                java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r11, r10, r1)
                r5 = r10
                com.facebook.imagepipeline.producers.ak r5 = (com.facebook.imagepipeline.producers.ak) r5
                java.lang.Class<com.facebook.imagepipeline.e.e> r10 = com.facebook.imagepipeline.e.e.class
                java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r13, r10, r1)
                com.facebook.imagepipeline.e.e r10 = (com.facebook.imagepipeline.e.e) r10
                r8.a = r9
                r2 = r8
                r3 = r9
                r6 = r14
                r7 = r15
                r2.<init>(r3, r4, r5, r6, r7)
                java.lang.Object r9 = com.facebook.common.internal.h.a(r12)
                java.lang.Class<com.facebook.imagepipeline.e.f> r11 = com.facebook.imagepipeline.e.f.class
                java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r11, r1)
                com.facebook.imagepipeline.e.f r9 = (com.facebook.imagepipeline.e.f) r9
                r8.c = r9
                java.lang.Object r9 = com.facebook.common.internal.h.a(r10)
                java.lang.Class<com.facebook.imagepipeline.e.e> r10 = com.facebook.imagepipeline.e.e.class
                java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r10, r1)
                com.facebook.imagepipeline.e.e r9 = (com.facebook.imagepipeline.e.e) r9
                r8.d = r9
                r9 = 0
                r8.e = r9
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.imagepipeline.producers.l.b.<init>(com.facebook.imagepipeline.producers.l, com.facebook.imagepipeline.producers.Consumer, com.facebook.imagepipeline.producers.ak, com.facebook.imagepipeline.e.f, com.facebook.imagepipeline.e.e, boolean, int):void");
        }

        @Override // com.facebook.imagepipeline.producers.l.c
        public synchronized boolean a(com.facebook.imagepipeline.g.e eVar, int i) {
            boolean a = super.a(eVar, i);
            if ((b(i) || b(i, 8)) && !b(i, 4) && com.facebook.imagepipeline.g.e.e(eVar) && eVar.k() == com.facebook.d.b.a) {
                if (!this.c.a(eVar)) {
                    return false;
                }
                int b = this.c.b();
                int i2 = this.e;
                if (b <= i2) {
                    return false;
                }
                if (b < this.d.a(i2) && !this.c.c()) {
                    return false;
                }
                this.e = b;
            }
            return a;
        }

        @Override // com.facebook.imagepipeline.producers.l.c
        public int a(com.facebook.imagepipeline.g.e eVar) {
            return this.c.a();
        }

        @Override // com.facebook.imagepipeline.producers.l.c
        public com.facebook.imagepipeline.g.i c() {
            return this.d.b(this.c.b());
        }
    }
}
