package com.ss.avframework.utils;

import android.content.Context;
import android.text.TextUtils;
import com.ss.avframework.engine.MediaEngineFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class Monitor {
    private static TEBundle a = new TEBundle();
    private static boolean b = false;
    private static boolean c = false;

    public static native void nativeDisableLogFile(boolean z);

    public static native double nativeGetAppPrecentageOnCPU();

    public static native long nativeGetAppRSSKB();

    public static native long nativeGetAppVSSKB();

    public static native double nativeGetCPUPrecentage();

    public static native double nativeGetSystemPrecentageOnCPU();

    public static native int nativeGetThreadCount();

    public static native double nativeGetUserPrecentageOnCPU();

    public static native boolean nativeInitLogFile(String str, int i);

    public static native boolean nativeIsDisableLogFile();

    public static native void nativeWriteLog(String str, int i, String str2);

    public Monitor() {
        MediaEngineFactory.a();
    }

    public static double a() {
        return nativeGetCPUPrecentage() * 100.0d;
    }

    public static double b() {
        return nativeGetAppPrecentageOnCPU() * 100.0d;
    }

    public static long c() {
        return nativeGetAppVSSKB();
    }

    public static int d() {
        return nativeGetThreadCount();
    }

    public static long e() {
        return nativeGetAppRSSKB();
    }

    public static void a(String str, int i, String str2) {
        nativeWriteLog(str, i, str2);
    }

    public static void a(Context context, int i) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (context2 != null) {
            if (b) {
                nativeInitLogFile("", i);
                return;
            }
            String str = null;
            File externalFilesDir = context2.getExternalFilesDir(null);
            if (externalFilesDir == null) {
                return;
            }
            if (!externalFilesDir.exists()) {
                try {
                    externalFilesDir.createNewFile();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            if (externalFilesDir.exists()) {
                String str2 = externalFilesDir.getAbsolutePath() + "/live_core.bin";
                File file = new File(str2);
                if (file.exists()) {
                    try {
                        file.renameTo(new File(externalFilesDir.getAbsolutePath() + "/live_core.old.bin"));
                    } catch (Throwable unused) {
                    }
                    file = new File(str2);
                }
                if (!file.exists()) {
                    try {
                        file.createNewFile();
                    } catch (IOException unused2) {
                    }
                }
                str = str2;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            b = nativeInitLogFile(str, i);
        }
    }
}
