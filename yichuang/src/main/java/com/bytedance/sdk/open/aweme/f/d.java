package com.bytedance.sdk.open.aweme.f;

import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.open.aweme.core.OpenLogService;
import com.bytedance.sdk.open.aweme.core.OpenServiceManager;
import com.bytedance.sdk.open.aweme.core.impl.SystemOpenLogServiceImpl;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    public static boolean a = false;
    private static Boolean b;

    private static String a(String str) {
        if (str == null) {
            return "TAG_PREFIX";
        }
        if (str.startsWith("DYOpen_")) {
            return str;
        }
        return "DYOpen_" + str;
    }

    private static String a(Object[] objArr) {
        String str;
        StringBuilder sb = new StringBuilder();
        for (Object obj : objArr) {
            sb.append(' ');
            if (obj == null) {
                str = "null";
            } else if (ZeusTransformUtils.instanceOf(obj, Throwable.class)) {
                str = Log.getStackTraceString((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            } else {
                sb.append(obj);
            }
            sb.append(str);
        }
        return sb.toString();
    }

    public static void a(String str, String str2) {
        if (a && a()) {
            b().d(a(str), str2);
        }
    }

    public static void a(String str, Object... objArr) {
        if (a) {
            b().d(a(str), a(objArr));
        }
    }

    private static boolean a() {
        if (b == null) {
            b = Boolean.valueOf(g.a());
        }
        return b.booleanValue();
    }

    private static OpenLogService b() {
        OpenLogService openLogService = (OpenLogService) ZeusTransformUtils.preCheckCast(OpenServiceManager.getInst().getService(OpenLogService.class), OpenLogService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (openLogService != null) {
            return openLogService;
        }
        SystemOpenLogServiceImpl systemOpenLogServiceImpl = new SystemOpenLogServiceImpl();
        OpenServiceManager.getInst().registerService(OpenLogService.class, systemOpenLogServiceImpl);
        return systemOpenLogServiceImpl;
    }

    public static void b(String str, String str2) {
        if (a()) {
            b().i(a(str), str2);
        }
    }

    public static void b(String str, Object... objArr) {
        b().i(a(str), a(objArr));
    }

    public static void c(String str, Object... objArr) {
        b().w(a(str), a(objArr));
    }

    public static void d(String str, Object... objArr) {
        b().e(a(str), a(objArr));
    }
}
