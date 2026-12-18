package com.bytedance.bdinstall.l_;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.DeviceUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

/* compiled from: RomUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class p {
    private static final CharSequence a = "sony";
    private static final CharSequence b = "amigo";
    private static final r<Boolean> c = new r<Boolean>() { // from class: com.bytedance.bdinstall.l_.p.1
        @Override // com.bytedance.bdinstall.l_.r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean create(Object... objArr) {
            try {
                Class forName = ZeusTransformUtils.forName("com.huawei.system.BuildEx", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                return Boolean.valueOf("harmony".equals(forName.getMethod("getOsBrand", new Class[0]).invoke(forName, new Object[0])));
            } catch (Throwable unused) {
                com.bytedance.bdinstall.q.b("isn't harmony");
                return false;
            }
        }
    };

    public static String a() {
        return b("ro.build.version.emui");
    }

    public static String b() {
        if (o()) {
            return p();
        }
        if (s()) {
            return v();
        }
        String q = q();
        if (!TextUtils.isEmpty(q)) {
            return q;
        }
        if (h()) {
            return f();
        }
        if (g()) {
            return r();
        }
        if (i()) {
            return j();
        }
        if (e()) {
            return d();
        }
        String k = k();
        return !TextUtils.isEmpty(k) ? k : Build.DISPLAY;
    }

    public static String c() {
        String a2 = a("persist.pxr.product.forcename", "");
        if (TextUtils.isEmpty(a2)) {
            a2 = a("pxr.vendorhw.product.name", "");
        }
        return TextUtils.isEmpty(a2) ? Build.PRODUCT : a2;
    }

    public static String a(String str, String str2) {
        try {
            return (String) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("android.os.SystemProperties", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("get", String.class, String.class).invoke(null, str, str2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception unused) {
            return str2;
        }
    }

    public static String d() {
        return b("ro.build.uiversion") + "_" + Build.DISPLAY;
    }

    public static boolean e() {
        String str = Build.MANUFACTURER + Build.BRAND;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.contains(AppConstants.CHANNEL_360) || lowerCase.contains("qiku");
    }

    public static String f() {
        return b("ro.vivo.os.build.display.id") + "_" + b("ro.vivo.product.version");
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = a();
        }
        return (!TextUtils.isEmpty(str) && (str.toLowerCase().contains("emotionui") || str.toLowerCase().contains("magicui"))) || G() || m();
    }

    public static boolean g() {
        return (!TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.contains("Flyme")) || "flyme".equals(Build.USER);
    }

    public static boolean h() {
        return !TextUtils.isEmpty(b("ro.vivo.os.build.display.id"));
    }

    public static boolean i() {
        return !TextUtils.isEmpty(Build.DISPLAY) && Build.DISPLAY.toLowerCase().contains(b);
    }

    public static String j() {
        return Build.DISPLAY + "_" + b("ro.gn.sv.version");
    }

    public static String k() {
        if (!l()) {
            return "";
        }
        return "eui_" + b("ro.letv.release.version") + "_" + Build.DISPLAY;
    }

    public static boolean l() {
        return !TextUtils.isEmpty(b("ro.letv.release.version"));
    }

    private static boolean G() {
        return (!TextUtils.isEmpty(Build.BRAND) && Build.BRAND.toLowerCase().startsWith("huawei")) || (!TextUtils.isEmpty(Build.MANUFACTURER) && Build.MANUFACTURER.toLowerCase().startsWith("huawei"));
    }

    public static boolean m() {
        return (!TextUtils.isEmpty(Build.BRAND) && Build.BRAND.toLowerCase().startsWith("honor")) || (!TextUtils.isEmpty(Build.MANUFACTURER) && Build.MANUFACTURER.toLowerCase().startsWith("honor")) || "HONOR".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean n() {
        try {
            Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            String str = (String) ZeusTransformUtils.preCheckCast(forName.getDeclaredMethod("get", String.class).invoke(forName, "ro.build.version.emui"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!TextUtils.isEmpty(str)) {
                com.bytedance.bdinstall.q.a("honor# oldHonor device, version is" + str);
                return true;
            }
        } catch (Exception e) {
            com.bytedance.bdinstall.q.b("Honor# " + e.getMessage(), e);
        }
        return false;
    }

    public static boolean o() {
        try {
            return ZeusTransformUtils.forName("miui.os.Build", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getName().length() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static String p() {
        if (!o()) {
            return "";
        }
        return "miui_" + b("ro.miui.ui.version.name") + "_" + Build.VERSION.INCREMENTAL;
    }

    public static String q() {
        String a2 = a();
        if (a2 == null) {
            return "";
        }
        if (!a2.toLowerCase().contains("emotionui") && !a2.toLowerCase().contains("magicui")) {
            return "";
        }
        return a2 + "_" + Build.DISPLAY;
    }

    public static String r() {
        String str = Build.DISPLAY;
        return (str == null || !str.toLowerCase().contains("flyme")) ? "" : str;
    }

    public static boolean s() {
        return AppConstants.CHANNEL_OPPO.equalsIgnoreCase(Build.MANUFACTURER) || AppConstants.CHANNEL_OPPO.equalsIgnoreCase(Build.BRAND) || "realme".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean t() {
        return Build.MANUFACTURER.equalsIgnoreCase("XIAOMI") || Build.BRAND.equalsIgnoreCase("XIAOMI") || Build.BRAND.equalsIgnoreCase("REDMI");
    }

    public static boolean u() {
        return "BlackShark".equalsIgnoreCase(Build.MANUFACTURER) || "BlackShark".equalsIgnoreCase(Build.BRAND);
    }

    public static String v() {
        if (!s()) {
            return "";
        }
        return "coloros_" + b("ro.build.version.opporom") + "_" + Build.DISPLAY;
    }

    private static String b(String str) {
        return (String) ZeusTransformUtils.preCheckCast(u.a(str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static boolean w() {
        String str = Build.BRAND;
        if (str == null) {
            return false;
        }
        return str.toLowerCase(Locale.ENGLISH).contains("meizu");
    }

    public static boolean x() {
        return "OnePlus".equalsIgnoreCase(Build.MANUFACTURER) || "OnePlus".equalsIgnoreCase(Build.BRAND);
    }

    public static boolean y() {
        return DeviceUtils.ROM_SAMSUNG.equalsIgnoreCase(Build.BRAND) || DeviceUtils.ROM_SAMSUNG.equalsIgnoreCase(Build.MANUFACTURER);
    }

    private static String H() {
        return Build.MANUFACTURER == null ? "" : Build.MANUFACTURER.trim();
    }

    public static boolean z() {
        String str = Build.FINGERPRINT;
        if (!TextUtils.isEmpty(str)) {
            return str.contains("VIBEUI_V2");
        }
        String b2 = b("ro.build.version.incremental");
        return !TextUtils.isEmpty(b2) && b2.contains("VIBEUI_V2");
    }

    public static boolean A() {
        return H().toUpperCase().contains("NUBIA");
    }

    public static boolean B() {
        return H().toUpperCase().contains("ASUS");
    }

    public static boolean C() {
        return "HUAWEI".equalsIgnoreCase(Build.MANUFACTURER);
    }

    public static boolean D() {
        return ((Boolean) ZeusTransformUtils.preCheckCast(c.get(new Object[0]), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
    }

    public static boolean a(Context context) {
        return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationInfo().targetSdkVersion >= 30;
    }

    public static boolean E() {
        return Build.VERSION.SDK_INT >= 30 || (Build.VERSION.SDK_INT == 29 && Build.VERSION.PREVIEW_SDK_INT > 0);
    }

    public static boolean F() {
        return Build.VERSION.SDK_INT >= 29 || (Build.VERSION.SDK_INT == 28 && Build.VERSION.PREVIEW_SDK_INT > 0);
    }

    public static boolean b(Context context) {
        return ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getApplicationInfo().targetSdkVersion >= 29;
    }
}
