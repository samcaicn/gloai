package com.LanSongSDK.box.decoder;

import android.content.Context;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class LSONativeShaderLib {
    static {
        System.loadLibrary("VisionSDKPixel");
    }

    public static boolean a(float f2, float f3, float f4, float f5) {
        return layers1(f2, f3, f4, f5) == 0;
    }

    public static int b(int i2) {
        return cph1(i2);
    }

    public static void c() {
        layers2();
    }

    public static native int cen1(int i2);

    public static native int cen10(int i2);

    public static native int cen11(int i2);

    public static native int cen12(int i2);

    public static native int cen13(int i2);

    public static native int cen14(int i2);

    public static native int cen15(int i2);

    public static native int cen16(int i2);

    public static native int cen2(int i2);

    public static native int cen3(int i2);

    public static native int cen4(int i2);

    public static native int cen5(int i2);

    public static native int cen6(int i2);

    public static native int cen7(int i2);

    public static native int cen8(int i2);

    public static native int cen9(int i2);

    public static native long convRgbaToRelease(long j2);

    public static native long convRgbaToYuv(long j2, byte[] bArr, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, byte[] bArr2);

    public static native int cph1(int i2);

    public static void d(int i2, int i3, int i4, int i5, int i6, int i7) {
        gxo5(i2, i3, i4, i5, i6, i7);
    }

    public static native int drawEdgeScale(long j2, int i2, int i3, int i4);

    public static void e() {
    }

    public static void f(int i2, byte[] bArr) {
        slice2r1(i2, bArr);
    }

    public static void g() {
    }

    public static native long gaoReadPixel(long j2, int i2, int i3, byte[] bArr, int i4, int i5);

    public static native long gaoReadPixelRelease(long j2);

    public static native int getAlphaHandler(int i2);

    public static native int getBlueHandler(int i2);

    public static native int getGreenHandler(int i2);

    public static native int getPMatrix(int i2);

    public static native int getPosition(int i2);

    public static native int getRedHandler(int i2);

    public static native int getTMatrix(int i2);

    public static native int getTexCoord(int i2);

    public static native void gio1(int i2, int i3, int i4, int i5);

    public static native void gio2(int i2);

    public static native void gio3();

    public static native void gxo1();

    public static native void gxo2(int i2, int i3);

    public static native void gxo5(int i2, int i3, int i4, int i5, int i6, int i7);

    public static void h(int i2, int i3) {
        layers3(i2, i3);
    }

    public static native int imageSPad1(int i2, int i3, int i4, int i5);

    public static native int imageSPad2(int i2, int i3, int i4, int i5);

    public static native int imageSPad4();

    public static native long initEdgeScaleOnGPU();

    public static native void initSDKV2(Context context, byte[] bArr, int i2, String str, String str2, String str3);

    public static native boolean isAiMattingAuth();

    public static native boolean isGreenMattingAuth();

    public static native boolean isLayerRenderAuth();

    public static native boolean isLowGPU();

    public static native int layers1(float f2, float f3, float f4, float f5);

    public static native int layers12(float f2, float f3, float f4, float f5);

    public static native void layers2();

    public static native void layers3(int i2, int i3);

    public static native int load232So(boolean z);

    public static native int load430So();

    public static native void releaseEdgeScale(long j2);

    public static native void releaseProgramHandler(int i2);

    public static native void setEdgeScaleValue(long j2, float f2);

    public static native boolean setGpuInfo(String str);

    public static native void setModelPathAI(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9);

    public static native void setNativeLog(String str);

    public static native void setSaveLogString(int i2, String str);

    public static native void slice2r1(int i2, byte[] bArr);

    public static native int t4draw(long j2, int i2);

    public static native long t4initOnGPU(int i2, int i3, int i4, int i5);

    public static native void t4releaseOnGPU(long j2);

    public static native void t4setAlphaPercent(long j2, float f2);

    public static native void t4setMirrorXY(long j2, boolean z, boolean z2);

    public static native void t4setPosition(long j2, float f2, float f3);

    public static native void t4setRotate(long j2, float f2);

    public static native void t4setScaleValue(long j2, float f2, float f3);

    public static native int textureAiGetHeight();

    public static native int textureAiGetWidth();

    public static native int textureAiMattingData(byte[] bArr, byte[] bArr2);

    public static native int textureAiRelease();

    public static native int textureMattingInit(int i2);

    public static native int vf1();
}
