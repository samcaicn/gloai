package com.meicam.sdk;

import android.graphics.PointF;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsTrackVideoFx extends NvsFx {
    public static final int TRACK_VIDEOFX_TYPE_BUILTIN = 0;
    public static final int TRACK_VIDEOFX_TYPE_CUSTOM = 2;
    public static final int TRACK_VIDEOFX_TYPE_PACKAGE = 1;

    private native long nativeChangeInPoint(long j2, long j3);

    private native long nativeChangeOutPoint(long j2, long j3);

    private native String nativeGetBuiltinTrackVideoFxName(long j2);

    private native long nativeGetInPoint(long j2);

    private native long nativeGetOutPoint(long j2);

    private native String nativeGetTrackVideoFxPackageId(long j2);

    private native int nativeGetTrackVideoFxType(long j2);

    private native float nativeGetZValue(long j2);

    private native PointF nativeMapPointFromCanonicalToParticleSystem(long j2, PointF pointF);

    private native void nativeMovePosition(long j2, long j3);

    private native void nativeSetZValue(long j2, float f2);

    public long changeInPoint(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeInPoint(this.m_internalObject, j2);
    }

    public long changeOutPoint(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeOutPoint(this.m_internalObject, j2);
    }

    public String getBuiltinTrackVideoFxName() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBuiltinTrackVideoFxName(this.m_internalObject);
    }

    public long getInPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetInPoint(this.m_internalObject);
    }

    public long getOutPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutPoint(this.m_internalObject);
    }

    public String getTrackVideoFxPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTrackVideoFxPackageId(this.m_internalObject);
    }

    public int getTrackVideoFxType() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTrackVideoFxType(this.m_internalObject);
    }

    public float getZValue() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetZValue(this.m_internalObject);
    }

    public PointF mapPointFromCanonicalToParticleSystem(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        return nativeMapPointFromCanonicalToParticleSystem(this.m_internalObject, pointF);
    }

    public void movePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeMovePosition(this.m_internalObject, j2);
    }

    public void setZValue(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetZValue(this.m_internalObject, f2);
    }
}
