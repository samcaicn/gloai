package com.bytedance.bdinstall.f;

import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AliYunUUIDHandler.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static volatile a a;
    private String b;

    private a() {
        if (e()) {
            String c = c();
            this.b = c;
            if (TextUtils.isEmpty(c)) {
                this.b = d();
            }
        }
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public String b() {
        return this.b;
    }

    private static String c() {
        return a("ro.aliyun.clouduuid", "false");
    }

    private static String d() {
        return a("ro.sys.aliyun.clouduuid", "false");
    }

    private static String a(String str, String str2) {
        try {
            return (String) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.forName("android.os.SystemProperties", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getMethod("get", String.class, String.class).invoke(null, str, str2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception unused) {
            return str2;
        }
    }

    private static boolean e() {
        try {
            if (System.getProperty("java.vm.name") == null || !System.getProperty("java.vm.name").toLowerCase().contains("lemur")) {
                return System.getProperty("ro.yunos.version") != null;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
