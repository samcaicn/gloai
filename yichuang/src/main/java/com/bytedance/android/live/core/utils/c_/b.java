package com.bytedance.android.live.core.utils.c_;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.os.EnvironmentCompat;
import com.bytedance.android.live.core.utils.ar;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: RomUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends e.a.a.a.a_.a {
    private static String d;
    private static String e;
    private static boolean f;

    static {
        f = Build.VERSION.SDK_INT >= 23;
    }

    public static String a() {
        if (d == null) {
            a("");
        }
        return d;
    }

    public static boolean a(String str) {
        String str2 = d;
        if (str2 != null) {
            return str2.equals(str);
        }
        if (!TextUtils.isEmpty(b("ro.miui.ui.version.name"))) {
            e = b("ro.miui.ui.version.name");
            d = "MIUI";
        } else if (!TextUtils.isEmpty(b("ro.build.version.emui"))) {
            e = b("ro.build.version.emui");
            d = "EMUI";
        } else if (!TextUtils.isEmpty(b("ro.build.version.opporom"))) {
            e = b("ro.build.version.opporom");
            d = "OPPO";
        } else if (!TextUtils.isEmpty(b("ro.vivo.os.version"))) {
            e = b("ro.vivo.os.version");
            d = "VIVO";
        } else if (!TextUtils.isEmpty(b("ro.smartisan.version"))) {
            e = b("ro.smartisan.version");
            d = "SMARTISAN";
        } else {
            String str3 = Build.DISPLAY;
            e = str3;
            if (str3.toUpperCase().contains("FLYME")) {
                d = "FLYME";
            } else {
                e = EnvironmentCompat.MEDIA_UNKNOWN;
                d = Build.MANUFACTURER.toUpperCase();
            }
        }
        return d.equals(str);
    }

    public static String b(String str) {
        return ar.a(str);
    }

    private static String c(String str) {
        return (String) ZeusTransformUtils.preCheckCast(JavaCalls.callStaticMethod("android.os.SystemProperties", "get", new Object[]{str, ""}), String.class, "com.byted.broadcast.lite");
    }

    public static boolean b() {
        return f;
    }

    public static boolean a(Context context) {
        return (ZeusTransformUtils.getResources((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite").getConfiguration().screenLayout & 15) >= 3;
    }

    public static int c() {
        try {
            if (d()) {
                return Integer.parseInt(c("ro.miui.ui.version.name").trim().substring(1));
            }
            return -1;
        } catch (Exception unused) {
            return -1;
        }
    }
}
