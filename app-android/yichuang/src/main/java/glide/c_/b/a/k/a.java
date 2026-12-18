package glide.c_.b.a.k;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a {
    public static c a;

    public static void a(Context context) {
        if (a != null) {
            return;
        }
        a = new c(context);
    }

    public static void b(Context context, String str) {
        new Thread(new b(context, str)).start();
    }

    public static void c(String str, String str2, String str3) {
        c cVar = a;
        if (cVar == null) {
            return;
        }
        cVar.d(str, str2, str3);
    }

    public static void d(String str, String str2, Throwable th) {
        c cVar = a;
        if (cVar == null) {
            return;
        }
        cVar.f(str, str2, th);
    }

    public static void e(String str, String str2, Throwable th, String str3) {
        c cVar = a;
        if (cVar == null) {
            return;
        }
        cVar.g(str, str2, th, str3);
    }

    public static void f(String str, Throwable th) {
        if (a == null || th == null || th.getClass() == null) {
            return;
        }
        a.f(str, th.getClass().getSimpleName(), th);
    }

    public static synchronized void g(Context context, String str) {
        synchronized (a.class) {
            c cVar = a;
            if (cVar == null) {
                return;
            }
            b(context, cVar.b(str));
            a = null;
        }
    }
}
