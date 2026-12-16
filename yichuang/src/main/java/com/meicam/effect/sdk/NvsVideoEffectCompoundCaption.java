package com.meicam.effect.sdk;

import android.graphics.PointF;
import com.meicam.sdk.NvsColor;
import com.meicam.sdk.NvsControlPointPair;
import com.meicam.sdk.NvsUtils;
import com.meicam.sdk.NvsVideoResolution;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsVideoEffectCompoundCaption extends NvsEffect {
    public static final int BOUNDING_TYPE_FRAME = 2;
    public static final int BOUNDING_TYPE_TEXT = 0;
    public static final int BOUNDING_TYPE_TEXT_FRAME = 1;

    private native long nativeChangeInPoint(long j2, long j3);

    private native long nativeChangeOutPoint(long j2, long j3);

    private native long nativeFindKeyframeTime(long j2, String str, long j3, int i2);

    private native PointF nativeGetAnchorPoint(long j2);

    private native NvsColor nativeGetBackgroundColor(long j2, int i2);

    private native boolean nativeGetBold(long j2, int i2);

    private native List<PointF> nativeGetCaptionBoundingVertices(long j2, int i2, int i3);

    private native int nativeGetCaptionCount(long j2);

    private native String nativeGetCaptionStylePackageId(long j2);

    private native PointF nativeGetCaptionTranslation(long j2);

    private native float nativeGetCenterAzimuthAngle(long j2, int i2);

    private native float nativeGetCenterPolarAngle(long j2, int i2);

    private native List<PointF> nativeGetCompoundBoundingVertices(long j2, int i2);

    private native NvsControlPointPair nativeGetControlPoint(long j2, String str);

    private native boolean nativeGetDisableElegantTextHeight(long j2, int i2);

    private native boolean nativeGetDrawOutline(long j2, int i2);

    private native String nativeGetFontFamily(long j2, int i2);

    private native long nativeGetInPoint(long j2);

    private native boolean nativeGetItalic(long j2, int i2);

    private native float nativeGetOpacity(long j2);

    private native float nativeGetOrthoAngleRange(long j2, int i2);

    private native long nativeGetOutPoint(long j2);

    private native NvsColor nativeGetOutlineColor(long j2, int i2);

    private native float nativeGetOutlineWidth(long j2, int i2);

    private native float nativeGetPanoramicRotation(long j2, int i2);

    private native float nativeGetPanoramicScaleX(long j2, int i2);

    private native float nativeGetPanoramicScaleY(long j2, int i2);

    private native float nativeGetPolarAngleRange(long j2, int i2);

    private native float nativeGetRotationZ(long j2);

    private native float nativeGetScaleX(long j2);

    private native float nativeGetScaleY(long j2);

    private native String nativeGetText(long j2, int i2);

    private native NvsColor nativeGetTextColor(long j2, int i2);

    private native int nativeGetWeight(long j2, int i2);

    private native float nativeGetZValue(long j2);

    private native boolean nativeHasKeyframeList(long j2, String str);

    private native boolean nativeIsPanoramic(long j2);

    private native void nativeMovePosition(long j2, long j3);

    private native boolean nativeRemoveAllKeyframe(long j2, String str);

    private native boolean nativeRemoveKeyframeAtTime(long j2, String str, long j3);

    private native void nativeRotateCaption(long j2, float f2, PointF pointF);

    private native void nativeScaleCaption(long j2, float f2, PointF pointF);

    private native void nativeSetAnchorPoint(long j2, PointF pointF);

    private native void nativeSetBackgroundColor(long j2, NvsColor nvsColor, int i2);

    private native void nativeSetBold(long j2, int i2, boolean z);

    private native void nativeSetCaptionTranslation(long j2, PointF pointF);

    private native void nativeSetCenterAzimuthAngle(long j2, float f2);

    private native void nativeSetCenterPolarAngle(long j2, float f2);

    private native boolean nativeSetControlPoint(long j2, String str, NvsControlPointPair nvsControlPointPair);

    private native void nativeSetCurrentKeyFrameTime(long j2, long j3);

    private native void nativeSetDisableElegantTextHeight(long j2, int i2, boolean z);

    private native void nativeSetDrawOutline(long j2, boolean z, int i2);

    private native void nativeSetFontFamily(long j2, int i2, String str);

    private native void nativeSetItalic(long j2, int i2, boolean z);

    private native void nativeSetOpacity(long j2, float f2);

    private native void nativeSetOutlineColor(long j2, NvsColor nvsColor, int i2);

    private native void nativeSetOutlineWidth(long j2, float f2, int i2);

    private native void nativeSetPanoramicRotation(long j2, float f2);

    private native void nativeSetPanoramicScaleX(long j2, float f2);

    private native void nativeSetPanoramicScaleY(long j2, float f2);

    private native void nativeSetPolarAngleRange(long j2, float f2);

    private native void nativeSetRotationZ(long j2, float f2);

    private native void nativeSetScaleX(long j2, float f2);

    private native void nativeSetScaleY(long j2, float f2);

    private native void nativeSetText(long j2, int i2, String str);

    private native void nativeSetTextColor(long j2, int i2, NvsColor nvsColor);

    private native void nativeSetVideoResolution(long j2, NvsVideoResolution nvsVideoResolution);

    private native void nativeSetWeight(long j2, int i2, int i3);

    private native void nativeSetZValue(long j2, float f2);

    private native void nativeTranslateCaption(long j2, PointF pointF);

    public long changeInPoint(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeInPoint(this.m_internalObject, j2);
    }

    public long changeOutPoint(long j2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeChangeOutPoint(this.m_internalObject, j2);
    }

    @Override // com.meicam.effect.sdk.NvsEffect
    public long findKeyframeTime(String str, long j2, int i2) {
        return nativeFindKeyframeTime(getInternalObject(), str, j2, i2);
    }

    public PointF getAnchorPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnchorPoint(this.m_internalObject);
    }

    public NvsColor getBackgroundColor(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBackgroundColor(this.m_internalObject, i2);
    }

    public boolean getBold(int i2) {
        return nativeGetBold(getInternalObject(), i2);
    }

    public List<PointF> getCaptionBoundingVertices(int i2, int i3) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionBoundingVertices(this.m_internalObject, i2, i3);
    }

    public int getCaptionCount() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionCount(this.m_internalObject);
    }

    public String getCaptionStylePackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionStylePackageId(this.m_internalObject);
    }

    public PointF getCaptionTranslation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionTranslation(this.m_internalObject);
    }

    public float getCenterAzimuthAngle(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterAzimuthAngle(this.m_internalObject, i2);
    }

    public float getCenterPolarAngle(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterPolarAngle(this.m_internalObject, i2);
    }

    public List<PointF> getCompoundBoundingVertices(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCompoundBoundingVertices(this.m_internalObject, i2);
    }

    public NvsControlPointPair getControlPoint(String str) {
        return nativeGetControlPoint(getInternalObject(), str);
    }

    public boolean getDisableElegantTextHeight(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDisableElegantTextHeight(this.m_internalObject, i2);
    }

    public boolean getDrawOutline(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDrawOutline(this.m_internalObject, i2);
    }

    public String getFontFamily(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFontFamily(this.m_internalObject, i2);
    }

    public long getInPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetInPoint(this.m_internalObject);
    }

    public boolean getItalic(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetItalic(this.m_internalObject, i2);
    }

    public float getOpacity() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOpacity(this.m_internalObject);
    }

    public float getOrthoAngleRange(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOrthoAngleRange(this.m_internalObject, i2);
    }

    public long getOutPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutPoint(this.m_internalObject);
    }

    public NvsColor getOutlineColor(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutlineColor(this.m_internalObject, i2);
    }

    public float getOutlineWidth(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutlineWidth(this.m_internalObject, i2);
    }

    public float getPanoramicRotation(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicRotation(this.m_internalObject, i2);
    }

    public float getPanoramicScaleX(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicScaleX(this.m_internalObject, i2);
    }

    public float getPanoramicScaleY(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicScaleY(this.m_internalObject, i2);
    }

    public float getPolarAngleRange(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPolarAngleRange(this.m_internalObject, i2);
    }

    public float getRotationZ() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRotationZ(this.m_internalObject);
    }

    public float getScaleX() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetScaleX(this.m_internalObject);
    }

    public float getScaleY() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetScaleY(this.m_internalObject);
    }

    public String getText(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetText(this.m_internalObject, i2);
    }

    public NvsColor getTextColor(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextColor(this.m_internalObject, i2);
    }

    public int getWeight(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetWeight(this.m_internalObject, i2);
    }

    public float getZValue() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetZValue(this.m_internalObject);
    }

    @Override // com.meicam.effect.sdk.NvsEffect
    public boolean hasKeyframeList(String str) {
        return nativeHasKeyframeList(getInternalObject(), str);
    }

    public boolean isPanoramic() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsPanoramic(this.m_internalObject);
    }

    public void movePosition(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeMovePosition(this.m_internalObject, j2);
    }

    @Override // com.meicam.effect.sdk.NvsEffect
    public boolean removeAllKeyframe(String str) {
        return nativeRemoveAllKeyframe(getInternalObject(), str);
    }

    @Override // com.meicam.effect.sdk.NvsEffect
    public boolean removeKeyframeAtTime(String str, long j2) {
        return nativeRemoveKeyframeAtTime(getInternalObject(), str, j2);
    }

    public void rotateCaption(float f2, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeRotateCaption(this.m_internalObject, f2, pointF);
    }

    public void rotateCaptionAroundCenter(float f2, int i2) {
        List<PointF> compoundBoundingVertices = getCompoundBoundingVertices(i2);
        if (compoundBoundingVertices == null || compoundBoundingVertices.size() != 4) {
            return;
        }
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (int i3 = 0; i3 < 4; i3++) {
            PointF pointF = compoundBoundingVertices.get(i3);
            f3 += pointF.x;
            f4 += pointF.y;
        }
        rotateCaption(f2, new PointF(f3 / 4.0f, f4 / 4.0f));
    }

    public void scaleCaption(float f2, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeScaleCaption(this.m_internalObject, f2, pointF);
    }

    public void setAnchorPoint(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAnchorPoint(this.m_internalObject, pointF);
    }

    public void setBackgroundColor(NvsColor nvsColor, int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBackgroundColor(this.m_internalObject, nvsColor, i2);
    }

    public void setBold(int i2, boolean z) {
        nativeSetBold(getInternalObject(), i2, z);
    }

    public void setCaptionTranslation(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetCaptionTranslation(this.m_internalObject, pointF);
    }

    public void setCenterAzimuthAngle(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetCenterAzimuthAngle(this.m_internalObject, f2);
    }

    public void setCenterPolarAngle(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetCenterPolarAngle(this.m_internalObject, f2);
    }

    public boolean setControlPoint(String str, NvsControlPointPair nvsControlPointPair) {
        return nativeSetControlPoint(getInternalObject(), str, nvsControlPointPair);
    }

    public void setCurrentKeyFrameTime(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetCurrentKeyFrameTime(this.m_internalObject, j2);
    }

    public void setDisableElegantTextHeight(int i2, boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDisableElegantTextHeight(this.m_internalObject, i2, z);
    }

    public void setDrawOutline(boolean z, int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDrawOutline(this.m_internalObject, z, i2);
    }

    public void setFontFamily(int i2, String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFontFamily(this.m_internalObject, i2, str);
    }

    public void setItalic(int i2, boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetItalic(this.m_internalObject, i2, z);
    }

    public void setOpacity(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOpacity(this.m_internalObject, f2);
    }

    public void setOutlineColor(NvsColor nvsColor, int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutlineColor(this.m_internalObject, nvsColor, i2);
    }

    public void setOutlineWidth(float f2, int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutlineWidth(this.m_internalObject, f2, i2);
    }

    public void setPanoramicRotation(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPanoramicRotation(this.m_internalObject, f2);
    }

    public void setPanoramicScaleX(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPanoramicScaleX(this.m_internalObject, f2);
    }

    public void setPanoramicScaleY(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPanoramicScaleY(this.m_internalObject, f2);
    }

    public void setPolarAngleRange(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPolarAngleRange(this.m_internalObject, f2);
    }

    public void setRotationZ(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRotationZ(this.m_internalObject, f2);
    }

    public void setScaleX(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetScaleX(this.m_internalObject, f2);
    }

    public void setScaleY(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetScaleY(this.m_internalObject, f2);
    }

    public void setText(int i2, String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetText(this.m_internalObject, i2, str);
    }

    public void setTextColor(int i2, NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextColor(this.m_internalObject, i2, nvsColor);
    }

    public void setVideoResolution(NvsVideoResolution nvsVideoResolution) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetVideoResolution(this.m_internalObject, nvsVideoResolution);
    }

    public void setWeight(int i2, int i3) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetWeight(this.m_internalObject, i2, i3);
    }

    public void setZValue(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetZValue(this.m_internalObject, f2);
    }

    public void translateCaption(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeTranslateCaption(this.m_internalObject, pointF);
    }
}
