package com.umeng.analytics.pro;

import android.os.Build;
import android.text.TextUtils;

/* compiled from: RomUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class aq {
    private static String a = "";
    private static String b = "";
    private static final String c = "hw_sc.build.platform.version";
    private static final String d = "ro.build.version.emui";
    private static final String e = "ro.build.version.magic";
    private static final String f = "ro.miui.ui.version.name";
    private static final String g = "ro.build.version.opporom";
    private static final String h = "ro.vivo.os.name";
    private static final String i = "ro.vivo.os.version";
    private static final String j = "ro.build.version.oplusrom";
    private static final String k = "ro.rom.version";

    private static boolean a() {
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return !TextUtils.isEmpty((String) cls.getMethod("getOsBrand", new Class[0]).invoke(cls, new Object[0]));
        } catch (Throwable unused) {
            return false;
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(a)) {
            e(str);
        }
        return b;
    }

    public static String c(String str) {
        return TextUtils.isEmpty(str) ? "" : str.replaceAll(" ", "").toUpperCase();
    }

    private static String d(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", String.class).invoke(cls, str);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void e(String str) {
        try {
            String c2 = c(str);
            char c3 = 65535;
            switch (c2.hashCode()) {
                case -1881642058:
                    if (c2.equals("REALME")) {
                        c3 = 4;
                        break;
                    }
                    break;
                case -1706170181:
                    if (c2.equals("XIAOMI")) {
                        c3 = 2;
                        break;
                    }
                    break;
                case -602397472:
                    if (c2.equals("ONEPLUS")) {
                        c3 = 7;
                        break;
                    }
                    break;
                case 2432928:
                    if (c2.equals("OPPO")) {
                        c3 = 5;
                        break;
                    }
                    break;
                case 2634924:
                    if (c2.equals("VIVO")) {
                        c3 = 6;
                        break;
                    }
                    break;
                case 68924490:
                    if (c2.equals("HONOR")) {
                        c3 = 1;
                        break;
                    }
                    break;
                case 77852109:
                    if (c2.equals("REDMI")) {
                        c3 = 3;
                        break;
                    }
                    break;
                case 2141820391:
                    if (c2.equals("HUAWEI")) {
                        c3 = 0;
                        break;
                    }
                    break;
            }
            switch (c3) {
                case 0:
                    if (a()) {
                        b = d(c);
                        a = "HarmonyOS";
                        return;
                    } else {
                        a = "EMUI";
                        b = d(d);
                        return;
                    }
                case 1:
                    if (!TextUtils.isEmpty(d(e))) {
                        a = "MagicUI";
                        b = d(e);
                        return;
                    } else {
                        a = "EMUI";
                        b = d(d);
                        return;
                    }
                case 2:
                case 3:
                    a = "MIUI";
                    b = d(f);
                    return;
                case 4:
                case 5:
                    a = "ColorOS";
                    b = d(g);
                    return;
                case 6:
                    a = "Funtouch";
                    b = d(i);
                    return;
                case 7:
                    a = "HydrogenOS";
                    String d2 = d(k);
                    if (TextUtils.isEmpty(d2)) {
                        a = "ColorOS";
                        d2 = d(j);
                    }
                    b = d2;
                    return;
                default:
                    a = "Android";
                    b = Build.VERSION.RELEASE;
                    return;
            }
        } catch (Throwable unused) {
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(a)) {
            e(str);
        }
        return a;
    }
}
