package com.meicam.sdk;

import android.graphics.PointF;
import com.meicam.sdk.NvsCustomVideoFx;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsTimeline extends NvsObject {
    public static final int NvsTimelineWatermarkPosition_BottomLeft = 2;
    public static final int NvsTimelineWatermarkPosition_BottomRight = 3;
    public static final int NvsTimelineWatermarkPosition_TopLeft = 1;
    public static final int NvsTimelineWatermarkPosition_TopRight = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class NvsCaptionBoundingVerticesInfo {
        public NvsCaption caption;
        public List<PointF> values;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class PlaybackRateControlRegion {
        public float audioGain = 1.0f;
        public long endTime;
        public float playbackRate;
        public long startTime;
    }

    private native NvsTimelineAnimatedSticker nativeAddAnimatedSticker(long j2, long j3, long j4, String str, boolean z, boolean z2, String str2);

    private native NvsTimelineVideoFx nativeAddBuiltinTimelineVideoFx(long j2, long j3, long j4, String str);

    private native NvsTimelineCaption nativeAddCaption(long j2, String str, long j3, long j4, String str2, boolean z);

    private native NvsTimelineCompoundCaption nativeAddCompoundCaption(long j2, long j3, long j4, String str, boolean z);

    private native NvsTimelineVideoFx nativeAddCustomTimelineVideoFx(long j2, long j3, long j4, NvsCustomVideoFx.Renderer renderer);

    private native NvsTimelineCaption nativeAddModularCaption(long j2, String str, long j3, long j4);

    private native NvsTimelineVideoFx nativeAddPackagedTimelineVideoFx(long j2, long j3, long j4, String str);

    private native NvsTimelineGraphCompositor nativeAddTimelineGraphCompositor(long j2, long j3, long j4, String str);

    private native boolean nativeAddWatermark(long j2, String str, int i2, int i3, float f2, int i4, int i5, int i6);

    private native NvsAudioTrack nativeAppendAudioTrack(long j2);

    private native NvsVideoTrack nativeAppendVideoTrack(long j2);

    private native boolean nativeApplyTheme(long j2, String str);

    private native boolean nativeApplyThemeTemplate(long j2, String str);

    private native int nativeAudioTrackCount(long j2);

    private native void nativeCaptureCaptionParameters(long j2, NvsTimelineCaption nvsTimelineCaption);

    private native void nativeCaptureCompoundCaptionParameters(long j2, NvsTimelineCompoundCaption nvsTimelineCompoundCaption);

    private native boolean nativeChangeVideoBitDepth(long j2, int i2);

    private native boolean nativeChangeVideoSize(long j2, int i2, int i3);

    private native void nativeDeleteWatermark(long j2);

    private native void nativeEnableRenderOrderByZValue(long j2, boolean z);

    private native List<NvsTimelineAnimatedSticker> nativeGetAnimatedStickersByTimelinePosition(long j2, long j3);

    private native long nativeGetAudioFadeOutDuration(long j2);

    private native NvsAudioResolution nativeGetAudioRes(long j2);

    private native NvsAudioTrack nativeGetAudioTrackByIndex(long j2, int i2);

    private native List<NvsCaptionBoundingVerticesInfo> nativeGetCaptionsBoundingVerticesRecursively(long j2, int i2, long j3);

    private native List<NvsTimelineCaption> nativeGetCaptionsByTimelinePosition(long j2, long j3);

    private native List<NvsTimelineCompoundCaption> nativeGetCompoundCaptionsByTimelinePosition(long j2, long j3);

    private native int nativeGetCreationFlags(long j2);

    private native String nativeGetCurrentThemeId(long j2);

    private native long nativeGetDuration(long j2);

    private native NvsTimelineAnimatedSticker nativeGetFirstAnimatedSticker(long j2);

    private native NvsTimelineCaption nativeGetFirstCaption(long j2);

    private native NvsTimelineCompoundCaption nativeGetFirstCompoundCaption(long j2);

    private native NvsTimelineGraphCompositor nativeGetFirstTimelineGraphCompositor(long j2);

    private native NvsTimelineVideoFx nativeGetFirstTimelineVideoFx(long j2);

    private native NvsTimelineAnimatedSticker nativeGetLastAnimatedSticker(long j2);

    private native NvsTimelineCaption nativeGetLastCaption(long j2);

    private native NvsTimelineCompoundCaption nativeGetLastCompoundCaption(long j2);

    private native NvsTimelineGraphCompositor nativeGetLastTimelineGraphCompositor(long j2);

    private native NvsTimelineVideoFx nativeGetLastTimelineVideoFx(long j2);

    private native NvsTimelineAnimatedSticker nativeGetNextAnimatedSticker(long j2, NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker);

    private native NvsTimelineCaption nativeGetNextCaption(long j2, NvsTimelineCaption nvsTimelineCaption);

    private native NvsTimelineCompoundCaption nativeGetNextCompoundCaption(long j2, NvsTimelineCompoundCaption nvsTimelineCompoundCaption);

    private native NvsTimelineGraphCompositor nativeGetNextTimelineGraphCompositor(long j2, NvsTimelineGraphCompositor nvsTimelineGraphCompositor);

    private native NvsTimelineVideoFx nativeGetNextTimelineVideoFx(long j2, NvsTimelineVideoFx nvsTimelineVideoFx);

    private native PlaybackRateControlRegion[] nativeGetPlaybackRateControl(long j2);

    private native NvsTimelineAnimatedSticker nativeGetPrevAnimatedSticker(long j2, NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker);

    private native NvsTimelineCaption nativeGetPrevCaption(long j2, NvsTimelineCaption nvsTimelineCaption);

    private native NvsTimelineCompoundCaption nativeGetPrevCompoundCaption(long j2, NvsTimelineCompoundCaption nvsTimelineCompoundCaption);

    private native NvsTimelineGraphCompositor nativeGetPrevTimelineGraphCompositor(long j2, NvsTimelineGraphCompositor nvsTimelineGraphCompositor);

    private native NvsTimelineVideoFx nativeGetPrevTimelineVideoFx(long j2, NvsTimelineVideoFx nvsTimelineVideoFx);

    private native NvsVolume nativeGetThemeMusicVolumeGain(long j2);

    private native NvsTimelineGraphCompositor nativeGetTimelineGraphCompositorByTimelinePosition(long j2, long j3);

    private native List<NvsTimelineVideoFx> nativeGetTimelineVideoFxByTimelinePosition(long j2, long j3);

    private native NvsRational nativeGetVideoFps(long j2);

    private native NvsVideoResolution nativeGetVideoRes(long j2);

    private native NvsVideoTrack nativeGetVideoTrackByIndex(long j2, int i2);

    private native NvsAudioTrack nativeInsertAudioTrack(long j2, int i2);

    private native NvsVideoTrack nativeInsertVideoTrack(long j2, int i2);

    private native boolean nativeIsRenderOrderByZValueEnabled(long j2);

    private native boolean nativeMoveVideoTrack(long j2, int i2, int i3);

    private native NvsTimelineAnimatedSticker nativeRemoveAnimatedSticker(long j2, NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker);

    private native boolean nativeRemoveAudioTrack(long j2, int i2);

    private native NvsTimelineCaption nativeRemoveCaption(long j2, NvsTimelineCaption nvsTimelineCaption);

    private native NvsTimelineCompoundCaption nativeRemoveCompoundCaption(long j2, NvsTimelineCompoundCaption nvsTimelineCompoundCaption);

    private native void nativeRemoveCurrentTheme(long j2);

    private native void nativeRemoveTimelineEndingLogo(long j2);

    private native NvsTimelineGraphCompositor nativeRemoveTimelineGraphCompositor(long j2, NvsTimelineGraphCompositor nvsTimelineGraphCompositor);

    private native NvsTimelineVideoFx nativeRemoveTimelineVideoFx(long j2, NvsTimelineVideoFx nvsTimelineVideoFx);

    private native boolean nativeRemoveVideoTrack(long j2, int i2);

    private native void nativeSetAudioFadeOutDuration(long j2, long j3);

    private native void nativeSetCaptionBoundingRectMode(long j2, boolean z);

    private native void nativeSetPlaybackRateControl(long j2, PlaybackRateControlRegion[] playbackRateControlRegionArr);

    private native void nativeSetThemeMusicVolumeGain(long j2, float f2, float f3);

    private native void nativeSetThemeTitleCaptionText(long j2, String str);

    private native void nativeSetThemeTrailerCaptionText(long j2, String str);

    private native boolean nativeSetTimelineEndingLogo(long j2, String str, int i2, int i3, int i4, int i5);

    private native boolean nativeSetWatermarkOpacity(long j2, float f2);

    private native void nativeSetupInputCacheForCaption(long j2, NvsTimelineCaption nvsTimelineCaption, long j3);

    private native int nativeVideoTrackCount(long j2);

    public NvsTimelineAnimatedSticker addAnimatedSticker(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, false, false, new String());
    }

    public NvsTimelineVideoFx addBuiltinTimelineVideoFx(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddBuiltinTimelineVideoFx(this.m_internalObject, j2, j3, str);
    }

    public NvsTimelineCaption addCaption(String str, long j2, long j3, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCaption(this.m_internalObject, str, j2, j3, str2, false);
    }

    public NvsTimelineCompoundCaption addCompoundCaption(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCompoundCaption(this.m_internalObject, j2, j3, str, false);
    }

    public NvsTimelineAnimatedSticker addCustomAnimatedSticker(long j2, long j3, String str, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, false, true, str2);
    }

    public NvsTimelineAnimatedSticker addCustomPanoramicAnimatedSticker(long j2, long j3, String str, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, true, true, str2);
    }

    public NvsTimelineVideoFx addCustomTimelineVideoFx(long j2, long j3, NvsCustomVideoFx.Renderer renderer) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCustomTimelineVideoFx(this.m_internalObject, j2, j3, renderer);
    }

    public NvsTimelineCaption addModularCaption(String str, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddModularCaption(this.m_internalObject, str, j2, j3);
    }

    public NvsTimelineVideoFx addPackagedTimelineVideoFx(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddPackagedTimelineVideoFx(this.m_internalObject, j2, j3, str);
    }

    public NvsTimelineAnimatedSticker addPanoramicAnimatedSticker(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, true, false, new String());
    }

    public NvsTimelineCaption addPanoramicCaption(String str, long j2, long j3, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCaption(this.m_internalObject, str, j2, j3, str2, true);
    }

    public NvsTimelineCompoundCaption addPanoramicCompoundCaption(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCompoundCaption(this.m_internalObject, j2, j3, str, true);
    }

    public NvsTimelineGraphCompositor addTimelineGraphCompositor(long j2, long j3, String str) {
        return addTimelineGraphCompositor(j2, j3, str, 0);
    }

    public NvsTimelineGraphCompositor addTimelineGraphCompositor(long j2, long j3, String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddTimelineGraphCompositor(this.m_internalObject, j2, j3, str);
    }

    public boolean addWatermark(String str, int i2, int i3, float f2, int i4, int i5, int i6) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddWatermark(this.m_internalObject, str, i2, i3, f2, i4, i5, i6);
    }

    public NvsAudioTrack appendAudioTrack() {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendAudioTrack(this.m_internalObject);
    }

    public NvsVideoTrack appendVideoTrack() {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendVideoTrack(this.m_internalObject);
    }

    public boolean applyTheme(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyTheme(this.m_internalObject, str);
    }

    public boolean applyThemeTemplate(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyThemeTemplate(this.m_internalObject, str);
    }

    public int audioTrackCount() {
        NvsUtils.checkFunctionInMainThread();
        return nativeAudioTrackCount(this.m_internalObject);
    }

    public void captureCaptionParameters(NvsTimelineCaption nvsTimelineCaption) {
        NvsUtils.checkFunctionInMainThread();
        nativeCaptureCaptionParameters(this.m_internalObject, nvsTimelineCaption);
    }

    public void captureCompoundCaptionParameters(NvsTimelineCompoundCaption nvsTimelineCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        nativeCaptureCompoundCaptionParameters(this.m_internalObject, nvsTimelineCompoundCaption);
    }

    public boolean changeVideoBitDepth(int i2) {
        return nativeChangeVideoBitDepth(this.m_internalObject, i2);
    }

    public boolean changeVideoSize(int i2, int i3) {
        return nativeChangeVideoSize(this.m_internalObject, i2, i3);
    }

    public void deleteWatermark() {
        NvsUtils.checkFunctionInMainThread();
        nativeDeleteWatermark(this.m_internalObject);
    }

    public void enableRenderOrderByZValue(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeEnableRenderOrderByZValue(this.m_internalObject, z);
    }

    public List<NvsTimelineAnimatedSticker> getAnimatedStickersByTimelinePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickersByTimelinePosition(this.m_internalObject, j2);
    }

    public long getAudioFadeOutDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAudioFadeOutDuration(this.m_internalObject);
    }

    public NvsAudioResolution getAudioRes() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAudioRes(this.m_internalObject);
    }

    public NvsAudioTrack getAudioTrackByIndex(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAudioTrackByIndex(this.m_internalObject, i2);
    }

    public List<NvsCaptionBoundingVerticesInfo> getCaptionsBoundingVerticesRecursively(int i2, long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionsBoundingVerticesRecursively(this.m_internalObject, i2, j2);
    }

    public List<NvsTimelineCaption> getCaptionsByTimelinePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionsByTimelinePosition(this.m_internalObject, j2);
    }

    public List<NvsTimelineCompoundCaption> getCompoundCaptionsByTimelinePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCompoundCaptionsByTimelinePosition(this.m_internalObject, j2);
    }

    public int getCreationFlags() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCreationFlags(this.m_internalObject);
    }

    public String getCurrentThemeId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCurrentThemeId(this.m_internalObject);
    }

    public long getDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDuration(this.m_internalObject);
    }

    public NvsTimelineAnimatedSticker getFirstAnimatedSticker() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstAnimatedSticker(this.m_internalObject);
    }

    public NvsTimelineCaption getFirstCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstCaption(this.m_internalObject);
    }

    public NvsTimelineCompoundCaption getFirstCompoundCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstCompoundCaption(this.m_internalObject);
    }

    public NvsTimelineGraphCompositor getFirstTimelineGraphCompositor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstTimelineGraphCompositor(this.m_internalObject);
    }

    public NvsTimelineVideoFx getFirstTimelineVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstTimelineVideoFx(this.m_internalObject);
    }

    public NvsTimelineAnimatedSticker getLastAnimatedSticker() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastAnimatedSticker(this.m_internalObject);
    }

    public NvsTimelineCaption getLastCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastCaption(this.m_internalObject);
    }

    public NvsTimelineCompoundCaption getLastCompoundCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastCompoundCaption(this.m_internalObject);
    }

    public NvsTimelineGraphCompositor getLastTimelineGraphCompositor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastTimelineGraphCompositor(this.m_internalObject);
    }

    public NvsTimelineVideoFx getLastTimelineVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastTimelineVideoFx(this.m_internalObject);
    }

    public NvsTimelineAnimatedSticker getNextAnimatedSticker(NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextAnimatedSticker(this.m_internalObject, nvsTimelineAnimatedSticker);
    }

    public NvsTimelineCaption getNextCaption(NvsTimelineCaption nvsTimelineCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextCaption(this.m_internalObject, nvsTimelineCaption);
    }

    public NvsTimelineCompoundCaption getNextCaption(NvsTimelineCompoundCaption nvsTimelineCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextCompoundCaption(this.m_internalObject, nvsTimelineCompoundCaption);
    }

    public NvsTimelineGraphCompositor getNextTimelineGraphCompositor(NvsTimelineGraphCompositor nvsTimelineGraphCompositor) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextTimelineGraphCompositor(this.m_internalObject, nvsTimelineGraphCompositor);
    }

    public NvsTimelineVideoFx getNextTimelineVideoFx(NvsTimelineVideoFx nvsTimelineVideoFx) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextTimelineVideoFx(this.m_internalObject, nvsTimelineVideoFx);
    }

    public PlaybackRateControlRegion[] getPlaybackRateControl() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPlaybackRateControl(this.m_internalObject);
    }

    public NvsTimelineAnimatedSticker getPrevAnimatedSticker(NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevAnimatedSticker(this.m_internalObject, nvsTimelineAnimatedSticker);
    }

    public NvsTimelineCaption getPrevCaption(NvsTimelineCaption nvsTimelineCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevCaption(this.m_internalObject, nvsTimelineCaption);
    }

    public NvsTimelineCompoundCaption getPrevCaption(NvsTimelineCompoundCaption nvsTimelineCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevCompoundCaption(this.m_internalObject, nvsTimelineCompoundCaption);
    }

    public NvsTimelineGraphCompositor getPrevTimelineGraphCompositor(NvsTimelineGraphCompositor nvsTimelineGraphCompositor) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevTimelineGraphCompositor(this.m_internalObject, nvsTimelineGraphCompositor);
    }

    public NvsTimelineVideoFx getPrevTimelineVideoFx(NvsTimelineVideoFx nvsTimelineVideoFx) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevTimelineVideoFx(this.m_internalObject, nvsTimelineVideoFx);
    }

    public NvsVolume getThemeMusicVolumeGain() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetThemeMusicVolumeGain(this.m_internalObject);
    }

    public NvsTimelineGraphCompositor getTimelineGraphCompositorByTimelinePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTimelineGraphCompositorByTimelinePosition(this.m_internalObject, j2);
    }

    public List<NvsTimelineVideoFx> getTimelineVideoFxByTimelinePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTimelineVideoFxByTimelinePosition(this.m_internalObject, j2);
    }

    public NvsRational getVideoFps() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoFps(this.m_internalObject);
    }

    public NvsVideoResolution getVideoRes() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoRes(this.m_internalObject);
    }

    public NvsVideoTrack getVideoTrackByIndex(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoTrackByIndex(this.m_internalObject, i2);
    }

    public NvsAudioTrack insertAudioTrack(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertAudioTrack(this.m_internalObject, i2);
    }

    public NvsVideoTrack insertVideoTrack(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertVideoTrack(this.m_internalObject, i2);
    }

    public boolean isRenderOrderByZValueEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsRenderOrderByZValueEnabled(this.m_internalObject);
    }

    public boolean moveVideoTrack(int i2, int i3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeMoveVideoTrack(this.m_internalObject, i2, i3);
    }

    public NvsTimelineAnimatedSticker removeAnimatedSticker(NvsTimelineAnimatedSticker nvsTimelineAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveAnimatedSticker(this.m_internalObject, nvsTimelineAnimatedSticker);
    }

    public boolean removeAudioTrack(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveAudioTrack(this.m_internalObject, i2);
    }

    public NvsTimelineCaption removeCaption(NvsTimelineCaption nvsTimelineCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveCaption(this.m_internalObject, nvsTimelineCaption);
    }

    public NvsTimelineCompoundCaption removeCompoundCaption(NvsTimelineCompoundCaption nvsTimelineCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveCompoundCaption(this.m_internalObject, nvsTimelineCompoundCaption);
    }

    public void removeCurrentTheme() {
        NvsUtils.checkFunctionInMainThread();
        nativeRemoveCurrentTheme(this.m_internalObject);
    }

    public void removeTimelineEndingLogo() {
        NvsUtils.checkFunctionInMainThread();
        nativeRemoveTimelineEndingLogo(this.m_internalObject);
    }

    public NvsTimelineGraphCompositor removeTimelineGraphCompositor(NvsTimelineGraphCompositor nvsTimelineGraphCompositor) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveTimelineGraphCompositor(this.m_internalObject, nvsTimelineGraphCompositor);
    }

    public NvsTimelineVideoFx removeTimelineVideoFx(NvsTimelineVideoFx nvsTimelineVideoFx) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveTimelineVideoFx(this.m_internalObject, nvsTimelineVideoFx);
    }

    public boolean removeVideoTrack(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveVideoTrack(this.m_internalObject, i2);
    }

    public void setAudioFadeOutDuration(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAudioFadeOutDuration(this.m_internalObject, j2);
    }

    public void setCaptionBoundingRectInActualMode(boolean z) {
        nativeSetCaptionBoundingRectMode(this.m_internalObject, z);
    }

    public void setPlaybackRateControl(PlaybackRateControlRegion[] playbackRateControlRegionArr) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPlaybackRateControl(this.m_internalObject, playbackRateControlRegionArr);
    }

    public void setThemeMusicVolumeGain(float f2, float f3) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetThemeMusicVolumeGain(this.m_internalObject, f2, f3);
    }

    public void setThemeTitleCaptionText(String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetThemeTitleCaptionText(this.m_internalObject, str);
    }

    public void setThemeTrailerCaptionText(String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetThemeTrailerCaptionText(this.m_internalObject, str);
    }

    public boolean setTimelineEndingLogo(String str, int i2, int i3, int i4, int i5) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetTimelineEndingLogo(this.m_internalObject, str, i2, i3, i4, i5);
    }

    public boolean setWatermarkOpacity(float f2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetWatermarkOpacity(this.m_internalObject, f2);
    }

    public void setupInputCacheForCaption(NvsTimelineCaption nvsTimelineCaption, long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetupInputCacheForCaption(this.m_internalObject, nvsTimelineCaption, j2);
    }

    public int videoTrackCount() {
        NvsUtils.checkFunctionInMainThread();
        return nativeVideoTrackCount(this.m_internalObject);
    }
}
