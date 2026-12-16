package f.h.b.a.b.j;

import android.os.Build;
import android.text.TextUtils;
import cn.sharesdk.onekeyshare.BuildConfig;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Locale;

/* compiled from: RomUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class i {
    public static final CharSequence a = "amigo";
    public static final CharSequence b = "funtouch";

    /* renamed from: c, reason: collision with root package name */
    public static boolean f1335c;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f1336d;

    /* renamed from: e, reason: collision with root package name */
    public static String f1337e;

    /* renamed from: f, reason: collision with root package name */
    public static Method f1338f;

    public static String a() {
        if (f1336d && !TextUtils.isEmpty(f1337e)) {
            return f1337e;
        }
        String u = u();
        f1337e = u;
        return u;
    }

    public static String b(String str) {
        String d2 = d(str);
        if (!TextUtils.isEmpty(d2)) {
            return d2;
        }
        String str2 = BuildConfig.FLAVOR;
        BufferedReader bufferedReader = null;
        try {
            Process exec = Runtime.getRuntime().exec("getprop " + str);
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(exec.getInputStream()), 1024);
            try {
                str2 = bufferedReader2.readLine();
                exec.destroy();
                d.a(bufferedReader2);
                return str2;
            } catch (Throwable unused) {
                bufferedReader = bufferedReader2;
                d.a(bufferedReader);
                return str2;
            }
        } catch (Throwable unused2) {
        }
    }

    public static String c() {
        return b("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static String d(String str) {
        try {
            if (f1338f == null) {
                f1338f = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            }
            return (String) f1338f.invoke(null, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return BuildConfig.FLAVOR;
        }
    }

    public static boolean e() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        return lowerCase.contains("360") || lowerCase.contains("qiku");
    }

    public static String f() {
        return b("ro.vivo.os.build.display.id") + "_" + b("ro.vivo.product.version");
    }

    public static boolean g() {
        String b2 = b("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(b2) && b2.toLowerCase(Locale.getDefault()).contains(b);
    }

    public static boolean h() {
        String str = Build.DISPLAY;
        return !TextUtils.isEmpty(str) && str.toLowerCase(Locale.getDefault()).contains(a);
    }

    public static String i() {
        return Build.DISPLAY + "_" + b("ro.gn.sv.version");
    }

    public static String j() {
        if (!k()) {
            return BuildConfig.FLAVOR;
        }
        return "eui_" + b("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static boolean k() {
        return !TextUtils.isEmpty(b("ro.letv.release.version"));
    }

    public static String l() {
        if (!t()) {
            return BuildConfig.FLAVOR;
        }
        return "miui_" + b("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    public static String m() {
        String r = r();
        if (r == null || !r.toLowerCase(Locale.getDefault()).contains("emotionui")) {
            return BuildConfig.FLAVOR;
        }
        return r + "_" + Build.DISPLAY;
    }

    public static String n() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase(Locale.getDefault()).contains("flyme")) ? BuildConfig.FLAVOR : str;
    }

    public static boolean o() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase(Locale.getDefault()).contains("oppo");
    }

    public static String p() {
        if (!o()) {
            return BuildConfig.FLAVOR;
        }
        return "coloros_" + b("ro.build.version.opporom") + "_" + Build.DISPLAY;
    }

    public static boolean q() {
        return Build.DISPLAY.contains("Flyme") || "flyme".equals(Build.USER);
    }

    public static String r() {
        if (Build.VERSION.SDK_INT >= 21) {
            return b("ro.build.version.emui");
        }
        return s();
    }

    public static String s() {
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, "ro.build.version.emui");
            if (invoke instanceof String) {
                return (String) invoke;
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return BuildConfig.FLAVOR;
        }
    }

    public static boolean t() {
        try {
            if (Class.forName("miui.os.Build") != null) {
                f1335c = true;
                return true;
            }
        } catch (Exception unused) {
        }
        return f1335c;
    }

    public static String u() {
        if (t()) {
            return l();
        }
        if (q()) {
            return n();
        }
        if (o()) {
            return p();
        }
        String m = m();
        if (!TextUtils.isEmpty(m)) {
            return m;
        }
        if (g()) {
            return f();
        }
        if (h()) {
            return i();
        }
        if (e()) {
            return c();
        }
        String j = j();
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        f1336d = true;
        return Build.DISPLAY;
    }
}
