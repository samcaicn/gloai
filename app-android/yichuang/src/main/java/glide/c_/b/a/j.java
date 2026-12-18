package glide.c_.b.a;

import cn.sharesdk.onekeyshare.BuildConfig;
import com.alipay.sdk.app.k;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j {
    public static boolean a;
    public static String b;

    public static String a() {
        return b;
    }

    public static String b(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + "}";
    }

    public static void c(String str) {
        b = str;
    }

    public static void d(boolean z) {
        a = z;
    }

    public static boolean e() {
        return a;
    }

    public static String f() {
        k b2 = k.b(k.c.a());
        return b(b2.a(), b2.b(), BuildConfig.FLAVOR);
    }

    public static String g() {
        k b2 = k.b(k.f.a());
        return b(b2.a(), b2.b(), BuildConfig.FLAVOR);
    }

    public static String h() {
        k b2 = k.b(k.e.a());
        return b(b2.a(), b2.b(), BuildConfig.FLAVOR);
    }
}
