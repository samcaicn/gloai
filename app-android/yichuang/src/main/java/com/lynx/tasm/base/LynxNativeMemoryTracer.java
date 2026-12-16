package com.lynx.tasm.base;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LynxNativeMemoryTracer {
    private static int a = 1;
    private static boolean b = false;
    private static boolean c = false;
    private static int d;

    private static native void nativeStartTracing(int i);

    private static native void nativeStopTracing();

    private static native void nativeWriteRecordsToFile(String str);
}
