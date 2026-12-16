package com.meicam.sdk;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsAnimatedSticker extends NvsFx {
    private native boolean nativeApplyAnimatedStickerInAnimation(long j2, String str);

    private native boolean nativeApplyAnimatedStickerOutAnimation(long j2, String str);

    private native boolean nativeApplyAnimatedStickerPeriodAnimation(long j2, String str);

    private native void nativeEnableSeparateProgressMode(long j2, boolean z);

    private native String nativeGetAnimatedStickerInAnimationPackageId(long j2);

    private native String nativeGetAnimatedStickerOutAnimationPackageId(long j2);

    private native String nativeGetAnimatedStickerPackageId(long j2);

    private native String nativeGetAnimatedStickerPeriodAnimationPackageId(long j2);

    private native int nativeGetAnimationPeriod(long j2);

    private native List<PointF> nativeGetBoundingRectangleVertices(long j2);

    private native float nativeGetCenterAzimuthAngle(long j2);

    private native float nativeGetCenterPolarAngle(long j2);

    private native NvsControlPointPair nativeGetControlPoint(long j2, String str);

    private native long nativeGetDefaultDuration(long j2);

    private native boolean nativeGetHorizontalFlip(long j2);

    private native int nativeGetInAnimationDuration(long j2);

    private native float nativeGetOpacity(long j2);

    private native RectF nativeGetOriginalBoundingRect(long j2);

    private native float nativeGetOrthoAngleRange(long j2);

    private native int nativeGetOutAnimationDuration(long j2);

    private native float nativeGetPolarAngleRange(long j2);

    private native float nativeGetRotationZ(long j2);

    private native float nativeGetScale(long j2);

    private native float nativeGetSeperatedScaleX(long j2);

    private native float nativeGetSeperatedScaleY(long j2);

    private native PointF nativeGetTranslation(long j2);

    private native boolean nativeGetVerticalFlip(long j2);

    private native NvsVolume nativeGetVolumeGain(long j2);

    private native float nativeGetZValue(long j2);

    private native boolean nativeHasAudio(long j2);

    private native boolean nativeIsPanoramic(long j2);

    private native boolean nativeIsSeparateProgressModeEnabled(long j2);

    private native void nativeRotateAnimatedSticker(long j2, float f2, PointF pointF);

    private native void nativeScaleAnimatedSticker(long j2, float f2, PointF pointF);

    private native void nativeSetAnimationPeriod(long j2, int i2);

    private native void nativeSetCenterAzimuthAngle(long j2, float f2);

    private native void nativeSetCenterPolarAngle(long j2, float f2);

    private native boolean nativeSetControlPoint(long j2, String str, NvsControlPointPair nvsControlPointPair);

    private native void nativeSetCurrentKeyFrameTime(long j2, long j3);

    private native void nativeSetHorizontalFlip(long j2, boolean z);

    private native void nativeSetInAnimationDuration(long j2, int i2);

    private native void nativeSetOpacity(long j2, float f2);

    private native void nativeSetOutAnimationDuration(long j2, int i2);

    private native void nativeSetPolarAngleRange(long j2, float f2);

    private native void nativeSetRotationZ(long j2, float f2);

    private native void nativeSetScale(long j2, float f2);

    private native void nativeSetSeperatedScaleX(long j2, float f2);

    private native void nativeSetSeperatedScaleY(long j2, float f2);

    private native void nativeSetTranslation(long j2, PointF pointF);

    private native void nativeSetVerticalFlip(long j2, boolean z);

    private native void nativeSetVolumeGain(long j2, float f2, float f3);

    private native void nativeSetZValue(long j2, float f2);

    private native void nativeTranslateAnimatedSticker(long j2, PointF pointF);

    public boolean applyAnimatedStickerInAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyAnimatedStickerInAnimation(this.m_internalObject, str);
    }

    public boolean applyAnimatedStickerOutAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyAnimatedStickerOutAnimation(this.m_internalObject, str);
    }

    public boolean applyAnimatedStickerPeriodAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyAnimatedStickerPeriodAnimation(this.m_internalObject, str);
    }

    public void enableSeparateProgressMode(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeEnableSeparateProgressMode(this.m_internalObject, z);
    }

    public int getAnimatedStickerAnimationPeriod() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimationPeriod(this.m_internalObject);
    }

    public int getAnimatedStickerInAnimationDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetInAnimationDuration(this.m_internalObject);
    }

    public String getAnimatedStickerInAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickerInAnimationPackageId(this.m_internalObject);
    }

    public int getAnimatedStickerOutAnimationDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutAnimationDuration(this.m_internalObject);
    }

    public String getAnimatedStickerOutAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickerOutAnimationPackageId(this.m_internalObject);
    }

    public String getAnimatedStickerPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickerPackageId(this.m_internalObject);
    }

    public String getAnimatedStickerPeriodAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimatedStickerPeriodAnimationPackageId(this.m_internalObject);
    }

    public List<PointF> getBoundingRectangleVertices() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBoundingRectangleVertices(this.m_internalObject);
    }

    public float getCenterAzimuthAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterAzimuthAngle(this.m_internalObject);
    }

    public float getCenterPolarAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterPolarAngle(this.m_internalObject);
    }

    public NvsControlPointPair getControlPoint(String str) {
        return nativeGetControlPoint(getInternalObject(), str);
    }

    public long getDefaultDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDefaultDuration(this.m_internalObject);
    }

    public boolean getHorizontalFlip() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetHorizontalFlip(this.m_internalObject);
    }

    public float getOpacity() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOpacity(this.m_internalObject);
    }

    public RectF getOriginalBoundingRect() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOriginalBoundingRect(this.m_internalObject);
    }

    public float getOrthoAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOrthoAngleRange(this.m_internalObject);
    }

    public float getPolarAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPolarAngleRange(this.m_internalObject);
    }

    public float getRotationZ() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRotationZ(this.m_internalObject);
    }

    public float getScale() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetScale(this.m_internalObject);
    }

    public float getSeperatedScaleX() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSeperatedScaleX(this.m_internalObject);
    }

    public float getSeperatedScaleY() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSeperatedScaleY(this.m_internalObject);
    }

    public PointF getTranslation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTranslation(this.m_internalObject);
    }

    public boolean getVerticalFlip() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVerticalFlip(this.m_internalObject);
    }

    public NvsVolume getVolumeGain() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVolumeGain(this.m_internalObject);
    }

    public float getZValue() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetZValue(this.m_internalObject);
    }

    public boolean hasAudio() {
        NvsUtils.checkFunctionInMainThread();
        return nativeHasAudio(this.m_internalObject);
    }

    public boolean isPanoramic() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsPanoramic(this.m_internalObject);
    }

    public boolean isSeparateProgressModeEnabled() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsSeparateProgressModeEnabled(this.m_internalObject);
    }

    public void rotateAnimatedSticker(float f2) {
        NvsUtils.checkFunctionInMainThread();
        List<PointF> boundingRectangleVertices = getBoundingRectangleVertices();
        PointF pointF = boundingRectangleVertices.get(0);
        float f3 = pointF.x;
        float f4 = pointF.y;
        float f5 = f3;
        float f6 = f5;
        float f7 = f4;
        for (int i2 = 1; i2 < 4; i2++) {
            PointF pointF2 = boundingRectangleVertices.get(i2);
            float f8 = pointF2.x;
            if (f8 < f5) {
                f5 = f8;
            } else if (f8 > f6) {
                f6 = f8;
            }
            float f9 = pointF2.y;
            if (f9 < f7) {
                f7 = f9;
            } else if (f9 > f4) {
                f4 = f9;
            }
        }
        rotateAnimatedSticker(f2, new PointF((f5 + f6) / 2.0f, (f4 + f7) / 2.0f));
    }

    public void rotateAnimatedSticker(float f2, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeRotateAnimatedSticker(this.m_internalObject, f2, pointF);
    }

    public void scaleAnimatedSticker(float f2, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeScaleAnimatedSticker(this.m_internalObject, f2, pointF);
    }

    public void setAnimatedStickerAnimationPeriod(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAnimationPeriod(this.m_internalObject, i2);
    }

    public void setAnimatedStickerInAnimationDuration(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetInAnimationDuration(this.m_internalObject, i2);
    }

    public void setAnimatedStickerOutAnimationDuration(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutAnimationDuration(this.m_internalObject, i2);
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

    public void setHorizontalFlip(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetHorizontalFlip(this.m_internalObject, z);
    }

    public void setOpacity(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOpacity(this.m_internalObject, f2);
    }

    public void setPolarAngleRange(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPolarAngleRange(this.m_internalObject, f2);
    }

    public void setRotationZ(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRotationZ(this.m_internalObject, f2);
    }

    public void setScale(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetScale(this.m_internalObject, f2);
    }

    public void setSeperatedScaleX(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSeperatedScaleX(this.m_internalObject, f2);
    }

    public void setSeperatedScaleY(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSeperatedScaleY(this.m_internalObject, f2);
    }

    public void setTranslation(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTranslation(this.m_internalObject, pointF);
    }

    public void setVerticalFlip(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetVerticalFlip(this.m_internalObject, z);
    }

    public void setVolumeGain(float f2, float f3) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetVolumeGain(this.m_internalObject, f2, f3);
    }

    public void setZValue(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetZValue(this.m_internalObject, f2);
    }

    public void translateAnimatedSticker(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeTranslateAnimatedSticker(this.m_internalObject, pointF);
    }
}
