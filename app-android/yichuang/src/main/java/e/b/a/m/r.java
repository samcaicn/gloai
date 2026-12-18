package e.b.a.m;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;

/* compiled from: TLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class r {
    public static glide.d_.a.c a;
    public static boolean b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f341c;

    static {
        if (String.valueOf(10065).charAt(0) >= '4') {
            f341c = 10009664;
        } else {
            f341c = 10065;
        }
    }

    public static void a(Context context, @NonNull glide.d_.a.c cVar) {
        try {
            b = (context.getApplicationInfo().flags & 2) != 0;
        } catch (Throwable unused) {
            b = true;
        }
        a = cVar;
    }

    public static void b(String str) {
        c(str, null);
    }

    public static void c(String str, Throwable th) {
        glide.d_.a.c cVar = a;
        if (cVar != null) {
            cVar.a(str, th);
        } else if (b) {
            Log.d("AppLog", str, th);
        }
    }

    public static void d(Throwable th) {
        c("U SHALL NOT PASS!", th);
    }
}
