package yu.yu.yu.ab;

import android.util.Log;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class d {
    public static boolean a = false;

    public static void a(String str, Object... objArr) {
        a(3, String.format(Locale.ROOT, str, objArr));
    }

    public static void b(String str, Object... objArr) {
        a(6, String.format(Locale.ROOT, str, objArr));
    }

    public static void c(String str, Object... objArr) {
        a(4, String.format(Locale.ROOT, str, objArr));
    }

    public static void d(String str, Object... objArr) {
        a(2, String.format(Locale.ROOT, str, objArr));
    }

    public static void e(String str, Object... objArr) {
        a(5, String.format(Locale.ROOT, str, objArr));
    }

    public static void a(String str) {
        a(5, str);
    }

    public static void a(int i, String str) {
        if (a) {
            switch (i) {
                case 2:
                    Log.v("report", str);
                    return;
                case 3:
                    Log.d("report", str);
                    return;
                case 4:
                    Log.i("report", str);
                    return;
                case 5:
                    Log.w("report", str);
                    return;
                case 6:
                    Log.e("report", str);
                    return;
                default:
                    return;
            }
        }
    }
}
