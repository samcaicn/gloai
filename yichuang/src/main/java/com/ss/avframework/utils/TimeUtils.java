package com.ss.avframework.utils;

import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.ttm.player.C;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class TimeUtils {
    private static native long nativeNanoTime();

    private static native long nativeTimeUTCMicros();

    static {
        MediaEngineFactory.a();
    }

    public static long a() {
        return nativeNanoTime();
    }

    public static long b() {
        return nativeNanoTime() / C.MICROS_PER_SECOND;
    }
}
