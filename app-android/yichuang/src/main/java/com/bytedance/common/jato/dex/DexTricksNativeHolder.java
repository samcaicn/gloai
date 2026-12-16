package com.bytedance.common.jato.dex;

import com.bytedance.common.jato.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class DexTricksNativeHolder {
    private static boolean sInited;

    private static native int dvmVerifyEnableNative();

    private static native int dvmVerifyNoneNative();

    private static native int verifyEnableNative();

    private static native int verifyNoneNative(int i, int i2);

    public static int verifyNone(int i, int i2) {
        if (ensureInited()) {
            return verifyNoneNative(i, i2);
        }
        return -1;
    }

    public static int verifyEnable() {
        if (ensureInited()) {
            return verifyEnableNative();
        }
        return -1;
    }

    public static int dvmVerifyNone() {
        if (ensureInited()) {
            try {
                return dvmVerifyNoneNative();
            } catch (UnsatisfiedLinkError unused) {
            }
        }
        return -1;
    }

    public static int dvmVerifyEnable() {
        if (ensureInited()) {
            try {
                return dvmVerifyEnableNative();
            } catch (UnsatisfiedLinkError unused) {
            }
        }
        return -1;
    }

    private static synchronized boolean ensureInited() {
        boolean z;
        synchronized (DexTricksNativeHolder.class) {
            if (!sInited && d.a()) {
                sInited = true;
            }
            z = sInited;
        }
        return z;
    }
}
