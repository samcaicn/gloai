package android.ss.com.vboost;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
class CapabilityNativeInf {
    private static native boolean nativeIsSupportCapability(CapabilityType capabilityType);

    private static native void nativeLoadMethod();

    private static native void nativeRegisterApplication(Context context);

    private static native void nativeRequestVibrateCapability(int i, float f, float f2, float f3, String str);

    CapabilityNativeInf() {
    }

    static {
        try {
            System.loadLibrary("vboost");
        } catch (UnsatisfiedLinkError e) {
            e.printStackTrace();
        }
    }
}
