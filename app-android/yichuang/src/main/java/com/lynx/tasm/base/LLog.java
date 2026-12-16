package com.lynx.tasm.base;

import android.os.Build;
import android.util.Log;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.lynx.tasm.LynxEnv;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LLog {
    private static int a = -1;
    private static int[] e;
    private static ConcurrentHashMap<Integer, d> b = new ConcurrentHashMap<>();
    private static Integer c = 0;
    private static int d = 6;
    private static long f = 0;

    public static void a(RuntimeException runtimeException) {
    }

    public static void a(boolean z) {
    }

    private static native void nativeInitALogNative(long j, boolean z);

    private static native void nativeSetHasLoggingDelegate(boolean z);

    private static native void nativeSetNativeMinLogLevel(int i);

    public static void a(int i) {
        if (LynxEnv.e().u()) {
            try {
                d();
                nativeSetNativeMinLogLevel(e[i]);
                if (d != i) {
                    d = i;
                }
            } catch (ArrayIndexOutOfBoundsException e2) {
                Log.e("lynx", "Please check index, " + e2.getMessage());
                d = 6;
                nativeSetNativeMinLogLevel(e[6]);
            }
        }
    }

    public static void a() {
        a(b());
    }

    public static int b() {
        d dVar = (d) ZeusTransformUtils.preCheckCast(b.get(Integer.valueOf(a)), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (dVar != null) {
            return dVar.b();
        }
        return 4;
    }

    public static void a(String str, String str2) {
        a(2, str, str2);
    }

    public static void b(String str, String str2) {
        a(3, str, str2);
    }

    public static void c(String str, String str2) {
        a(4, str, str2);
    }

    public static void d(String str, String str2) {
        a(5, str, str2);
    }

    public static void e(String str, String str2) {
        a(6, str, str2);
    }

    public static void f(String str, String str2) {
        a(8, str, str2);
    }

    public static void a(int i, String str, String str2) {
        a(i, str, str2, e.JAVA, null, 0);
    }

    public static void a(int i, String str, String str2, e eVar, Long l, int i2) {
        String substring;
        Iterator<d> it = b.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) ZeusTransformUtils.preCheckCast(it.next(), d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(dVar, c.class)) {
                if (((c) ZeusTransformUtils.preCheckCast(dVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(i, eVar, l)) {
                    if (!((c) ZeusTransformUtils.preCheckCast(dVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a()) {
                        substring = str2.substring(i2);
                    }
                    substring = str2;
                }
            } else if (dVar.a(eVar, i)) {
                substring = str2;
            }
            if (i == 2) {
                dVar.a(str, substring);
            } else if (i == 3) {
                dVar.b(str, substring);
            } else if (i == 4) {
                dVar.c(str, substring);
            } else if (i == 5) {
                dVar.d(str, substring);
            } else if (i == 6) {
                dVar.e(str, substring);
            } else if (i == 8) {
                dVar.f(str, substring);
            }
        }
    }

    private static void d() {
        if (e == null) {
            e = r0;
            int[] iArr = {0, 0, -1, 0, 0, 1, 2, 3, 5};
        }
    }

    public static void c() {
        a((RuntimeException) null);
    }

    public static void a(long j) {
        boolean z = Build.VERSION.SDK_INT > 24;
        f = j;
        nativeInitALogNative(j, z);
    }

    private static void log(int i, String str, String str2, int i2, long j, int i3) {
        try {
            e eVar = i2 == 1 ? e.JS : e.Native;
            if (i == 7) {
                return;
            }
            a(i, str, str2, eVar, Long.valueOf(j), i3);
        } catch (Throwable th) {
            Log.e("lynx", "" + th.getMessage());
        }
    }

    private static void logByte(int i, String str, byte[] bArr, int i2, long j, int i3) {
        log(i, str, new String(bArr), i2, j, i3);
    }

    private static long getALogPtr() {
        return f;
    }

    private static boolean sdkAboveAndroidN() {
        return Build.VERSION.SDK_INT > 24;
    }

    private static boolean initALogLazy() {
        long a2 = a.a();
        if (a2 == 0) {
            return false;
        }
        a(a2);
        return true;
    }
}
