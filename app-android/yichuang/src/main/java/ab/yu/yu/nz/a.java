package ab.yu.yu.nz;

import android.content.Context;
import android.os.Build;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class a {
    private static boolean a;
    private static boolean b;
    private static boolean c;
    private static boolean d;

    public static boolean a() {
        if (Build.VERSION.SDK_INT < 19) {
            return false;
        }
        if (a) {
            return b;
        }
        try {
            try {
                b = c.a("getenforce").startsWith("Enforcing");
            } catch (IOException e) {
                ab.yu.yu.ab.a.d("DeviceInfoUtil", e.toString());
                b = false;
            }
            a = true;
            return b;
        } catch (Throwable th) {
            a = true;
            throw th;
        }
    }

    public static boolean a(Context context) {
        if (c) {
            return d;
        }
        try {
            try {
                if ((context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).applicationInfo.flags & 1) != 0) {
                    d = true;
                }
                if (!d) {
                    d = context.getApplicationInfo().uid == 1000;
                }
            } catch (Throwable th) {
                d = context.getApplicationInfo().uid == 1000;
            }
            c = true;
            return d;
        } catch (Throwable th2) {
            c = true;
            throw th2;
        }
    }
}
