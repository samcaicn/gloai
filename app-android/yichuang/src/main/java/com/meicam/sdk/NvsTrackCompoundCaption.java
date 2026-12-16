package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsTrackCompoundCaption extends NvsCompoundCaption {
    private native long nativeChangeTrackInPoint(long j2, long j3);

    private native long nativeChangeTrackOutPoint(long j2, long j3);

    private native boolean nativeGetTrackClipAffinityEnabled(long j2);

    private native long nativeGetTrackInPoint(long j2);

    private native long nativeGetTrackOutPoint(long j2);

    private native void nativeMoveTrackPosition(long j2, long j3);

    private native void nativeSetTrackClipAffinityEnabled(long j2, boolean z);

    public long changeInPoint(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeTrackInPoint(this.m_internalObject, j2);
    }

    public long changeOutPoint(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeTrackOutPoint(this.m_internalObject, j2);
    }

    public boolean getClipAffinityEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTrackClipAffinityEnabled(this.m_internalObject);
    }

    public long getInPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTrackInPoint(this.m_internalObject);
    }

    public long getOutPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTrackOutPoint(this.m_internalObject);
    }

    public void movePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeMoveTrackPosition(this.m_internalObject, j2);
    }

    public void setClipAffinityEnabled(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTrackClipAffinityEnabled(this.m_internalObject, z);
    }
}
