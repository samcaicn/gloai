package com.bytedance.bdinstall;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: DrLog.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class q {
    public static boolean a = false;
    public static final int b = com.bytedance.bdinstall.l_.j.b();
    private static ad c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(ad adVar) {
        c = (ad) ZeusTransformUtils.wrapperContextForParams(adVar, ad.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void a(String str) {
        ad adVar = c;
        if (adVar != null) {
            adVar.d(str, null);
        }
    }

    public static void a(String str, Throwable th) {
        ad adVar = c;
        if (adVar != null) {
            adVar.w(str, th);
        }
    }

    public static void b(String str, Throwable th) {
        ad adVar = c;
        if (adVar != null) {
            adVar.e(str, th);
        }
    }

    public static void c(String str, Throwable th) {
        ad adVar = c;
        if (adVar != null) {
            adVar.i(str, th);
        }
    }

    public static void a(Throwable th) {
        ad adVar = c;
        if (adVar != null) {
            adVar.e("U SHALL NOT PASS!", th);
        }
    }

    public static boolean a() {
        return a;
    }

    public static void b(String str) {
        ad adVar = c;
        if (adVar != null) {
            adVar.v(str, null);
        }
    }

    public static void c(String str) {
        ad adVar = c;
        if (adVar != null) {
            adVar.e(str, null);
        }
    }
}
