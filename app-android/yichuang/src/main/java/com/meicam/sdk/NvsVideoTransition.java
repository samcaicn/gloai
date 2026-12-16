package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsVideoTransition extends NvsFx {
    public static final int VIDEO_TRANSITION_DURATION_MATCH_MODE_NONE = 0;
    public static final int VIDEO_TRANSITION_DURATION_MATCH_MODE_STRETCH = 1;
    public static final int VIDEO_TRANSITION_TYPE_BUILTIN = 0;
    public static final int VIDEO_TRANSITION_TYPE_CUSTOM = 2;
    public static final int VIDEO_TRANSITION_TYPE_PACKAGE = 1;

    private native void nativeEnableTimelineTransition(long j2, boolean z);

    private native String nativeGetBuiltinVideoTransitionName(long j2);

    private native long nativeGetVideoTransitionDuration(long j2);

    private native int nativeGetVideoTransitionDurationMatchMode(long j2);

    private native float nativeGetVideoTransitionDurationScaleFactor(long j2);

    private native String nativeGetVideoTransitionPackageId(long j2);

    private native int nativeGetVideoTransitionType(long j2);

    private native boolean nativeIsTimelineTransitionEnabled(long j2);

    private native void nativeSetVideoTransitionDuration(long j2, long j3, int i2);

    private native void nativeSetVideoTransitionDurationScaleFactor(long j2, float f2);

    public void enableTimelineTransition(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeEnableTimelineTransition(this.m_internalObject, z);
    }

    public String getBuiltinVideoTransitionName() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBuiltinVideoTransitionName(this.m_internalObject);
    }

    public long getVideoTransitionDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoTransitionDuration(this.m_internalObject);
    }

    public int getVideoTransitionDurationMatchMode() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoTransitionDurationMatchMode(this.m_internalObject);
    }

    public float getVideoTransitionDurationScaleFactor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoTransitionDurationScaleFactor(this.m_internalObject);
    }

    public String getVideoTransitionPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoTransitionPackageId(this.m_internalObject);
    }

    public int getVideoTransitionType() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoTransitionType(this.m_internalObject);
    }

    public boolean isTimelineTransitionEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsTimelineTransitionEnabled(this.m_internalObject);
    }

    public void setVideoTransitionDuration(long j2, int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetVideoTransitionDuration(this.m_internalObject, j2, i2);
    }

    public void setVideoTransitionDurationScaleFactor(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetVideoTransitionDurationScaleFactor(this.m_internalObject, f2);
    }
}
