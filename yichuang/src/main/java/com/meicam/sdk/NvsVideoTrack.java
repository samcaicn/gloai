package com.meicam.sdk;

import com.meicam.sdk.NvsCustomVideoFx;
import com.meicam.sdk.NvsCustomVideoTransition;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsVideoTrack extends NvsTrack {
    public static final int TRACK_ADD_VIDEO_FX_FLAGS_RENDER_AT_CLIP_RAW_FILTER = 1;

    private native NvsTrackAnimatedSticker nativeAddAnimatedSticker(long j2, long j3, long j4, String str, boolean z, boolean z2, String str2);

    private native NvsTrackVideoFx nativeAddBuiltinTrackVideoFx(long j2, long j3, long j4, String str, int i2);

    private native NvsTrackCaption nativeAddCaption(long j2, String str, long j3, long j4, String str2, boolean z);

    private native NvsVideoClip nativeAddClip(long j2, String str, long j3);

    private native NvsVideoClip nativeAddClip(long j2, String str, long j3, long j4, long j5);

    private native NvsTrackCompoundCaption nativeAddCompoundCaption(long j2, long j3, long j4, String str);

    private native NvsTrackVideoFx nativeAddCustomTrackVideoFx(long j2, long j3, long j4, NvsCustomVideoFx.Renderer renderer);

    private native NvsTrackCaption nativeAddModularCaption(long j2, String str, long j3, long j4);

    private native NvsTrackVideoFx nativeAddPackagedTrackVideoFx(long j2, long j3, long j4, String str, int i2);

    private native NvsVideoClip nativeAddTimelineClip(long j2, NvsTimeline nvsTimeline, long j3);

    private native NvsVideoClip nativeAddTimelineClip(long j2, NvsTimeline nvsTimeline, long j3, long j4, long j5);

    private native List<NvsTrackAnimatedSticker> nativeGetAnimatedStickersByTimelinePosition(long j2, long j3);

    private native List<NvsTrackCaption> nativeGetCaptionsByTimelinePosition(long j2, long j3);

    private native NvsVideoClip nativeGetClipByIndex(long j2, int i2);

    private native NvsVideoClip nativeGetClipByTimelinePosition(long j2, long j3);

    private native List<NvsTrackCompoundCaption> nativeGetCompoundCaptionsByTimelinePosition(long j2, long j3);

    private native NvsTrackAnimatedSticker nativeGetFirstAnimatedSticker(long j2);

    private native NvsTrackCaption nativeGetFirstCaption(long j2);

    private native NvsTrackCompoundCaption nativeGetFirstCompoundCaption(long j2);

    private native NvsTrackVideoFx nativeGetFirstTrackVideoFx(long j2);

    private native NvsTrackAnimatedSticker nativeGetLastAnimatedSticker(long j2);

    private native NvsTrackCaption nativeGetLastCaption(long j2);

    private native NvsTrackCompoundCaption nativeGetLastCompoundCaption(long j2);

    private native NvsTrackVideoFx nativeGetLastTrackVideoFx(long j2);

    private native NvsTrackAnimatedSticker nativeGetNextAnimatedSticker(long j2, NvsTrackAnimatedSticker nvsTrackAnimatedSticker);

    private native NvsTrackCaption nativeGetNextCaption(long j2, NvsTrackCaption nvsTrackCaption);

    private native NvsTrackCompoundCaption nativeGetNextCompoundCaption(long j2, NvsTrackCompoundCaption nvsTrackCompoundCaption);

    private native NvsTrackVideoFx nativeGetNextTrackVideoFx(long j2, NvsTrackVideoFx nvsTrackVideoFx);

    private native NvsTrackAnimatedSticker nativeGetPrevAnimatedSticker(long j2, NvsTrackAnimatedSticker nvsTrackAnimatedSticker);

    private native NvsTrackCaption nativeGetPrevCaption(long j2, NvsTrackCaption nvsTrackCaption);

    private native NvsTrackCompoundCaption nativeGetPrevCompoundCaption(long j2, NvsTrackCompoundCaption nvsTrackCompoundCaption);

    private native NvsTrackVideoFx nativeGetPrevTrackVideoFx(long j2, NvsTrackVideoFx nvsTrackVideoFx);

    private native NvsRational nativeGetProxyScale(long j2);

    private native List<NvsTrackVideoFx> nativeGetTrackVideoFxByPosition(long j2, long j3);

    private native NvsVideoTransition nativeGetTransitionBySourceClipIndex(long j2, int i2);

    private native NvsVideoClip nativeInsertClip(long j2, String str, int i2);

    private native NvsVideoClip nativeInsertClip(long j2, String str, long j3, long j4, int i2);

    private native NvsVideoClip nativeInsertTimelineClip(long j2, NvsTimeline nvsTimeline, int i2);

    private native NvsVideoClip nativeInsertTimelineClip(long j2, NvsTimeline nvsTimeline, long j3, long j4, int i2);

    private native boolean nativeIsOriginalRender(long j2);

    private native NvsTrackAnimatedSticker nativeRemoveAnimatedSticker(long j2, NvsTrackAnimatedSticker nvsTrackAnimatedSticker);

    private native NvsTrackCaption nativeRemoveCaption(long j2, NvsTrackCaption nvsTrackCaption);

    private native NvsTrackCompoundCaption nativeRemoveCompoundCaption(long j2, NvsTrackCompoundCaption nvsTrackCompoundCaption);

    private native NvsTrackVideoFx nativeRemoveTrackVideoFx(long j2, NvsTrackVideoFx nvsTrackVideoFx);

    private native NvsVideoTransition nativeSetBuiltinTransition(long j2, int i2, String str);

    private native NvsVideoTransition nativeSetCustomVideoTransition(long j2, int i2, NvsCustomVideoTransition.Renderer renderer);

    private native void nativeSetEnableOriginalRender(long j2, boolean z);

    private native NvsVideoTransition nativeSetPackagedTransition(long j2, int i2, String str);

    private native void nativeSetProxyScale(long j2, NvsRational nvsRational);

    private native void nativeUpdateAudioForTrackVideoFx(long j2);

    public NvsTrackAnimatedSticker addAnimatedSticker(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, false, false, new String());
    }

    public NvsTrackVideoFx addBuiltinTrackVideoFx(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddBuiltinTrackVideoFx(this.m_internalObject, j2, j3, str, 0);
    }

    public NvsTrackVideoFx addBuiltinTrackVideoFx(long j2, long j3, String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddBuiltinTrackVideoFx(this.m_internalObject, j2, j3, str, i2);
    }

    public NvsTrackCaption addCaption(String str, long j2, long j3, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCaption(this.m_internalObject, str, j2, j3, str2, false);
    }

    public NvsVideoClip addClip(String str, long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddClip(this.m_internalObject, str, j2);
    }

    public NvsVideoClip addClip(String str, long j2, long j3, long j4) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddClip(this.m_internalObject, str, j2, j3, j4);
    }

    public NvsTrackCompoundCaption addCompoundCaption(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCompoundCaption(this.m_internalObject, j2, j3, str);
    }

    public NvsTrackAnimatedSticker addCustomAnimatedSticker(long j2, long j3, String str, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, false, true, str2);
    }

    public NvsTrackAnimatedSticker addCustomPanoramicAnimatedSticker(long j2, long j3, String str, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, true, true, str2);
    }

    public NvsTrackVideoFx addCustomTrackVideoFx(long j2, long j3, NvsCustomVideoFx.Renderer renderer) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCustomTrackVideoFx(this.m_internalObject, j2, j3, renderer);
    }

    public NvsTrackCaption addModularCaption(String str, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddModularCaption(this.m_internalObject, str, j2, j3);
    }

    public NvsTrackVideoFx addPackagedTrackVideoFx(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddPackagedTrackVideoFx(this.m_internalObject, j2, j3, str, 0);
    }

    public NvsTrackVideoFx addPackagedTrackVideoFx(long j2, long j3, String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddPackagedTrackVideoFx(this.m_internalObject, j2, j3, str, i2);
    }

    public NvsTrackAnimatedSticker addPanoramicAnimatedSticker(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, true, false, new String());
    }

    public NvsTrackCaption addPanoramicCaption(String str, long j2, long j3, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCaption(this.m_internalObject, str, j2, j3, str2, true);
    }

    public NvsVideoClip addTimelineClip(NvsTimeline nvsTimeline, long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddTimelineClip(this.m_internalObject, nvsTimeline, j2);
    }

    public NvsVideoClip addTimelineClip(NvsTimeline nvsTimeline, long j2, long j3, long j4) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddTimelineClip(this.m_internalObject, nvsTimeline, j2, j3, j4);
    }

    public NvsVideoClip appendClip(String str) {
        NvsUtils.checkFunctionInMainThread();
        return insertClip(str, getClipCount());
    }

    public NvsVideoClip appendClip(String str, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return insertClip(str, j2, j3, getClipCount());
    }

    public NvsVideoClip appendTimelineClip(NvsTimeline nvsTimeline) {
        NvsUtils.checkFunctionInMainThread();
        return insertTimelineClip(nvsTimeline, getClipCount());
    }

    public NvsVideoClip appendTimelineClip(NvsTimeline nvsTimeline, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return insertTimelineClip(nvsTimeline, j2, j3, getClipCount());
    }

    public List<NvsTrackAnimatedSticker> getAnimatedStickersByTimelinePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickersByTimelinePosition(this.m_internalObject, j2);
    }

    public List<NvsTrackCaption> getCaptionsByTimelinePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionsByTimelinePosition(this.m_internalObject, j2);
    }

    public NvsVideoClip getClipByIndex(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetClipByIndex(this.m_internalObject, i2);
    }

    public NvsVideoClip getClipByTimelinePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetClipByTimelinePosition(this.m_internalObject, j2);
    }

    public List<NvsTrackCompoundCaption> getCompoundCaptionsByTimelinePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCompoundCaptionsByTimelinePosition(this.m_internalObject, j2);
    }

    public NvsTrackAnimatedSticker getFirstAnimatedSticker() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstAnimatedSticker(this.m_internalObject);
    }

    public NvsTrackCaption getFirstCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstCaption(this.m_internalObject);
    }

    public NvsTrackCompoundCaption getFirstCompoundCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstCompoundCaption(this.m_internalObject);
    }

    public NvsTrackVideoFx getFirstTrackVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstTrackVideoFx(this.m_internalObject);
    }

    public NvsTrackAnimatedSticker getLastAnimatedSticker() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastAnimatedSticker(this.m_internalObject);
    }

    public NvsTrackCaption getLastCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastCaption(this.m_internalObject);
    }

    public NvsTrackCompoundCaption getLastCompoundCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastCompoundCaption(this.m_internalObject);
    }

    public NvsTrackVideoFx getLastTrackVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastTrackVideoFx(this.m_internalObject);
    }

    public NvsTrackAnimatedSticker getNextAnimatedSticker(NvsTrackAnimatedSticker nvsTrackAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextAnimatedSticker(this.m_internalObject, nvsTrackAnimatedSticker);
    }

    public NvsTrackCaption getNextCaption(NvsTrackCaption nvsTrackCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextCaption(this.m_internalObject, nvsTrackCaption);
    }

    public NvsTrackCompoundCaption getNextCaption(NvsTrackCompoundCaption nvsTrackCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextCompoundCaption(this.m_internalObject, nvsTrackCompoundCaption);
    }

    public NvsTrackVideoFx getNextTrackVideoFx(NvsTrackVideoFx nvsTrackVideoFx) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextTrackVideoFx(this.m_internalObject, nvsTrackVideoFx);
    }

    public NvsTrackAnimatedSticker getPrevAnimatedSticker(NvsTrackAnimatedSticker nvsTrackAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevAnimatedSticker(this.m_internalObject, nvsTrackAnimatedSticker);
    }

    public NvsTrackCaption getPrevCaption(NvsTrackCaption nvsTrackCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevCaption(this.m_internalObject, nvsTrackCaption);
    }

    public NvsTrackCompoundCaption getPrevCaption(NvsTrackCompoundCaption nvsTrackCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevCompoundCaption(this.m_internalObject, nvsTrackCompoundCaption);
    }

    public NvsTrackVideoFx getPrevTrackVideoFx(NvsTrackVideoFx nvsTrackVideoFx) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevTrackVideoFx(this.m_internalObject, nvsTrackVideoFx);
    }

    public NvsRational getProxyScale() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetProxyScale(this.m_internalObject);
    }

    public List<NvsTrackVideoFx> getTrackVideoFxByPosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTrackVideoFxByPosition(this.m_internalObject, j2);
    }

    public NvsVideoTransition getTransitionBySourceClipIndex(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTransitionBySourceClipIndex(this.m_internalObject, i2);
    }

    public NvsVideoClip insertClip(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertClip(this.m_internalObject, str, i2);
    }

    public NvsVideoClip insertClip(String str, long j2, long j3, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertClip(this.m_internalObject, str, j2, j3, i2);
    }

    public NvsVideoClip insertTimelineClip(NvsTimeline nvsTimeline, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertTimelineClip(this.m_internalObject, nvsTimeline, i2);
    }

    public NvsVideoClip insertTimelineClip(NvsTimeline nvsTimeline, long j2, long j3, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertTimelineClip(this.m_internalObject, nvsTimeline, j2, j3, i2);
    }

    public boolean isOriginalRender() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsOriginalRender(this.m_internalObject);
    }

    public NvsTrackAnimatedSticker removeAnimatedSticker(NvsTrackAnimatedSticker nvsTrackAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveAnimatedSticker(this.m_internalObject, nvsTrackAnimatedSticker);
    }

    public NvsTrackCaption removeCaption(NvsTrackCaption nvsTrackCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveCaption(this.m_internalObject, nvsTrackCaption);
    }

    public NvsTrackCompoundCaption removeCompoundCaption(NvsTrackCompoundCaption nvsTrackCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveCompoundCaption(this.m_internalObject, nvsTrackCompoundCaption);
    }

    public NvsTrackVideoFx removeTrackVideoFx(NvsTrackVideoFx nvsTrackVideoFx) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveTrackVideoFx(this.m_internalObject, nvsTrackVideoFx);
    }

    public NvsVideoTransition setBuiltinTransition(int i2, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetBuiltinTransition(this.m_internalObject, i2, str);
    }

    public NvsVideoTransition setCustomVideoTransition(int i2, NvsCustomVideoTransition.Renderer renderer) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetCustomVideoTransition(this.m_internalObject, i2, renderer);
    }

    public void setEnableOriginalRender(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetEnableOriginalRender(this.m_internalObject, z);
    }

    public NvsVideoTransition setPackagedTransition(int i2, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetPackagedTransition(this.m_internalObject, i2, str);
    }

    public void setProxyScale(NvsRational nvsRational) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetProxyScale(this.m_internalObject, nvsRational);
    }

    public void updateAudioForTrackVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        nativeUpdateAudioForTrackVideoFx(this.m_internalObject);
    }
}
