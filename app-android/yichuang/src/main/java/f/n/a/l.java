package f.n.a;

import android.text.TextUtils;

/* compiled from: OSUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class l {
    public static String a() {
        return f() ? e("ro.build.version.emui", "") : "";
    }

    public static String b() {
        return e("ro.build.display.id", "");
    }

    public static String c() {
        return j() ? e("ro.build.display.id", "") : "";
    }

    public static String d() {
        return l() ? e("ro.miui.ui.version.name", "") : "";
    }

    public static String e(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }

    public static boolean f() {
        return !TextUtils.isEmpty(e("ro.build.version.emui", ""));
    }

    public static boolean g() {
        return a().contains("EmotionUI_3.0");
    }

    public static boolean h() {
        String a = a();
        return "EmotionUI 3".equals(a) || a.contains("EmotionUI_3.1");
    }

    public static boolean i() {
        return g() || h();
    }

    public static boolean j() {
        return b().toLowerCase().contains("flyme");
    }

    public static boolean k() {
        int intValue;
        String c = c();
        if (c.isEmpty()) {
            return false;
        }
        try {
            if (c.toLowerCase().contains("os")) {
                intValue = Integer.valueOf(c.substring(9, 10)).intValue();
            } else {
                intValue = Integer.valueOf(c.substring(6, 7)).intValue();
            }
            return intValue >= 4;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean l() {
        return !TextUtils.isEmpty(e("ro.miui.ui.version.name", ""));
    }

    public static boolean m() {
        String d = d();
        if (d.isEmpty()) {
            return false;
        }
        try {
            return Integer.valueOf(d.substring(1)).intValue() >= 6;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
