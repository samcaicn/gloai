package com.meicam.sdk;

import android.graphics.PointF;
import android.graphics.RectF;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NvsCaption extends NvsFx {
    public static final int BOUNDING_TYPE_FRAME = 2;
    public static final int BOUNDING_TYPE_TEXT = 0;
    public static final int BOUNDING_TYPE_TEXT_FRAME = 1;
    public static final int BOUNDING_TYPE_TEXT_ORIGIN_FRAME = 3;
    public static final int BOUNDING_TYPE_TYPOGRAPHIC_FRAME_TEXT = 5;
    public static final int BOUNDING_TYPE_TYPOGRAPHIC_TEXT = 4;
    public static final int DEFAULT_CATEGORY = 0;
    public static final int LETTER_SPACING_TYPE_ABSOLUTE = 1;
    public static final int LETTER_SPACING_TYPE_PERCENTAGE = 0;
    public static final int NOT_USE_ASSET_DEFAULT_PARAM = 1;
    public static final int ROLE_IN_THEME_GENERAL = 0;
    public static final int ROLE_IN_THEME_TITLE = 1;
    public static final int ROLE_IN_THEME_TRAILER = 2;
    public static final int TEXT_ALIGNMENT_BOTTOM = 4;
    public static final int TEXT_ALIGNMENT_CENTER = 1;
    public static final int TEXT_ALIGNMENT_LEFT = 0;
    public static final int TEXT_ALIGNMENT_RIGHT = 2;
    public static final int TEXT_ALIGNMENT_TOP = 3;
    public static final int TEXT_ALIGNMENT_VCENTER = 5;
    public static final int THEME_CATEGORY = 2;
    public static final int USER_CATEGORY = 1;
    public static final int USE_ASSET_DEFAULT_PARAM = 0;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class MotionParameters {
        public float anchorX = 0.0f;
        public float anchorY = 0.0f;
        public float scaleX = 1.0f;
        public float scaleY = 1.0f;
        public float rotationZ = 0.0f;
        public float transX = 0.0f;
        public float transY = 0.0f;
    }

    private native boolean nativeApplyCaptionAnimation(long j2, String str);

    private native boolean nativeApplyCaptionContext(long j2, String str);

    private native boolean nativeApplyCaptionInAnimation(long j2, String str);

    private native boolean nativeApplyCaptionOutAnimation(long j2, String str);

    private native boolean nativeApplyCaptionRenderer(long j2, String str);

    private native boolean nativeApplyCaptionStyle(long j2, String str, int i2);

    private native PointF nativeGetAnchorPoint(long j2);

    private native int nativeGetAnimationPeroid(long j2);

    private native NvsColor nativeGetBackgroundColor(long j2);

    private native float nativeGetBackgroundRadius(long j2);

    private native boolean nativeGetBold(long j2);

    private native float nativeGetBoundaryPaddingRatio(long j2);

    private native List<PointF> nativeGetBoundingRectangleVertices(long j2);

    private native String nativeGetCaptionAnimationPackageId(long j2);

    private native List<PointF> nativeGetCaptionBoundingVertices(long j2, int i2, MotionParameters motionParameters);

    private native String nativeGetCaptionContextPackageId(long j2);

    private native String nativeGetCaptionInAnimationPackageId(long j2);

    private native String nativeGetCaptionOutAnimationPackageId(long j2);

    private native String nativeGetCaptionRendererPackageId(long j2);

    private native String nativeGetCaptionStylePackageId(long j2);

    private native PointF nativeGetCaptionTranslation(long j2);

    private native int nativeGetCategory(long j2);

    private native float nativeGetCenterAzimuthAngle(long j2);

    private native float nativeGetCenterPolarAngle(long j2);

    private native int nativeGetComplexRenderLayerCount(long j2);

    private native float nativeGetComplexRenderLayerOpacity(long j2, int i2);

    private native NvsColor nativeGetComplexRenderLayerOutlineColor(long j2, int i2);

    private native float nativeGetComplexRenderLayerOutlineWidth(long j2, int i2);

    private native NvsControlPointPair nativeGetControlPoint(long j2, String str);

    private native boolean nativeGetDisableElegantTextHeight(long j2);

    private native boolean nativeGetDrawOutline(long j2);

    private native boolean nativeGetDrawShadow(long j2);

    private native String nativeGetFontFamily(long j2);

    private native String nativeGetFontFilePath(long j2);

    private native float nativeGetFontSize(long j2);

    private native int nativeGetInAnimationDuration(long j2);

    private native boolean nativeGetItalic(long j2);

    private native float nativeGetLetterSpacing(long j2);

    private native int nativeGetLetterSpacingType(long j2);

    private native float nativeGetLineSpacing(long j2);

    private native float nativeGetOpacity(long j2);

    private native float nativeGetOrthoAngleRange(long j2);

    private native int nativeGetOutAnimationDuration(long j2);

    private native NvsColor nativeGetOutlineColor(long j2);

    private native float nativeGetOutlineWidth(long j2);

    private native float nativeGetPanoramicRotationAngle(long j2);

    private native float nativeGetPanoramicScaleX(long j2);

    private native float nativeGetPanoramicScaleY(long j2);

    private native float nativeGetPolarAngleRange(long j2);

    private native int nativeGetRoleInTheme(long j2);

    private native float nativeGetRotationZ(long j2);

    private native float nativeGetScaleX(long j2);

    private native float nativeGetScaleY(long j2);

    private native NvsColor nativeGetSecondaryColor(long j2);

    private native NvsColor nativeGetSecondaryOutlineColor(long j2);

    private native NvsColor nativeGetShadowColor(long j2);

    private native float nativeGetShadowFeather(long j2);

    private native PointF nativeGetShadowOffset(long j2);

    private native boolean nativeGetStrikeOut(long j2);

    private native String nativeGetText(long j2);

    private native int nativeGetTextAlignment(long j2);

    private native RectF nativeGetTextBoundingRect(long j2);

    private native float nativeGetTextCenterAzimuthAngle(long j2);

    private native float nativeGetTextCenterPolarAngle(long j2);

    private native NvsColor nativeGetTextColor(long j2);

    private native NvsCaptionTextLayout nativeGetTextLayout(long j2);

    private native float nativeGetTextOrthoAngleRange(long j2);

    private native float nativeGetTextPolarAngleRange(long j2);

    private native List<NvsCaptionSpan> nativeGetTextSpanList(long j2);

    private native int nativeGetTextVerticalAlignment(long j2);

    private native boolean nativeGetUnderline(long j2);

    private native boolean nativeGetVerticalLayout(long j2);

    private native int nativeGetWeight(long j2);

    private native float nativeGetZValue(long j2);

    private native boolean nativeHasOutlineLayerInComplexRender(long j2, int i2);

    private native boolean nativeIsFrameCaption(long j2);

    private native boolean nativeIsModular(long j2);

    private native boolean nativeIsPanoramic(long j2);

    private native boolean nativeIsRecordingUserOperation(long j2);

    private native void nativeRotateCaption(long j2, float f2, PointF pointF);

    private native void nativeScaleCaption(long j2, float f2, PointF pointF);

    private native void nativeSetAnchorPoint(long j2, PointF pointF);

    private native void nativeSetAnimationPeroid(long j2, int i2);

    private native void nativeSetBackgroundColor(long j2, NvsColor nvsColor);

    private native void nativeSetBackgroundRadius(long j2, float f2);

    private native void nativeSetBold(long j2, boolean z);

    private native void nativeSetBoundaryPaddingRatio(long j2, float f2);

    private native void nativeSetCaptionTranslation(long j2, PointF pointF);

    private native void nativeSetCenterAzimuthAngle(long j2, float f2);

    private native void nativeSetCenterPolarAngle(long j2, float f2);

    private native boolean nativeSetComplexRenderLayerOpacity(long j2, int i2, float f2);

    private native boolean nativeSetComplexRenderLayerOutlineColor(long j2, int i2, NvsColor nvsColor);

    private native boolean nativeSetComplexRenderLayerOutlineWidth(long j2, int i2, float f2);

    private native boolean nativeSetControlPoint(long j2, String str, NvsControlPointPair nvsControlPointPair);

    private native void nativeSetCurrentKeyFrameTime(long j2, long j3);

    private native void nativeSetDisableElegantTextHeight(long j2, boolean z);

    private native void nativeSetDrawOutline(long j2, boolean z);

    private native void nativeSetDrawShadow(long j2, boolean z);

    private native void nativeSetFontByFilePath(long j2, String str);

    private native void nativeSetFontFamily(long j2, String str);

    private native void nativeSetFontSize(long j2, float f2);

    private native void nativeSetFrameCaptionMaxFontSize(long j2, float f2);

    private native void nativeSetInAnimationDuration(long j2, int i2);

    private native void nativeSetItalic(long j2, boolean z);

    private native void nativeSetLetterSpacing(long j2, float f2);

    private native void nativeSetLetterSpacingType(long j2, int i2);

    private native void nativeSetLineSpacing(long j2, float f2);

    private native void nativeSetOpacity(long j2, float f2);

    private native void nativeSetOutAnimationDuration(long j2, int i2);

    private native void nativeSetOutlineColor(long j2, NvsColor nvsColor, boolean z);

    private native void nativeSetOutlineWidth(long j2, float f2);

    private native void nativeSetPanoramicRotationAngle(long j2, float f2);

    private native void nativeSetPanoramicScaleX(long j2, float f2);

    private native void nativeSetPanoramicScaleY(long j2, float f2);

    private native void nativeSetPolarAngleRange(long j2, float f2);

    private native void nativeSetRecordingUserOperation(long j2, boolean z);

    private native void nativeSetRotationZ(long j2, float f2);

    private native void nativeSetScaleX(long j2, float f2);

    private native void nativeSetScaleY(long j2, float f2);

    private native void nativeSetSecondaryColor(long j2, NvsColor nvsColor);

    private native void nativeSetSecondaryOutlineColor(long j2, NvsColor nvsColor);

    private native void nativeSetShadowColor(long j2, NvsColor nvsColor);

    private native void nativeSetShadowFeather(long j2, float f2);

    private native void nativeSetShadowOffset(long j2, PointF pointF);

    private native void nativeSetStrikeOut(long j2, boolean z);

    private native void nativeSetText(long j2, String str);

    private native void nativeSetTextAlignment(long j2, int i2);

    private native void nativeSetTextColor(long j2, NvsColor nvsColor, boolean z);

    private native void nativeSetTextFrameOriginRect(long j2, RectF rectF);

    private native void nativeSetTextSpanList(long j2, List<NvsCaptionSpan> list);

    private native void nativeSetTextVerticalAlignment(long j2, int i2);

    private native void nativeSetUnderline(long j2, boolean z);

    private native void nativeSetVerticalLayout(long j2, boolean z);

    private native void nativeSetWeight(long j2, int i2);

    private native void nativeSetZValue(long j2, float f2);

    private native void nativeTranslateCaption(long j2, PointF pointF);

    public boolean applyCaptionStyle(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionStyle(this.m_internalObject, str, 1);
    }

    public boolean applyCaptionStyle(String str, int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionStyle(this.m_internalObject, str, i2);
    }

    public boolean applyModularCaptionAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionAnimation(this.m_internalObject, str);
    }

    public boolean applyModularCaptionContext(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionContext(this.m_internalObject, str);
    }

    public boolean applyModularCaptionInAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionInAnimation(this.m_internalObject, str);
    }

    public boolean applyModularCaptionOutAnimation(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionOutAnimation(this.m_internalObject, str);
    }

    public boolean applyModularCaptionRenderer(String str) {
        NvsUtils.checkFunctionInMainThread();
        return nativeApplyCaptionRenderer(this.m_internalObject, str);
    }

    public PointF getAnchorPoint() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnchorPoint(this.m_internalObject);
    }

    public NvsColor getBackgroundColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBackgroundColor(this.m_internalObject);
    }

    public float getBackgroundRadius() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBackgroundRadius(this.m_internalObject);
    }

    public boolean getBold() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBold(this.m_internalObject);
    }

    public float getBoundaryPaddingRatio() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBoundaryPaddingRatio(this.m_internalObject);
    }

    public List<PointF> getBoundingRectangleVertices() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetBoundingRectangleVertices(this.m_internalObject);
    }

    public List<PointF> getCaptionBoundingVertices(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionBoundingVertices(this.m_internalObject, i2, null);
    }

    public List<PointF> getCaptionBoundingVertices(int i2, MotionParameters motionParameters) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionBoundingVertices(this.m_internalObject, i2, motionParameters);
    }

    public String getCaptionStylePackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionStylePackageId(this.m_internalObject);
    }

    public PointF getCaptionTranslation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionTranslation(this.m_internalObject);
    }

    public int getCategory() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCategory(this.m_internalObject);
    }

    public float getCenterAzimuthAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterAzimuthAngle(this.m_internalObject);
    }

    public float getCenterPolarAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCenterPolarAngle(this.m_internalObject);
    }

    public int getComplexRenderLayerCount() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetComplexRenderLayerCount(this.m_internalObject);
    }

    public float getComplexRenderLayerOpacity(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetComplexRenderLayerOpacity(this.m_internalObject, i2);
    }

    public NvsColor getComplexRenderLayerOutlineColor(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetComplexRenderLayerOutlineColor(this.m_internalObject, i2);
    }

    public float getComplexRenderLayerOutlineWidth(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetComplexRenderLayerOutlineWidth(this.m_internalObject, i2);
    }

    public NvsControlPointPair getControlPoint(String str) {
        return nativeGetControlPoint(getInternalObject(), str);
    }

    public boolean getDisableElegantTextHeight() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDisableElegantTextHeight(this.m_internalObject);
    }

    public boolean getDrawOutline() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDrawOutline(this.m_internalObject);
    }

    public boolean getDrawShadow() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetDrawShadow(this.m_internalObject);
    }

    public String getFontFamily() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFontFamily(this.m_internalObject);
    }

    public String getFontFilePath() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFontFilePath(this.m_internalObject);
    }

    public float getFontSize() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetFontSize(this.m_internalObject);
    }

    public boolean getItalic() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetItalic(this.m_internalObject);
    }

    public float getLetterSpacing() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLetterSpacing(this.m_internalObject);
    }

    public int getLetterSpacingType() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLetterSpacingType(this.m_internalObject);
    }

    public float getLineSpacing() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetLineSpacing(this.m_internalObject);
    }

    public String getModularCaptionAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionAnimationPackageId(this.m_internalObject);
    }

    public int getModularCaptionAnimationPeroid() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetAnimationPeroid(this.m_internalObject);
    }

    public String getModularCaptionContextPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionContextPackageId(this.m_internalObject);
    }

    public int getModularCaptionInAnimationDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetInAnimationDuration(this.m_internalObject);
    }

    public String getModularCaptionInAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionInAnimationPackageId(this.m_internalObject);
    }

    public int getModularCaptionOutAnimationDuration() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutAnimationDuration(this.m_internalObject);
    }

    public String getModularCaptionOutAnimationPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionOutAnimationPackageId(this.m_internalObject);
    }

    public String getModularCaptionRendererPackageId() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetCaptionRendererPackageId(this.m_internalObject);
    }

    public float getOpacity() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOpacity(this.m_internalObject);
    }

    public float getOrthoAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOrthoAngleRange(this.m_internalObject);
    }

    public NvsColor getOutlineColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutlineColor(this.m_internalObject);
    }

    public float getOutlineWidth() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetOutlineWidth(this.m_internalObject);
    }

    public float getPanoramicRotation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicRotationAngle(this.m_internalObject);
    }

    public float getPanoramicScaleX() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicScaleX(this.m_internalObject);
    }

    public float getPanoramicScaleY() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPanoramicScaleY(this.m_internalObject);
    }

    public float getPolarAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetPolarAngleRange(this.m_internalObject);
    }

    public int getRoleInTheme() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetRoleInTheme(this.m_internalObject);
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

    public NvsColor getSecondaryColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSecondaryColor(this.m_internalObject);
    }

    public NvsColor getSecondaryOutlineColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetSecondaryOutlineColor(this.m_internalObject);
    }

    public NvsColor getShadowColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetShadowColor(this.m_internalObject);
    }

    public float getShadowFeather() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetShadowFeather(this.m_internalObject);
    }

    public PointF getShadowOffset() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetShadowOffset(this.m_internalObject);
    }

    public boolean getStrikeOut() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetStrikeOut(this.m_internalObject);
    }

    public String getText() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetText(this.m_internalObject);
    }

    public int getTextAlignment() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextAlignment(this.m_internalObject);
    }

    public RectF getTextBoundingRect() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextBoundingRect(this.m_internalObject);
    }

    public float getTextCenterAzimuthAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextCenterAzimuthAngle(this.m_internalObject);
    }

    public float getTextCenterPolarAngle() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextCenterPolarAngle(this.m_internalObject);
    }

    public NvsColor getTextColor() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextColor(this.m_internalObject);
    }

    public NvsCaptionTextLayout getTextLayout() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextLayout(this.m_internalObject);
    }

    public float getTextOrthoAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextOrthoAngleRange(this.m_internalObject);
    }

    public float getTextPolarAngleRange() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextPolarAngleRange(this.m_internalObject);
    }

    public List<NvsCaptionSpan> getTextSpanList() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextSpanList(this.m_internalObject);
    }

    public int getTextVerticalAlignment() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetTextVerticalAlignment(this.m_internalObject);
    }

    public boolean getUnderline() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetUnderline(this.m_internalObject);
    }

    public boolean getVerticalLayout() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetVerticalLayout(this.m_internalObject);
    }

    public int getWeight() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetWeight(this.m_internalObject);
    }

    public float getZValue() {
        NvsUtils.checkFunctionInMainThread();
        return nativeGetZValue(this.m_internalObject);
    }

    public boolean hasOutlineLayerInComplexRender(int i2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeHasOutlineLayerInComplexRender(this.m_internalObject, i2);
    }

    public boolean isFrameCaption() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsFrameCaption(this.m_internalObject);
    }

    public boolean isModular() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsModular(this.m_internalObject);
    }

    public boolean isPanoramic() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsPanoramic(this.m_internalObject);
    }

    public boolean isRecordingUserOperation() {
        NvsUtils.checkFunctionInMainThread();
        return nativeIsRecordingUserOperation(this.m_internalObject);
    }

    public void resetOutlineColorState() {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutlineColor(this.m_internalObject, null, true);
    }

    public void resetTextColorState() {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextColor(this.m_internalObject, null, true);
    }

    public void rotateCaption(float f2) {
        NvsUtils.checkFunctionInMainThread();
        RectF textBoundingRect = getTextBoundingRect();
        rotateCaption(f2, new PointF((textBoundingRect.left + textBoundingRect.right) / 2.0f, (textBoundingRect.f7041top + textBoundingRect.bottom) / 2.0f));
    }

    public void rotateCaption(float f2, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeRotateCaption(this.m_internalObject, f2, pointF);
    }

    public void scaleCaption(float f2, PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeScaleCaption(this.m_internalObject, f2, pointF);
    }

    public void setAnchorPoint(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAnchorPoint(this.m_internalObject, pointF);
    }

    public void setBackgroundColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBackgroundColor(this.m_internalObject, nvsColor);
    }

    public void setBackgroundRadius(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBackgroundRadius(this.m_internalObject, f2);
    }

    public void setBold(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBold(this.m_internalObject, z);
    }

    public void setBoundaryPaddingRatio(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetBoundaryPaddingRatio(this.m_internalObject, f2);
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

    public boolean setComplexRenderLayerOpacity(int i2, float f2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetComplexRenderLayerOpacity(this.m_internalObject, i2, f2);
    }

    public boolean setComplexRenderLayerOutlineColor(int i2, NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetComplexRenderLayerOutlineColor(this.m_internalObject, i2, nvsColor);
    }

    public boolean setComplexRenderLayerOutlineWidth(int i2, float f2) {
        NvsUtils.checkFunctionInMainThread();
        return nativeSetComplexRenderLayerOutlineWidth(this.m_internalObject, i2, f2);
    }

    public boolean setControlPoint(String str, NvsControlPointPair nvsControlPointPair) {
        return nativeSetControlPoint(getInternalObject(), str, nvsControlPointPair);
    }

    public void setCurrentKeyFrameTime(long j2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetCurrentKeyFrameTime(this.m_internalObject, j2);
    }

    public void setDisableElegantTextHeight(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDisableElegantTextHeight(this.m_internalObject, z);
    }

    public void setDrawOutline(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDrawOutline(this.m_internalObject, z);
    }

    public void setDrawShadow(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetDrawShadow(this.m_internalObject, z);
    }

    public void setFontByFilePath(String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFontByFilePath(this.m_internalObject, str);
    }

    public void setFontFamily(String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFontFamily(this.m_internalObject, str);
    }

    public void setFontSize(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFontSize(this.m_internalObject, f2);
    }

    public void setFrameCaptionMaxFontSize(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetFrameCaptionMaxFontSize(this.m_internalObject, f2);
    }

    public void setItalic(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetItalic(this.m_internalObject, z);
    }

    public void setLetterSpacing(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetLetterSpacing(this.m_internalObject, f2);
    }

    public void setLetterSpacingType(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetLetterSpacingType(this.m_internalObject, i2);
    }

    public void setLineSpacing(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetLineSpacing(this.m_internalObject, f2);
    }

    public void setModularCaptionAnimationPeroid(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetAnimationPeroid(this.m_internalObject, i2);
    }

    public void setModularCaptionInAnimationDuration(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetInAnimationDuration(this.m_internalObject, i2);
    }

    public void setModularCaptionOutAnimationDuration(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutAnimationDuration(this.m_internalObject, i2);
    }

    public void setOpacity(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOpacity(this.m_internalObject, f2);
    }

    public void setOutlineColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutlineColor(this.m_internalObject, nvsColor, false);
    }

    public void setOutlineWidth(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetOutlineWidth(this.m_internalObject, f2);
    }

    public void setPanoramicRotation(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetPanoramicRotationAngle(this.m_internalObject, f2);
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

    public void setRecordingUserOperation(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetRecordingUserOperation(this.m_internalObject, z);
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

    public void setSecondaryColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSecondaryColor(this.m_internalObject, nvsColor);
    }

    public void setSecondaryOutlineColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetSecondaryOutlineColor(this.m_internalObject, nvsColor);
    }

    public void setShadowColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetShadowColor(this.m_internalObject, nvsColor);
    }

    public void setShadowFeather(float f2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetShadowFeather(this.m_internalObject, f2);
    }

    public void setShadowOffset(PointF pointF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetShadowOffset(this.m_internalObject, pointF);
    }

    public void setStrikeOut(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetStrikeOut(this.m_internalObject, z);
    }

    public void setText(String str) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetText(this.m_internalObject, str);
    }

    public void setTextAlignment(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextAlignment(this.m_internalObject, i2);
    }

    public void setTextColor(NvsColor nvsColor) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextColor(this.m_internalObject, nvsColor, false);
    }

    public void setTextFrameOriginRect(RectF rectF) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextFrameOriginRect(this.m_internalObject, rectF);
    }

    public void setTextSpanList(List<NvsCaptionSpan> list) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextSpanList(this.m_internalObject, list);
    }

    public void setTextVerticalAlignment(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetTextVerticalAlignment(this.m_internalObject, i2);
    }

    public void setUnderline(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetUnderline(this.m_internalObject, z);
    }

    public void setVerticalLayout(boolean z) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetVerticalLayout(this.m_internalObject, z);
    }

    public void setWeight(int i2) {
        NvsUtils.checkFunctionInMainThread();
        nativeSetWeight(this.m_internalObject, i2);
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
