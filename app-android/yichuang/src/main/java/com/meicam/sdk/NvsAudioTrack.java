package com.meicam.sdk;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsAudioTrack extends NvsTrack {
    private native NvsAudioClip nativeAddClip(long j2, String str, long j3);

    private native NvsAudioClip nativeAddClip(long j2, String str, long j3, long j4, long j5);

    private native NvsAudioClip nativeAddTimelineClip(long j2, NvsTimeline nvsTimeline, long j3);

    private native NvsAudioClip nativeAddTimelineClip(long j2, NvsTimeline nvsTimeline, long j3, long j4, long j5);

    private native NvsAudioClip nativeGetClipByIndex(long j2, int i2);

    private native NvsAudioClip nativeGetClipByTimelinePosition(long j2, long j3);

    private native NvsAudioTransition nativeGetTransitionWithSourceClipIndex(long j2, int i2);

    private native NvsAudioClip nativeInsertClip(long j2, String str, int i2);

    private native NvsAudioClip nativeInsertClip(long j2, String str, long j3, long j4, int i2);

    private native NvsAudioClip nativeInsertTimelineClip(long j2, NvsTimeline nvsTimeline, int i2);

    private native NvsAudioClip nativeInsertTimelineClip(long j2, NvsTimeline nvsTimeline, long j3, long j4, int i2);

    private native NvsAudioTransition nativeSetBuiltinTransition(long j2, int i2, String str);

    public NvsAudioClip addClip(String str, long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddClip(this.m_internalObject, str, j2);
    }

    public NvsAudioClip addClip(String str, long j2, long j3, long j4) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddClip(this.m_internalObject, str, j2, j3, j4);
    }

    public NvsAudioClip addTimelineClip(NvsTimeline nvsTimeline, long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddTimelineClip(this.m_internalObject, nvsTimeline, j2);
    }

    public NvsAudioClip addTimelineClip(NvsTimeline nvsTimeline, long j2, long j3, long j4) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddTimelineClip(this.m_internalObject, nvsTimeline, j2, j3, j4);
    }

    public NvsAudioClip appendClip(String str) {
        NvsUtils.checkFunctionInMainThread();
        return insertClip(str, getClipCount());
    }

    public NvsAudioClip appendClip(String str, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return insertClip(str, j2, j3, getClipCount());
    }

    public NvsAudioClip appendTimelineClip(NvsTimeline nvsTimeline) {
        NvsUtils.checkFunctionInMainThread();
        return insertTimelineClip(nvsTimeline, getClipCount());
    }

    public NvsAudioClip appendTimelineClip(NvsTimeline nvsTimeline, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return insertTimelineClip(nvsTimeline, j2, j3, getClipCount());
    }

    public NvsAudioClip getClipByIndex(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetClipByIndex(this.m_internalObject, i2);
    }

    public NvsAudioClip getClipByTimelinePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetClipByTimelinePosition(this.m_internalObject, j2);
    }

    public NvsAudioTransition getTransitionWithSourceClipIndex(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTransitionWithSourceClipIndex(this.m_internalObject, i2);
    }

    public NvsAudioClip insertClip(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertClip(this.m_internalObject, str, i2);
    }

    public NvsAudioClip insertClip(String str, long j2, long j3, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertClip(this.m_internalObject, str, j2, j3, i2);
    }

    public NvsAudioClip insertTimelineClip(NvsTimeline nvsTimeline, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertTimelineClip(this.m_internalObject, nvsTimeline, i2);
    }

    public NvsAudioClip insertTimelineClip(NvsTimeline nvsTimeline, long j2, long j3, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertTimelineClip(this.m_internalObject, nvsTimeline, j2, j3, i2);
    }

    public NvsAudioTransition setBuiltinTransition(int i2, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetBuiltinTransition(this.m_internalObject, i2, str);
    }
}
