package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsPaintingEffectContext {
    public static final int STROKE_ANALOG_TYPE_COS = 3;
    public static final int STROKE_ANALOG_TYPE_INVERT_COS = 4;
    public static final int STROKE_ANALOG_TYPE_INVERT_SIN = 1;
    public static final int STROKE_ANALOG_TYPE_POSITIVE_COS = 5;
    public static final int STROKE_ANALOG_TYPE_POSITIVE_SIN = 2;
    public static final int STROKE_ANALOG_TYPE_SIN = 0;
    public static final int STROKE_BLEND_MODE_NONE = -1;
    public static final int STROKE_BLEND_MODE_NORMAL = 0;
    public static final int STROKE_CAP_STYLE_FLAT = 0;
    public static final int STROKE_CAP_STYLE_ITALIC = 3;
    public static final int STROKE_CAP_STYLE_ROUND = 2;
    public static final int STROKE_CAP_STYLE_SQUARE = 1;
    public static final int STROKE_FILL_MODE_GRADIENT = 0;
    public static final int STROKE_FILL_MODE_TEXTURE = 1;
    public static final int STROKE_JOINT_STYLE_BEVEL = 0;
    public static final int STROKE_JOINT_STYLE_MITER = 1;
    public static final int STROKE_JOINT_STYLE_ROUND = 2;
    public static final int STROKE_TEXTURE_WARP_CLAMP = 0;
    public static final int STROKE_TEXTURE_WARP_MIRRORED_REPEAT = 2;
    public static final int STROKE_TEXTURE_WARP_REPEAT = 1;
    private long m_contextInterface;

    private native void nativeAddStroke(long j2, float[] fArr);

    private native void nativeAppendStroke(long j2, float[] fArr);

    private native void nativeCleanup(long j2);

    private native void nativeRemoveAllStroke(long j2);

    private native void nativeRemoveLastStroke(long j2);

    private native void nativeResetCanvas(long j2, NvsPaintingCanvas nvsPaintingCanvas);

    private native void nativeSetStrokeAnalogAmplitude(long j2, float f2);

    private native void nativeSetStrokeAnalogPeriod(long j2, float f2);

    private native void nativeSetStrokeAnalogType(long j2, int i2);

    private native void nativeSetStrokeAnimated(long j2, boolean z);

    private native void nativeSetStrokeAnimationSpeed(long j2, float f2);

    private native void nativeSetStrokeBlendMode(long j2, int i2);

    private native void nativeSetStrokeCapStyle(long j2, int i2);

    private native void nativeSetStrokeFillMode(long j2, int i2);

    private native void nativeSetStrokeGradient(long j2, NvsColor nvsColor);

    private native void nativeSetStrokeJointStyle(long j2, int i2);

    private native void nativeSetStrokeTextureFilePath(long j2, String str);

    private native void nativeSetStrokeTextureRepeatTimes(long j2, int i2, int i3);

    private native void nativeSetStrokeTextureWarpType(long j2, int i2);

    private native void nativeSetStrokeWidth(long j2, float f2);

    public void AddStroke(float[] fArr) {
        NvsUtils.checkFunctionInMainThread();
        nativeAddStroke(this.m_contextInterface, fArr);
    }

    public void AppendStroke(float[] fArr) {
        NvsUtils.checkFunctionInMainThread();
        nativeAppendStroke(this.m_contextInterface, fArr);
    }

    public void RemoveAllStroke() {
        NvsUtils.checkFunctionInMainThread();
        nativeRemoveAllStroke(this.m_contextInterface);
    }

    public void RemoveLastStroke() {
        NvsUtils.checkFunctionInMainThread();
        nativeRemoveLastStroke(this.m_contextInterface);
    }

    public void ResetCanvas(NvsPaintingCanvas nvsPaintingCanvas) {
        NvsUtils.checkFunctionInMainThread();
        nativeResetCanvas(this.m_contextInterface, nvsPaintingCanvas);
    }

    public void SetBlendMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeBlendMode(this.m_contextInterface, i2);
    }

    public void SetStrokeAnalogAmplitude(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeAnalogAmplitude(this.m_contextInterface, f2);
    }

    public void SetStrokeAnalogPeriod(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeAnalogPeriod(this.m_contextInterface, f2);
    }

    public void SetStrokeAnalogType(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeAnalogType(this.m_contextInterface, i2);
    }

    public void SetStrokeAnimated(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeAnimated(this.m_contextInterface, z);
    }

    public void SetStrokeAnimationSpeed(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeAnimationSpeed(this.m_contextInterface, f2);
    }

    public void SetStrokeCapStyle(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeCapStyle(this.m_contextInterface, i2);
    }

    public void SetStrokeFillMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeFillMode(this.m_contextInterface, i2);
    }

    public void SetStrokeGradient(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeGradient(this.m_contextInterface, nvsColor);
    }

    public void SetStrokeJointStyle(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeJointStyle(this.m_contextInterface, i2);
    }

    public void SetStrokeTextureFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeTextureFilePath(this.m_contextInterface, str);
    }

    public void SetStrokeTextureRepeatTimes(int i2, int i3) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeTextureRepeatTimes(this.m_contextInterface, i2, i3);
    }

    public void SetStrokeTextureWarpType(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeTextureWarpType(this.m_contextInterface, i2);
    }

    public void SetStrokeWidth(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrokeWidth(this.m_contextInterface, f2);
    }

    public void finalize() {
        long j2 = this.m_contextInterface;
        if (j2 != 0) {
            nativeCleanup(j2);
            this.m_contextInterface = 0L;
        }
        super.finalize();
    }

    public void setContextInterface(long j2) {
        this.m_contextInterface = j2;
    }
}
