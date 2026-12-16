package com.facebook.cache.a;

/* compiled from: NoOpCacheEventListener.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h implements c {
    private static h a;

    @Override // com.facebook.cache.a.c
    public void a() {
    }

    @Override // com.facebook.cache.a.c
    public void a(b bVar) {
    }

    @Override // com.facebook.cache.a.c
    public void b(b bVar) {
    }

    @Override // com.facebook.cache.a.c
    public void c(b bVar) {
    }

    @Override // com.facebook.cache.a.c
    public void d(b bVar) {
    }

    @Override // com.facebook.cache.a.c
    public void e(b bVar) {
    }

    @Override // com.facebook.cache.a.c
    public void f(b bVar) {
    }

    @Override // com.facebook.cache.a.c
    public void g(b bVar) {
    }

    private h() {
    }

    public static synchronized h b() {
        h hVar;
        synchronized (h.class) {
            if (a == null) {
                a = new h();
            }
            hVar = a;
        }
        return hVar;
    }
}
