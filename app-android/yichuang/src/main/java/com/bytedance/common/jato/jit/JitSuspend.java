package com.bytedance.common.jato.jit;

import android.os.Looper;
import android.util.Log;
import com.bytedance.common.jato.d;
import java.io.File;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JitSuspend {
    private static volatile boolean a = false;

    public static native long getJitDumpNativeMethod();

    private static native void nativeBegin();

    private static native void nativeEnableJitDump(int i);

    private static native void nativeEnd();

    private static native boolean nativeInit();

    public static synchronized void a() {
        synchronized (JitSuspend.class) {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                if (!d.a()) {
                    return;
                }
                if (a) {
                } else {
                    a = nativeInit();
                }
            } else {
                Log.e("jato", "jit need invoked in worker thread");
            }
        }
    }

    public static synchronized void b() {
        synchronized (JitSuspend.class) {
            if (a && !d()) {
                nativeBegin();
            }
        }
    }

    public static synchronized void c() {
        synchronized (JitSuspend.class) {
            if (a && !d()) {
                nativeEnd();
            }
        }
    }

    public static synchronized void a(int i) {
        synchronized (JitSuspend.class) {
            if (a && !d()) {
                nativeEnableJitDump(i);
            }
        }
    }

    private static boolean d() {
        return new File("/data/local/tmp/disable-scoped-jit").exists();
    }
}
