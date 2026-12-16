package com.facebook.imagepipeline.g;

/* compiled from: CloseableAnimatedImage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends c {
    private com.facebook.imagepipeline.a.a.e b;
    private final com.facebook.imagepipeline.common.b c;

    @Override // com.facebook.imagepipeline.g.c
    public boolean e() {
        return true;
    }

    public a(com.facebook.imagepipeline.a.a.e eVar, com.facebook.imagepipeline.common.b bVar, com.facebook.d.c cVar) {
        this.b = eVar;
        this.c = bVar;
        this.a = cVar;
    }

    @Override // com.facebook.imagepipeline.g.f
    public synchronized int a() {
        return c() ? 0 : this.b.a().a();
    }

    @Override // com.facebook.imagepipeline.g.f
    public synchronized int b() {
        return c() ? 0 : this.b.a().b();
    }

    @Override // com.facebook.imagepipeline.g.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            com.facebook.imagepipeline.a.a.e eVar = this.b;
            if (eVar == null) {
                return;
            }
            this.b = null;
            eVar.c();
        }
    }

    @Override // com.facebook.imagepipeline.g.c
    public synchronized boolean c() {
        return this.b == null;
    }

    @Override // com.facebook.imagepipeline.g.c
    public synchronized int d() {
        return c() ? 0 : this.b.a().g();
    }

    public synchronized com.facebook.imagepipeline.a.a.e f() {
        return this.b;
    }

    public com.facebook.imagepipeline.common.b g() {
        return this.c;
    }
}
