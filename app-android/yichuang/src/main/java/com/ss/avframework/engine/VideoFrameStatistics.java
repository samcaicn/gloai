package com.ss.avframework.engine;

import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.utils.JNINamespace;

@JNINamespace("jni")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class VideoFrameStatistics {
    private static native boolean nativeGetStaticsReport(StaticsReport staticsReport);

    private static native boolean nativeReset();

    public static void a() {
        nativeReset();
    }

    public boolean a(StaticsReport staticsReport) {
        return nativeGetStaticsReport(staticsReport);
    }
}
