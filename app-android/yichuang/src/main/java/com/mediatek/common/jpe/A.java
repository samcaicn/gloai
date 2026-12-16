package com.mediatek.common.jpe;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public class A {
    public static boolean b = false;

    public native int aa();

    static {
        System.loadLibrary("nativecheck-jni");
    }

    public void A() throws JpeException {
        if (!b) {
            b = true;
        }
        if (aa() != 0) {
            throw new JpeException("Class Not Found");
        }
    }
}
