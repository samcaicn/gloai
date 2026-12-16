package com.LanSongSDK.box.decoder;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class LSONativeGifDecoder {
    public static native void cancelFrame(long j2);

    public static native void decodeFrame1(long j2, int i2, String str);

    public static native void decodeFrame2(long j2, String str);

    public static native void free(long j2);

    public static native int getDuration(long j2);

    public static native int getHeight(long j2);

    public static native int getNumberOfFrames(long j2);

    public static native int getWidth(long j2);

    public static native boolean glReadFrame(long j2, int i2, boolean z, String str);

    public static native void initTexImageDescriptor(long j2);

    public static native long openFile(String str);

    public static native void releaseFrame(int i2, String str);
}
