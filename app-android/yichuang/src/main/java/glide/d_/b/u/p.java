package glide.d_.b.u;

import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class p {
    public static void a(Object obj) {
        if (glide.d_.b.n.z().isDebugMode()) {
            Log.i("npth", String.valueOf(obj));
        }
    }

    public static void b(String str) {
        if (glide.d_.b.n.z().isDebugMode()) {
            Log.w("npth", str);
        }
    }

    public static void c(String str, Object obj) {
        if (glide.d_.b.n.z().isDebugMode()) {
            Log.i("npth", str + " " + obj);
        }
    }

    public static void d(String str, Object obj, Throwable th) {
        if (glide.d_.b.n.z().isDebugMode()) {
            Log.e("npth", str + " " + obj, th);
        }
    }

    public static void e(String str, Throwable th) {
        if (glide.d_.b.n.z().isDebugMode()) {
            Log.e("npth", str + " NPTH Catch Error", th);
        }
    }

    public static void f(Throwable th) {
        if (glide.d_.b.n.z().isDebugMode()) {
            Log.e("npth", "NPTH Catch Error", th);
        }
    }

    public static void g(Object obj) {
        if (glide.d_.b.n.z().isDebugMode()) {
            Log.d("npth", String.valueOf(obj));
        }
    }

    public static void h(Throwable th) {
        if (glide.d_.b.n.z().isDebugMode()) {
            Log.w("npth", "NPTH Catch Error", th);
        }
    }
}
