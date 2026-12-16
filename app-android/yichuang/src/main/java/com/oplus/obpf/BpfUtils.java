package com.oplus.obpf;

import android.util.Slog;
import java.io.IOException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BpfUtils {
    private static final String OPLUS_BPF_JNI = "oplus_bpf_jni";
    private static final String TAG = "OUtils";
    private static boolean sJniLibFound;

    private static native boolean nativeAttachRawTracePointProgram(String str, String str2) throws IOException;

    private static native boolean nativeAttachTpBtfProgram(String str) throws IOException;

    private static native boolean nativeAttachTracePointProgram(String str, String str2, String str3) throws IOException;

    static {
        try {
            System.loadLibrary(OPLUS_BPF_JNI);
            sJniLibFound = true;
        } catch (UnsatisfiedLinkError e) {
            sJniLibFound = false;
            Slog.w(TAG, "jni lib not found");
        }
    }

    public static boolean attachTracePointProgram(String bpfProgPath, String tracePointGroup, String tracePointName) throws IOException {
        if (!sJniLibFound) {
            Slog.w(TAG, "can not attach: " + bpfProgPath + ", jni lib not found");
            return false;
        }
        return nativeAttachTracePointProgram(bpfProgPath, tracePointGroup, tracePointName);
    }

    public static boolean attachTpBtfProgram(String bpfProgPath) throws IOException {
        if (!sJniLibFound) {
            Slog.w(TAG, "can not attach: " + bpfProgPath + ", jni lib not found");
            return false;
        }
        return nativeAttachTpBtfProgram(bpfProgPath);
    }

    public static boolean attachRawTracePointProgram(String bpfProgPath, String tracePointName) throws IOException {
        if (!sJniLibFound) {
            Slog.w(TAG, "can not attach: " + bpfProgPath + ", jni lib not found");
            return false;
        }
        return nativeAttachRawTracePointProgram(bpfProgPath, tracePointName);
    }
}
