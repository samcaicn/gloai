package com.bytedance.common.jato.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;

/* compiled from: DeviceInfoUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b {
    private static int a = -1;
    private static int b = -1;
    private static final String c = System.getProperty("java.vm.version", "");
    private static volatile Boolean d;

    public static synchronized boolean a() {
        synchronized (b.class) {
            int i = a;
            if (i != -1) {
                return i > 0;
            }
            if (new File("/system/lib/arm/nb/libc.so").exists()) {
                a = 1;
            } else {
                a = 0;
            }
            return a > 0;
        }
    }

    public static synchronized boolean b() {
        synchronized (b.class) {
            int i = b;
            if (i != -1) {
                return i > 0;
            }
            try {
                if (a("ro.kernel.qemu").equals("1")) {
                    b = 1;
                } else {
                    b = 0;
                }
            } catch (Throwable unused) {
                b = 0;
            }
            return b > 0;
        }
    }

    public static synchronized String a(String str) throws Exception {
        String str2;
        synchronized (b.class) {
            Class forName = ZeusTransformUtils.forName("android.os.SystemProperties", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            str2 = (String) ZeusTransformUtils.preCheckCast(forName.getDeclaredMethod("get", String.class).invoke(forName, str), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return str2;
    }

    public static boolean c() {
        try {
            String str = c;
            if (str == null || str.length() < 1) {
                return true;
            }
            return Integer.parseInt(String.valueOf(str.charAt(0))) >= 2;
        } catch (Exception unused) {
            return true;
        }
    }

    public static boolean d() {
        if (d != null) {
            return d.booleanValue();
        }
        int i = 11;
        String[] strArr = {"/data/local/su", "/data/local/bin/su", "/data/local/xbin/su", "/system/xbin/su", "/system/bin/su", "/system/bin/.ext/su", "/system/bin/failsafe/su", "/system/sd/xbin/su", "/system/usr/we-need-root/su", "/sbin/su", "/su/bin/su"};
        for (int i2 = 0; i2 < i; i2++) {
            if (new File(strArr[i2]).exists()) {
                Boolean bool = true;
                d = bool;
                return bool.booleanValue();
            }
            continue;
        }
        Boolean bool2 = false;
        d = bool2;
        return bool2.booleanValue();
    }
}
