package com.lynx.tasm.base;

import android.os.Trace;
import com.lynx.tasm.LynxEnv;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class TraceEvent {
    private static native void nativeBeginSection(long j, String str);

    private static native boolean nativeCategoryEnabled(long j);

    private static native void nativeEndSection(long j, String str);

    private static native void nativeFlush();

    private static native void nativeInstant(long j, String str, long j2, String str2);

    private static native boolean nativeRegisterTraceBackend(long j);

    public static void a(String str) {
        a(0L, str);
    }

    public static void b(String str) {
        b(0L, str);
    }

    public static void a(long j, String str) {
        if (a()) {
            if (!com.lynx.a.f.booleanValue()) {
                nativeBeginSection(j, str);
            } else {
                Trace.beginSection(str);
            }
        }
    }

    public static void b(long j, String str) {
        if (a()) {
            if (!com.lynx.a.f.booleanValue()) {
                nativeEndSection(j, str);
            } else {
                Trace.endSection();
            }
        }
    }

    public static void a(long j, String str, String str2) {
        a(j, str, System.nanoTime() / 1000, str2);
    }

    public static void a(long j, String str, long j2, String str2) {
        if (a()) {
            if (!com.lynx.a.f.booleanValue()) {
                nativeInstant(j, str, j2, str2);
            } else {
                Trace.beginSection(str);
                Trace.endSection();
            }
        }
    }

    public static boolean a(long j) {
        if (j != 0) {
            return nativeRegisterTraceBackend(j);
        }
        return false;
    }

    public static boolean a() {
        return com.lynx.a.e.booleanValue() || LynxEnv.e().p();
    }

    public static void b() {
        nativeFlush();
    }
}
