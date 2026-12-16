package com.bytedance.framwork.core.b.f;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.exception.BytePatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Locale;

/* compiled from: RomUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j {
    public static boolean a = false;
    public static boolean b = false;
    private static final CharSequence c = "sony";
    private static final CharSequence d = "amigo";
    private static final CharSequence e = "funtouch";
    private static String f;
    private static Method g;

    public static String a() {
        if (b && !TextUtils.isEmpty(f)) {
            return f;
        }
        String s = s();
        f = s;
        return s;
    }

    private static String s() {
        if (r()) {
            return j();
        }
        if (o()) {
            return l();
        }
        if (m()) {
            return n();
        }
        String k = k();
        if (!TextUtils.isEmpty(k)) {
            return k;
        }
        if (e()) {
            return d();
        }
        if (f()) {
            return g();
        }
        if (c()) {
            return b();
        }
        String h = h();
        if (!TextUtils.isEmpty(h)) {
            return h;
        }
        b = true;
        return Build.DISPLAY;
    }

    public static String b() {
        return a("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean c() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.getDefault());
        return lowerCase.contains(AppConstants.CHANNEL_360) || lowerCase.contains("qiku");
    }

    public static String d() {
        return a("ro.vivo.os.build.display.id") + "_" + a("ro.vivo.product.version");
    }

    public static boolean e() {
        String a2 = a("ro.vivo.os.build.display.id");
        return !TextUtils.isEmpty(a2) && a2.toLowerCase(Locale.getDefault()).contains(e);
    }

    public static boolean f() {
        return !TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase(Locale.getDefault()).contains(d);
    }

    public static String g() {
        return Build.DISPLAY + "_" + a("ro.gn.sv.version");
    }

    public static String h() {
        if (!i()) {
            return "";
        }
        return "eui_" + a("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static boolean i() {
        return !TextUtils.isEmpty(a("ro.letv.release.version"));
    }

    public static String j() {
        if (!r()) {
            return "";
        }
        return "miui_" + a("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    public static String k() {
        String p = p();
        if (p == null || !p.toLowerCase(Locale.getDefault()).contains("emotionui")) {
            return "";
        }
        return p + "_" + Build.DISPLAY;
    }

    public static String l() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase(Locale.getDefault()).contains("flyme")) ? "" : str;
    }

    public static boolean m() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.toLowerCase(Locale.getDefault()).contains(AppConstants.CHANNEL_OPPO);
    }

    public static String n() {
        if (!m()) {
            return "";
        }
        return "coloros_" + a("ro.build.version.opporom") + "_" + Build.DISPLAY;
    }

    private static String a(String str) {
        String b2 = b(str);
        if (!TextUtils.isEmpty(b2)) {
            return b2;
        }
        String str2 = "";
        BufferedReader bufferedReader = null;
        try {
            Process exec = Runtime.getRuntime().exec("getprop " + str);
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(exec.getInputStream()), BytePatchException.ErrorCode.modifySameFile);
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

    private static String b(String str) {
        try {
            if (g == null) {
                g = ZeusTransformUtils.forName("android.os.SystemProperties", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("get", String.class);
            }
            return (String) ZeusTransformUtils.preCheckCast(g.invoke(null, str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static boolean o() {
        return Build.DISPLAY.contains("Flyme") || "flyme".equals(Build.USER);
    }

    public static String p() {
        if (Build.VERSION.SDK_INT >= 21) {
            return a("ro.build.version.emui");
        }
        return q();
    }

    public static String q() {
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, "ro.build.version.emui");
            if (ZeusTransformUtils.instanceOf(invoke, String.class)) {
                return (String) ZeusTransformUtils.preCheckCast(invoke, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static boolean r() {
        try {
            if (ZeusTransformUtils.forName("miui.os.Build", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) != null) {
                a = true;
                return true;
            }
        } catch (Exception unused) {
        }
        return a;
    }
}
