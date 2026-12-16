package com.facebook.imagepipeline.c;

/* compiled from: NoOpImageCacheStatsTracker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class t implements n {
    private static t a;

    @Override // com.facebook.imagepipeline.c.n
    public void a() {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void a(com.facebook.cache.a.d dVar) {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void a(h<?, ?> hVar) {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void b() {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void b(com.facebook.cache.a.d dVar) {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void b(h<?, ?> hVar) {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void c() {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void c(com.facebook.cache.a.d dVar) {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void d() {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void d(com.facebook.cache.a.d dVar) {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void e() {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void f() {
    }

    @Override // com.facebook.imagepipeline.c.n
    public void g() {
    }

    private t() {
    }

    public static synchronized t h() {
        t tVar;
        synchronized (t.class) {
            if (a == null) {
                a = new t();
            }
            tVar = a;
        }
        return tVar;
    }
}
