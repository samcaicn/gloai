package com.oplus.dft;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Postman {
    public static native int nativedftPrintlnNative(int i, int i2, String str, String str2);

    public static native void nativeflushDftHeap(int i);

    public static native void nativefreeDftHeap(int i);

    public static native void nativeinitDftHeap(int i, long j);

    static {
        System.loadLibrary("postman_jni");
    }

    public static void initDftHeap(int fieldId, long size) {
        nativeinitDftHeap(fieldId, size);
    }

    public static void freeDftHeap(int fieldId) {
        nativefreeDftHeap(fieldId);
    }

    public static void flushDftHeap(int fieldId) {
        nativeflushDftHeap(fieldId);
    }

    public static int dftPrintlnNative(int fieldId, int prio, String tag, String msg) {
        return nativedftPrintlnNative(fieldId, prio, tag, msg);
    }
}
