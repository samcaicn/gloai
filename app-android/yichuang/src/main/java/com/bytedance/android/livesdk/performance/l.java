package com.bytedance.android.livesdk.performance;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.constant.MagicNumber;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.Logger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

/* compiled from: RomUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class l {
    private static String a = null;
    private static String b = null;
    private static int c = -1;

    public static boolean a() {
        if (c() == null || !c().toLowerCase(Locale.getDefault()).equals(AppConstants.CHANNEL_OPPO)) {
            return a(DeviceUtils.ROM_OPPO);
        }
        return true;
    }

    public static boolean b() {
        int i = c;
        if (i != -1) {
            return i == 1;
        }
        String str = Build.HARDWARE;
        int i2 = (TextUtils.isEmpty(str) && (str.toLowerCase(Locale.getDefault()).contains("hi") || str.toLowerCase(Locale.getDefault()).contains("kirin"))) ? 1 : 0;
        c = i2;
        return i2 == 1;
    }

    public static boolean a(String str) {
        String str2 = a;
        if (str2 != null) {
            return str2.equals(str);
        }
        if (!TextUtils.isEmpty(b("ro.miui.ui.version.name"))) {
            b = b("ro.miui.ui.version.name");
            a = DeviceUtils.ROM_MIUI;
        } else if (!TextUtils.isEmpty(b("ro.build.version.emui"))) {
            b = b("ro.build.version.emui");
            a = DeviceUtils.ROM_EMUI;
        } else if (!TextUtils.isEmpty(b("ro.build.version.opporom"))) {
            b = b("ro.build.version.opporom");
            a = DeviceUtils.ROM_OPPO;
        } else if (!TextUtils.isEmpty(b("ro.vivo.os.version"))) {
            b = b("ro.vivo.os.version");
            a = DeviceUtils.ROM_VIVO;
        } else if (!TextUtils.isEmpty(b("ro.smartisan.version"))) {
            b = b("ro.smartisan.version");
            a = DeviceUtils.ROM_SMARTISAN;
        } else {
            String str3 = Build.DISPLAY;
            b = str3;
            if (str3.toUpperCase(Locale.getDefault()).contains(DeviceUtils.ROM_FLYME)) {
                a = DeviceUtils.ROM_FLYME;
            } else {
                b = MagicNumber.UNKNOWN;
                a = Build.MANUFACTURER.toUpperCase(Locale.getDefault());
            }
        }
        return a.equals(str);
    }

    public static String c() {
        return Build.MANUFACTURER;
    }

    public static String b(String str) {
        String str2;
        String str3 = "";
        try {
            Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            str2 = (String) ZeusTransformUtils.preCheckCast(forName.getDeclaredMethod("get", String.class).invoke(forName, str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e) {
            e = e;
        }
        try {
            Logger.d("RomUtils", "key is:" + str + " prop is: " + str2);
            return str2;
        } catch (Exception e2) {
            e = e2;
            str3 = str2;
            Logger.e("RomUtils", "read the content of build.prop exception.", e);
            return str3;
        }
    }
}
