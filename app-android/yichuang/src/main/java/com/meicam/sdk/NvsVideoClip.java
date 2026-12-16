package com.meicam.sdk;

import android.graphics.RectF;
import com.meicam.sdk.NvsCustomAudioFx;
import com.meicam.sdk.NvsCustomVideoFx;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsVideoClip extends NvsClip {
    public static final int CLIP_BLENDING_MODE_ADD = 4;
    public static final int CLIP_BLENDING_MODE_BURN = 7;
    public static final int CLIP_BLENDING_MODE_DARKEN = 6;
    public static final int CLIP_BLENDING_MODE_DIFFERENCE = 18;
    public static final int CLIP_BLENDING_MODE_DODGE = 10;
    public static final int CLIP_BLENDING_MODE_EXCLUSION = 5;
    public static final int CLIP_BLENDING_MODE_HARD_LIGHT = 13;
    public static final int CLIP_BLENDING_MODE_HARD_MIX = 17;
    public static final int CLIP_BLENDING_MODE_LIGHTEN = 9;
    public static final int CLIP_BLENDING_MODE_LINEAR_BURN = 8;
    public static final int CLIP_BLENDING_MODE_LINEAR_LIGHT = 16;
    public static final int CLIP_BLENDING_MODE_MULTIPLY = 1;
    public static final int CLIP_BLENDING_MODE_NORMAL = 0;
    public static final int CLIP_BLENDING_MODE_OVERLAY = 11;
    public static final int CLIP_BLENDING_MODE_PIN_LIGHT = 15;
    public static final int CLIP_BLENDING_MODE_SCREEN = 3;
    public static final int CLIP_BLENDING_MODE_SOFT_LIGHT = 12;
    public static final int CLIP_BLENDING_MODE_SUBTRACT = 2;
    public static final int CLIP_BLENDING_MODE_VIVID_LIGHT = 14;
    public static final int CLIP_MOTIONMODE_LETTERBOX_ZOOMIN = 0;
    public static final int CLIP_WRAPMODE_REPEAT_LASTFRAME = 0;
    public static final int ClIP_BACKGROUNDMODE_BLUR = 1;
    public static final int ClIP_BACKGROUNDMODE_COLOR_SOLID = 0;
    public static final int ClIP_EXTRAVIDEOROTATION_0 = 0;
    public static final int ClIP_EXTRAVIDEOROTATION_180 = 2;
    public static final int ClIP_EXTRAVIDEOROTATION_270 = 3;
    public static final int ClIP_EXTRAVIDEOROTATION_90 = 1;
    public static final int ClIP_MOTIONMODE_LETTERBOX_ZOOMOUT = 1;
    public static final int ClIP_WRAPMODE_REPEAT = 2;
    public static final int ClIP_WRAPMODE_REPEAT_FIRSTFRAME = 1;
    public static final int IMAGE_CLIP_MOTIONMMODE_CROP = 3;
    public static final int IMAGE_CLIP_MOTIONMMODE_ROI = 2;
    public static final int RAW_FILTER_PROCESSES_MODE_NONE = 0;
    public static final int RAW_FILTER_PROCESSES_MODE_VARIANT_IMAGE = 1;
    public static final int RAW_FILTER_PROCESSES_MODE_VARIANT_IMAGE_WITH_FILL_MODE_USED = 2;
    public static final int ROLE_IN_THEME_GENERAL = 0;
    public static final int ROLE_IN_THEME_TITLE = 1;
    public static final int ROLE_IN_THEME_TRAILER = 2;
    public static final int VARIANT_IMAGE_FILLMODE_ASPECT_FILL = 1;
    public static final int VARIANT_IMAGE_FILLMODE_ASPECT_FIT = 0;
    public static final int VARIANT_IMAGE_FILLMODE_FILL = 2;
    public static final int VIDEO_CLIP_DECODE_TEMPORAL_LAYER_1 = 1;
    public static final int VIDEO_CLIP_DECODE_TEMPORAL_LAYER_2 = 2;
    public static final int VIDEO_CLIP_DECODE_TEMPORAL_LAYER_3 = 3;
    public static final int VIDEO_CLIP_DECODE_TEMPORAL_LAYER_BASE = 0;
    public static final int VIDEO_CLIP_DECODE_TEMPORAL_LAYER_NONE = -1;
    public static final int VIDEO_CLIP_TYPE_AV = 0;
    public static final int VIDEO_CLIP_TYPE_IMAGE = 1;

    private native NvsClipAnimatedSticker nativeAddAnimatedSticker(long j2, long j3, long j4, String str, boolean z, boolean z2, String str2);

    private native NvsClipCaption nativeAddCaption(long j2, String str, long j3, long j4, String str2, boolean z);

    private native NvsClipCompoundCaption nativeAddCompoundCaption(long j2, long j3, long j4, String str);

    private native NvsClipCaption nativeAddModularCaption(long j2, String str, long j3, long j4);

    private native NvsAudioFx nativeAppendAudioFx(long j2, String str);

    private native NvsVideoFx nativeAppendBeautyFx(long j2, long j3, long j4);

    private native NvsVideoFx nativeAppendBuiltinFx(long j2, String str, boolean z, long j3, long j4);

    private native NvsVideoFx nativeAppendPackagedFx(long j2, String str, boolean z, long j3, long j4);

    private native void nativeChangeVariableSpeed(long j2, double d2, double d3, boolean z);

    private native void nativeDisableAmbiguousCrop(long j2, boolean z);

    private native void nativeDisableClipColorPrimariesConversion(long j2, boolean z);

    private native void nativeEnableClipFreezeFrame(long j2, boolean z);

    private native void nativeEnableClipHDR(long j2, boolean z);

    private native void nativeEnablePropertyVideoFx(long j2, boolean z);

    private native void nativeEnableSlowMotionBlended(long j2, boolean z);

    private native void nativeEnableVideoClipROI(long j2, boolean z);

    private native List<NvsClipAnimatedSticker> nativeGetAnimatedStickersByClipTimePosition(long j2, long j3);

    private native long nativeGetAudioFadeInDuration(long j2);

    private native long nativeGetAudioFadeOutDuration(long j2);

    private native NvsAudioFx nativeGetAudioFxByIndex(long j2, int i2);

    private native int nativeGetAudioFxCount(long j2);

    private native int nativeGetBlendingMode(long j2);

    private native List<NvsClipCaption> nativeGetCaptionsByClipTimePosition(long j2, long j3);

    private native long nativeGetClipFreezeFrameTrimPosition(long j2);

    private native int nativeGetClipWrapMode(long j2);

    private native List<NvsClipCompoundCaption> nativeGetCompoundCaptionsByClipTimePosition(long j2, long j3);

    private native RectF nativeGetEndROI(long j2);

    private native double nativeGetEndSpeed(long j2);

    private native int nativeGetExtraVideoRotation(long j2);

    private native NvsClipAnimatedSticker nativeGetFirstAnimatedSticker(long j2);

    private native NvsClipCaption nativeGetFirstCaption(long j2);

    private native NvsClipCompoundCaption nativeGetFirstCompoundCaption(long j2);

    private native NvsVideoFx nativeGetFxByIndex(long j2, int i2, boolean z);

    private native RectF nativeGetImageMaskROI(long j2);

    private native boolean nativeGetImageMotionAnimationEnabled(long j2);

    private native int nativeGetImageMotionMode(long j2);

    private native NvsClipAnimatedSticker nativeGetLastAnimatedSticker(long j2);

    private native NvsClipCaption nativeGetLastCaption(long j2);

    private native NvsClipCompoundCaption nativeGetLastCompoundCaption(long j2);

    private native NvsClipAnimatedSticker nativeGetNextAnimatedSticker(long j2, NvsClipAnimatedSticker nvsClipAnimatedSticker);

    private native NvsClipCaption nativeGetNextCaption(long j2, NvsClipCaption nvsClipCaption);

    private native NvsClipCompoundCaption nativeGetNextCompoundCaption(long j2, NvsClipCompoundCaption nvsClipCompoundCaption);

    private native float nativeGetOpacity(long j2);

    private native NvsPanAndScan nativeGetPanAndScan(long j2);

    private native boolean nativeGetPlayInReverse(long j2);

    private native NvsClipAnimatedSticker nativeGetPrevAnimatedSticker(long j2, NvsClipAnimatedSticker nvsClipAnimatedSticker);

    private native NvsClipCaption nativeGetPrevCaption(long j2, NvsClipCaption nvsClipCaption);

    private native NvsClipCompoundCaption nativeGetPrevCompoundCaption(long j2, NvsClipCompoundCaption nvsClipCompoundCaption);

    private native NvsVideoFx nativeGetPropertyVideoFx(long j2);

    private native int nativeGetRawFilterProcessMode(long j2);

    private native int nativeGetRawFxCount(long j2);

    private native boolean nativeGetRefImageBackgroundBlurNewModeEnable(long j2);

    private native float nativeGetRefImageBackgroundBlurRadius(long j2);

    private native NvsColor nativeGetRefImageBackgroundColor(long j2);

    private native int nativeGetRefImageBackgroundMode(long j2);

    private native int nativeGetRefImageFillMode(long j2);

    private native NvsSize nativeGetRefImageSize(long j2);

    private native int nativeGetRoleInTheme(long j2);

    private native boolean nativeGetRotateROI(long j2);

    private native NvsColor nativeGetSourceBackgroundColor(long j2);

    private native int nativeGetSourceBackgroundMode(long j2);

    private native RectF nativeGetStartROI(long j2);

    private native double nativeGetStartSpeed(long j2);

    private native int nativeGetVideoType(long j2);

    private native NvsAudioFx nativeInsertAudioFx(long j2, String str, int i2);

    private native NvsVideoFx nativeInsertBeautyFx(long j2, int i2, long j3, long j4);

    private native NvsVideoFx nativeInsertBuiltinFx(long j2, String str, int i2, boolean z, long j3, long j4);

    private native NvsAudioFx nativeInsertCustomAudioFx(long j2, NvsCustomAudioFx.Renderer renderer, int i2);

    private native NvsVideoFx nativeInsertCustomFx(long j2, NvsCustomVideoFx.Renderer renderer, int i2, boolean z, long j3, long j4);

    private native NvsVideoFx nativeInsertPackagedFx(long j2, String str, int i2, boolean z, long j3, long j4);

    private native boolean nativeIsAmbiguousCropDisabled(long j2);

    private native boolean nativeIsClipColorPrimariesConversionDisabled(long j2);

    private native boolean nativeIsClipFreezeFrameEnabled(long j2);

    private native boolean nativeIsClipHDREnabled(long j2);

    private native boolean nativeIsOriginalRender(long j2);

    private native boolean nativeIsPropertyVideoFxEnabled(long j2);

    private native boolean nativeIsSlowMotionBlended(long j2);

    private native boolean nativeIsSoftWareDeocdingUsed(long j2);

    private native boolean nativeIsVideoClipROIEnabled(long j2);

    private native boolean nativeRemoveAllAudioFx(long j2);

    private native boolean nativeRemoveAllFx(long j2);

    private native boolean nativeRemoveAllVideoFx(long j2);

    private native NvsClipAnimatedSticker nativeRemoveAnimatedSticker(long j2, NvsClipAnimatedSticker nvsClipAnimatedSticker);

    private native boolean nativeRemoveAudioFx(long j2, int i2);

    private native NvsClipCaption nativeRemoveCaption(long j2, NvsClipCaption nvsClipCaption);

    private native NvsClipCompoundCaption nativeRemoveCompoundCaption(long j2, NvsClipCompoundCaption nvsClipCompoundCaption);

    private native boolean nativeRemoveFx(long j2, int i2, boolean z);

    private native void nativeSetAudioFadeInDuration(long j2, long j3);

    private native void nativeSetAudioFadeOutDuration(long j2, long j3);

    private native void nativeSetBlendingMode(long j2, int i2);

    private native void nativeSetClipFreezeFrameTrimPosition(long j2, long j3);

    private native void nativeSetClipWrapMode(long j2, int i2);

    private native NvsVideoFx nativeSetCustomPropertyVideoFx(long j2, NvsCustomVideoFx.Renderer renderer);

    private native void nativeSetDecodeTemporalLayer(long j2, int i2);

    private native void nativeSetEnableOriginalRender(long j2, boolean z);

    private native void nativeSetExtraVideoRotation(long j2, int i2);

    private native void nativeSetExtraVideoRotation2(long j2, int i2, boolean z);

    private native void nativeSetImageMaskROI(long j2, RectF rectF);

    private native void nativeSetImageMotionAnimationEnabled(long j2, boolean z);

    private native void nativeSetImageMotionMode(long j2, int i2);

    private native void nativeSetImageMotionROI(long j2, RectF rectF, RectF rectF2);

    private native void nativeSetOpacity(long j2, float f2);

    private native void nativeSetPanAndScan(long j2, float f2, float f3);

    private native void nativeSetPlayInReverse(long j2, boolean z);

    private native void nativeSetRawFilterProcessesMode(long j2, int i2);

    private native void nativeSetRefImageBackgroundBlurNewModeEnable(long j2, boolean z);

    private native void nativeSetRefImageBackgroundBlurRadius(long j2, float f2);

    private native void nativeSetRefImageBackgroundColor(long j2, NvsColor nvsColor);

    private native void nativeSetRefImageBackgroundMode(long j2, int i2);

    private native void nativeSetRefImageFillMode(long j2, int i2);

    private native void nativeSetRefImageSize(long j2, int i2, int i3);

    private native void nativeSetSoftWareDecoding(long j2, boolean z);

    private native void nativeSetSourceBackgroundColor(long j2, NvsColor nvsColor);

    private native void nativeSetSourceBackgroundMode(long j2, int i2);

    private native void nativeUpdateAudioForClipVideoFx(long j2);

    public NvsClipAnimatedSticker addAnimatedSticker(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, false, false, new String());
    }

    public NvsClipCaption addCaption(String str, long j2, long j3, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCaption(this.m_internalObject, str, j2, j3, str2, false);
    }

    public NvsClipCompoundCaption addCompoundCaption(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCompoundCaption(this.m_internalObject, j2, j3, str);
    }

    public NvsClipAnimatedSticker addCustomAnimatedSticker(long j2, long j3, String str, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, false, true, str2);
    }

    public NvsClipAnimatedSticker addCustomPanoramicAnimatedSticker(long j2, long j3, String str, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, true, true, str2);
    }

    public NvsClipCaption addModularCaption(String str, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddModularCaption(this.m_internalObject, str, j2, j3);
    }

    public NvsClipAnimatedSticker addPanoramicAnimatedSticker(long j2, long j3, String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddAnimatedSticker(this.m_internalObject, j2, j3, str, true, false, new String());
    }

    public NvsClipCaption addPanoramicCaption(String str, long j2, long j3, String str2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAddCaption(this.m_internalObject, str, j2, j3, str2, true);
    }

    public NvsAudioFx appendAudioFx(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendAudioFx(this.m_internalObject, str);
    }

    public NvsVideoFx appendBeautyFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendBeautyFx(this.m_internalObject, 0L, -1L);
    }

    public NvsVideoFx appendBeautyFx(long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendBeautyFx(this.m_internalObject, j2, j3);
    }

    public NvsVideoFx appendBuiltinFx(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendBuiltinFx(this.m_internalObject, str, false, 0L, -1L);
    }

    public NvsVideoFx appendBuiltinFx(String str, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendBuiltinFx(this.m_internalObject, str, false, j2, j3);
    }

    public NvsAudioFx appendCustomAudioFx(NvsCustomAudioFx.Renderer renderer) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomAudioFx(this.m_internalObject, renderer, getFxCount());
    }

    public NvsVideoFx appendCustomFx(NvsCustomVideoFx.Renderer renderer) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomFx(this.m_internalObject, renderer, getFxCount(), false, 0L, -1L);
    }

    public NvsVideoFx appendCustomFx(NvsCustomVideoFx.Renderer renderer, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomFx(this.m_internalObject, renderer, getFxCount(), false, j2, j3);
    }

    public NvsVideoFx appendPackagedFx(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendPackagedFx(this.m_internalObject, str, false, 0L, -1L);
    }

    public NvsVideoFx appendPackagedFx(String str, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendPackagedFx(this.m_internalObject, str, false, j2, j3);
    }

    public NvsVideoFx appendRawBuiltinFx(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendBuiltinFx(this.m_internalObject, str, true, 0L, -1L);
    }

    public NvsVideoFx appendRawBuiltinFx(String str, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendBuiltinFx(this.m_internalObject, str, true, j2, j3);
    }

    public NvsVideoFx appendRawCustomFx(NvsCustomVideoFx.Renderer renderer) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomFx(this.m_internalObject, renderer, getRawFxCount(), true, 0L, -1L);
    }

    public NvsVideoFx appendRawCustomFx(NvsCustomVideoFx.Renderer renderer, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomFx(this.m_internalObject, renderer, getRawFxCount(), true, j2, j3);
    }

    public NvsVideoFx appendRawPackagedFx(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendPackagedFx(this.m_internalObject, str, true, 0L, -1L);
    }

    public NvsVideoFx appendRawPackagedFx(String str, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeAppendPackagedFx(this.m_internalObject, str, true, j2, j3);
    }

    public void changeVariableSpeed(double d2, double d3, boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeChangeVariableSpeed(this.m_internalObject, d2, d3, z);
    }

    public void disableAmbiguousCrop(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeDisableAmbiguousCrop(this.m_internalObject, z);
    }

    public void disableClipColorPrimariesConvert(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeDisableClipColorPrimariesConversion(this.m_internalObject, z);
    }

    public void enableClipFreezeFrame(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeEnableClipFreezeFrame(this.m_internalObject, z);
    }

    public void enableClipHDR(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeEnableClipHDR(this.m_internalObject, z);
    }

    public void enablePropertyVideoFx(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeEnablePropertyVideoFx(this.m_internalObject, z);
    }

    public void enableRawSourceMode(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        setRawFilterProcessesMode(z ? 1 : 0);
    }

    public void enableSlowMotionBlended(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeEnableSlowMotionBlended(this.m_internalObject, z);
    }

    public void enableVideoClipROI(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeEnableVideoClipROI(this.m_internalObject, z);
    }

    public List<NvsClipAnimatedSticker> getAnimatedStickersByClipTimePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickersByClipTimePosition(this.m_internalObject, j2);
    }

    public long getAudioFadeInDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAudioFadeInDuration(this.m_internalObject);
    }

    public long getAudioFadeOutDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAudioFadeOutDuration(this.m_internalObject);
    }

    public NvsAudioFx getAudioFxByIndex(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAudioFxByIndex(this.m_internalObject, i2);
    }

    public int getAudioFxCount() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAudioFxCount(this.m_internalObject);
    }

    public int getBlendingMode() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBlendingMode(this.m_internalObject);
    }

    public List<NvsClipCaption> getCaptionsByClipTimePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionsByClipTimePosition(this.m_internalObject, j2);
    }

    public long getClipFreezeFrameTrimPosition() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetClipFreezeFrameTrimPosition(this.m_internalObject);
    }

    public int getClipWrapMode() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetClipWrapMode(this.m_internalObject);
    }

    public List<NvsClipCompoundCaption> getCompoundCaptionsByClipTimePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCompoundCaptionsByClipTimePosition(this.m_internalObject, j2);
    }

    public RectF getEndROI() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetEndROI(this.m_internalObject);
    }

    public double getEndSpeed() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetEndSpeed(this.m_internalObject);
    }

    public int getExtraVideoRotation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetExtraVideoRotation(this.m_internalObject);
    }

    public NvsClipAnimatedSticker getFirstAnimatedSticker() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstAnimatedSticker(this.m_internalObject);
    }

    public NvsClipCaption getFirstCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstCaption(this.m_internalObject);
    }

    public NvsClipCompoundCaption getFirstCompoundCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFirstCompoundCaption(this.m_internalObject);
    }

    public NvsVideoFx getFxByIndex(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFxByIndex(this.m_internalObject, i2, false);
    }

    public RectF getImageMaskROI() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetImageMaskROI(this.m_internalObject);
    }

    public boolean getImageMotionAnimationEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetImageMotionAnimationEnabled(this.m_internalObject);
    }

    public int getImageMotionMode() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetImageMotionMode(this.m_internalObject);
    }

    public NvsClipAnimatedSticker getLastAnimatedSticker() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastAnimatedSticker(this.m_internalObject);
    }

    public NvsClipCaption getLastCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastCaption(this.m_internalObject);
    }

    public NvsClipCompoundCaption getLastCompoundCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLastCompoundCaption(this.m_internalObject);
    }

    public NvsClipAnimatedSticker getNextAnimatedSticker(NvsClipAnimatedSticker nvsClipAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextAnimatedSticker(this.m_internalObject, nvsClipAnimatedSticker);
    }

    public NvsClipCaption getNextCaption(NvsClipCaption nvsClipCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextCaption(this.m_internalObject, nvsClipCaption);
    }

    public NvsClipCompoundCaption getNextCaption(NvsClipCompoundCaption nvsClipCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetNextCompoundCaption(this.m_internalObject, nvsClipCompoundCaption);
    }

    public float getOpacity() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOpacity(this.m_internalObject);
    }

    public NvsPanAndScan getPanAndScan() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanAndScan(this.m_internalObject);
    }

    public boolean getPlayInReverse() {
        return false;
    }

    public NvsClipAnimatedSticker getPrevAnimatedSticker(NvsClipAnimatedSticker nvsClipAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevAnimatedSticker(this.m_internalObject, nvsClipAnimatedSticker);
    }

    public NvsClipCaption getPrevCaption(NvsClipCaption nvsClipCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevCaption(this.m_internalObject, nvsClipCaption);
    }

    public NvsClipCompoundCaption getPrevCaption(NvsClipCompoundCaption nvsClipCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPrevCompoundCaption(this.m_internalObject, nvsClipCompoundCaption);
    }

    public NvsVideoFx getPropertyVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPropertyVideoFx(this.m_internalObject);
    }

    public int getRawFilterProcessMode() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRawFilterProcessMode(this.m_internalObject);
    }

    public NvsVideoFx getRawFxByIndex(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFxByIndex(this.m_internalObject, i2, true);
    }

    public int getRawFxCount() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRawFxCount(this.m_internalObject);
    }

    public boolean getRefImageBackgroundBlurNewModeEnable() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRefImageBackgroundBlurNewModeEnable(this.m_internalObject);
    }

    public float getRefImageBackgroundBlurRadius() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRefImageBackgroundBlurRadius(this.m_internalObject);
    }

    public NvsColor getRefImageBackgroundColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRefImageBackgroundColor(this.m_internalObject);
    }

    public int getRefImageBackgroundMode() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRefImageBackgroundMode(this.m_internalObject);
    }

    public int getRefImageFillMode() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRefImageFillMode(this.m_internalObject);
    }

    public NvsSize getRefImageSize() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRefImageSize(this.m_internalObject);
    }

    public int getRoleInTheme() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRoleInTheme(this.m_internalObject);
    }

    public NvsColor getSourceBackgroundColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSourceBackgroundColor(this.m_internalObject);
    }

    public int getSourceBackgroundMode() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSourceBackgroundMode(this.m_internalObject);
    }

    public RectF getStartROI() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetStartROI(this.m_internalObject);
    }

    public double getStartSpeed() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetStartSpeed(this.m_internalObject);
    }

    public int getVideoType() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVideoType(this.m_internalObject);
    }

    public NvsAudioFx insertAudioFx(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertAudioFx(this.m_internalObject, str, i2);
    }

    public NvsVideoFx insertBeautyFx(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertBeautyFx(this.m_internalObject, i2, 0L, -1L);
    }

    public NvsVideoFx insertBeautyFx(int i2, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertBeautyFx(this.m_internalObject, i2, j2, j3);
    }

    public NvsVideoFx insertBuiltinFx(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertBuiltinFx(this.m_internalObject, str, i2, false, 0L, -1L);
    }

    public NvsVideoFx insertBuiltinFx(String str, int i2, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertBuiltinFx(this.m_internalObject, str, i2, false, j2, j3);
    }

    public NvsAudioFx insertCustomAudioFx(NvsCustomAudioFx.Renderer renderer, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomAudioFx(this.m_internalObject, renderer, i2);
    }

    public NvsVideoFx insertCustomFx(NvsCustomVideoFx.Renderer renderer, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomFx(this.m_internalObject, renderer, i2, false, 0L, -1L);
    }

    public NvsVideoFx insertCustomFx(NvsCustomVideoFx.Renderer renderer, int i2, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomFx(this.m_internalObject, renderer, i2, false, j2, j3);
    }

    public NvsVideoFx insertPackagedFx(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertPackagedFx(this.m_internalObject, str, i2, false, 0L, -1L);
    }

    public NvsVideoFx insertPackagedFx(String str, int i2, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertPackagedFx(this.m_internalObject, str, i2, false, j2, j3);
    }

    public NvsVideoFx insertRawBuiltinFx(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertBuiltinFx(this.m_internalObject, str, i2, true, 0L, -1L);
    }

    public NvsVideoFx insertRawBuiltinFx(String str, int i2, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertBuiltinFx(this.m_internalObject, str, i2, true, j2, j3);
    }

    public NvsVideoFx insertRawCustomFx(NvsCustomVideoFx.Renderer renderer, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomFx(this.m_internalObject, renderer, i2, true, 0L, -1L);
    }

    public NvsVideoFx insertRawCustomFx(NvsCustomVideoFx.Renderer renderer, int i2, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertCustomFx(this.m_internalObject, renderer, i2, true, j2, j3);
    }

    public NvsVideoFx insertRawPackagedFx(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertPackagedFx(this.m_internalObject, str, i2, true, 0L, -1L);
    }

    public NvsVideoFx insertRawPackagedFx(String str, int i2, long j2, long j3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeInsertPackagedFx(this.m_internalObject, str, i2, true, j2, j3);
    }

    public boolean isAmbiguousCropDisabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsAmbiguousCropDisabled(this.m_internalObject);
    }

    public boolean isClipColorPrimariesConvertDisabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsClipColorPrimariesConversionDisabled(this.m_internalObject);
    }

    public boolean isClipFreezeFrameEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsClipFreezeFrameEnabled(this.m_internalObject);
    }

    public boolean isClipHDREnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsClipHDREnabled(this.m_internalObject);
    }

    public boolean isOriginalRender() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsOriginalRender(this.m_internalObject);
    }

    public boolean isPropertyVideoFxEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsPropertyVideoFxEnabled(this.m_internalObject);
    }

    public boolean isRawSourceModeEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return getRawFilterProcessMode() > 0;
    }

    public boolean isRotateROI() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRotateROI(this.m_internalObject);
    }

    public boolean isSlowMotionBlended() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsSlowMotionBlended(this.m_internalObject);
    }

    public boolean isSoftWareDeocedUsed() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsSoftWareDeocdingUsed(this.m_internalObject);
    }

    public boolean isVideoClipROIEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsVideoClipROIEnabled(this.m_internalObject);
    }

    public boolean removeAllAudioFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveAllAudioFx(this.m_internalObject);
    }

    public boolean removeAllFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveAllFx(this.m_internalObject);
    }

    public boolean removeAllVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveAllVideoFx(this.m_internalObject);
    }

    public NvsClipAnimatedSticker removeAnimatedSticker(NvsClipAnimatedSticker nvsClipAnimatedSticker) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveAnimatedSticker(this.m_internalObject, nvsClipAnimatedSticker);
    }

    public boolean removeAudioFx(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveAudioFx(this.m_internalObject, i2);
    }

    public NvsClipCaption removeCaption(NvsClipCaption nvsClipCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveCaption(this.m_internalObject, nvsClipCaption);
    }

    public NvsClipCompoundCaption removeCompoundCaption(NvsClipCompoundCaption nvsClipCompoundCaption) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveCompoundCaption(this.m_internalObject, nvsClipCompoundCaption);
    }

    public boolean removeFx(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveFx(this.m_internalObject, i2, false);
    }

    public boolean removeRawFx(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeRemoveFx(this.m_internalObject, i2, true);
    }

    public void setAudioFadeInDuration(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAudioFadeInDuration(this.m_internalObject, j2);
    }

    public void setAudioFadeOutDuration(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAudioFadeOutDuration(this.m_internalObject, j2);
    }

    public void setBlendingMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBlendingMode(this.m_internalObject, i2);
    }

    public void setClipFreezeFrameTrimPosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetClipFreezeFrameTrimPosition(this.m_internalObject, j2);
    }

    public void setClipWrapMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        if (i2 < 0 || i2 > 2) {
            return;
        }
        nativeSetClipWrapMode(this.m_internalObject, i2);
    }

    public NvsVideoFx setCustomPropertyVideoFx(NvsCustomVideoFx.Renderer renderer) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetCustomPropertyVideoFx(this.m_internalObject, renderer);
    }

    public void setDecodeTemporalLayer(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDecodeTemporalLayer(this.m_internalObject, i2);
    }

    public void setEnableOriginalRender(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetEnableOriginalRender(this.m_internalObject, z);
    }

    public void setExtraVideoRotation(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetExtraVideoRotation(this.m_internalObject, i2);
    }

    public void setExtraVideoRotation(int i2, boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetExtraVideoRotation2(this.m_internalObject, i2, z);
    }

    public void setImageMaskROI(RectF rectF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetImageMaskROI(this.m_internalObject, rectF);
    }

    public void setImageMotionAnimationEnabled(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetImageMotionAnimationEnabled(this.m_internalObject, z);
    }

    public void setImageMotionMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetImageMotionMode(this.m_internalObject, i2);
    }

    public void setImageMotionROI(RectF rectF, RectF rectF2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetImageMotionROI(this.m_internalObject, rectF, rectF2);
    }

    public void setOpacity(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOpacity(this.m_internalObject, f2);
    }

    public void setPanAndScan(float f2, float f3) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPanAndScan(this.m_internalObject, f2, f3);
    }

    public void setPlayInReverse(boolean z) {
    }

    public void setRawFilterProcessesMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRawFilterProcessesMode(this.m_internalObject, i2);
    }

    public void setRefImageBackgroundBlurNewModeEnable(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRefImageBackgroundBlurNewModeEnable(this.m_internalObject, z);
    }

    public void setRefImageBackgroundBlurRadius(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRefImageBackgroundBlurRadius(this.m_internalObject, f2);
    }

    public void setRefImageBackgroundColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRefImageBackgroundColor(this.m_internalObject, nvsColor);
    }

    public void setRefImageBackgroundMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRefImageBackgroundMode(this.m_internalObject, i2);
    }

    public void setRefImageFillMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRefImageFillMode(this.m_internalObject, i2);
    }

    public void setRefImageSize(int i2, int i3) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRefImageSize(this.m_internalObject, i2, i3);
    }

    public void setSoftWareDecoding(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSoftWareDecoding(this.m_internalObject, z);
    }

    public void setSourceBackgroundColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSourceBackgroundColor(this.m_internalObject, nvsColor);
    }

    public void setSourceBackgroundMode(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSourceBackgroundMode(this.m_internalObject, i2);
    }

    public void updateAudioForClipVideoFx() {
        NvsUtils.checkFunctionInMainThread();
        nativeUpdateAudioForClipVideoFx(this.m_internalObject);
    }
}
