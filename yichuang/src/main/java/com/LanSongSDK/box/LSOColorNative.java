package com.LanSongSDK.box;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class LSOColorNative {
    static {
        System.loadLibrary("VisionSDKPixel");
    }

    public static int a() {
        return greenMattingLevelDefault();
    }

    public static native int greenMattingLevelDefault();

    public static native int mattingOneFrame(long j2, int i2, int i3, int i4);

    public static native void releaseModelOnGPU(long j2);

    public static native void setBlueMinThreshold(long j2, float f2);

    public static native void setEdgeClipEnable(long j2, boolean z);

    public static native void setForceMattingAreaTexId(long j2, int i2);

    public static native void setGreenMattingType(long j2, int i2);

    public static native void setGreenMaxThreshold(long j2, float f2);

    public static native void setGreenMinThreshold(long j2, float f2);

    public static native void setHoldAreaTexId(long j2, int i2);

    public static native void setMattingHoldRectPercent(long j2, float f2, float f3, float f4, float f5);

    public static native void setMattingLevel(long j2, int i2);

    public static native void setParam(long j2, int i2, float f2);

    public static native void setRedMinThreshold(long j2, float f2);

    public static native long setupModel();

    public static native void setupModel2(long j2);
}
