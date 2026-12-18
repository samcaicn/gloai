package glide.q_.b.j.f;

import l.m.b.f;

/* compiled from: LogUtils.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c {
    public static final c a = new c();

    public final void a(String str, String str2) {
        b a2;
        glide.f(str, "tag");
        glide.f(str2, "msg");
        d dVar = d.c;
        if (dVar.b() && (a2 = dVar.a()) != null) {
            a2.a(str, str2);
        }
    }

    public final void b(String str, String str2) {
        b a2;
        glide.f(str, "tag");
        glide.f(str2, "msg");
        d dVar = d.c;
        if (dVar.b() && (a2 = dVar.a()) != null) {
            a2.b(str, str2, null);
        }
    }

    public final void c(String str, String str2, Throwable th) {
        b a2;
        glide.f(str, "tag");
        glide.f(str2, "msg");
        glide.f(th, "error");
        d dVar = d.c;
        if (dVar.b() && (a2 = dVar.a()) != null) {
            a2.b(str, str2, th);
        }
    }

    public final void d(String str, Throwable th) {
        b a2;
        glide.f(str, "tag");
        glide.f(th, "error");
        d dVar = d.c;
        if (dVar.b() && (a2 = dVar.a()) != null) {
            a2.b(str, th.getMessage(), th);
        }
    }

    public final void e(String str, String str2) {
        b a2;
        glide.f(str, "tag");
        glide.f(str2, "msg");
        d dVar = d.c;
        if (dVar.b() && (a2 = dVar.a()) != null) {
            a2.c(str, str2);
        }
    }
}
