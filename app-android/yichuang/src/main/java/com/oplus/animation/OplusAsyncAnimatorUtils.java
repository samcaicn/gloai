package com.oplus.animation;

import android.graphics.OplusRenderEffectHelper;
import android.graphics.Rect;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.view.OplusRenderNodeAnimator;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusAsyncAnimatorUtils {
    private OplusAsyncAnimatorUtils() {
    }

    public static boolean setAlpha(View view, float alpha) {
        return OplusRenderNodeAnimator.nSetAlpha(view.getViewWrapper().getRenderNode().mNativeRenderNode, alpha);
    }

    public static boolean setAlpha(RenderNode renderNode, float alpha) {
        return OplusRenderNodeAnimator.nSetAlpha(renderNode.mNativeRenderNode, alpha);
    }

    public static boolean setTranslationX(View view, float translationX) {
        return OplusRenderNodeAnimator.nSetTranslationX(view.getViewWrapper().getRenderNode().mNativeRenderNode, translationX);
    }

    public static boolean setTranslationY(View view, float translationY) {
        return OplusRenderNodeAnimator.nSetTranslationY(view.getViewWrapper().getRenderNode().mNativeRenderNode, translationY);
    }

    public static boolean setTranslationZ(View view, float translationZ) {
        return OplusRenderNodeAnimator.nSetTranslationZ(view.getViewWrapper().getRenderNode().mNativeRenderNode, translationZ);
    }

    public static boolean setRotation(View view, float rotation) {
        return OplusRenderNodeAnimator.nSetRotation(view.getViewWrapper().getRenderNode().mNativeRenderNode, rotation);
    }

    public static boolean setRotationX(View view, float rotationX) {
        return OplusRenderNodeAnimator.nSetRotationX(view.getViewWrapper().getRenderNode().mNativeRenderNode, rotationX);
    }

    public static boolean setRotationY(View view, float rotationY) {
        return OplusRenderNodeAnimator.nSetRotationY(view.getViewWrapper().getRenderNode().mNativeRenderNode, rotationY);
    }

    public static boolean setScaleX(View view, float scaleX) {
        return OplusRenderNodeAnimator.nSetScaleX(view.getViewWrapper().getRenderNode().mNativeRenderNode, scaleX);
    }

    public static boolean setScaleY(View view, float scaleY) {
        return OplusRenderNodeAnimator.nSetScaleY(view.getViewWrapper().getRenderNode().mNativeRenderNode, scaleY);
    }

    public static boolean setLeftTopRightBottom(View view, int left, int top, int right, int bottom) {
        return OplusRenderNodeAnimator.nSetLeftTopRightBottom(view.getViewWrapper().getRenderNode().mNativeRenderNode, left, top, right, bottom);
    }

    public static boolean offsetTopAndBottom(View view, int offset) {
        return OplusRenderNodeAnimator.nOffsetTopAndBottom(view.getViewWrapper().getRenderNode().mNativeRenderNode, offset);
    }

    public static boolean offsetLeftAndRight(View view, int offset) {
        return OplusRenderNodeAnimator.nOffsetLeftAndRight(view.getViewWrapper().getRenderNode().mNativeRenderNode, offset);
    }

    public static boolean setClipToBounds(View view, boolean clipToBounds) {
        return OplusRenderNodeAnimator.nSetClipToBounds(view.getViewWrapper().getRenderNode().mNativeRenderNode, clipToBounds);
    }

    public static boolean setClipRect(View view, Rect rect) {
        if (rect == null) {
            return OplusRenderNodeAnimator.nSetClipBoundsEmpty(view.getViewWrapper().getRenderNode().mNativeRenderNode);
        }
        return OplusRenderNodeAnimator.nSetClipBounds(view.getViewWrapper().getRenderNode().mNativeRenderNode, rect.left, rect.top, rect.right, rect.bottom);
    }

    public static boolean setOutlineRoundRect(View view, Rect rect, float radius, float alpha) {
        return OplusRenderNodeAnimator.nSetOutlineRoundRect(view.getViewWrapper().getRenderNode().mNativeRenderNode, rect.left, rect.top, rect.right, rect.bottom, radius, alpha);
    }

    public static boolean setOutlineSmoothRoundRect(View view, Rect rect, float radius, float alpha, float weight) {
        return OplusRenderNodeAnimator.nSetOutlineSmoothRoundRect(view.getViewWrapper().getRenderNode().mNativeRenderNode, rect.left, rect.top, rect.right, rect.bottom, radius, alpha, true, weight);
    }

    public static boolean setOutlineNone(View view) {
        return OplusRenderNodeAnimator.nSetOutlineNone(view.getViewWrapper().getRenderNode().mNativeRenderNode);
    }

    public static boolean setRenderEffect(View view, RenderEffect renderEffect) {
        return OplusRenderNodeAnimator.nSetRenderEffect(view.getViewWrapper().getRenderNode().mNativeRenderNode, OplusRenderEffectHelper.getNativeInstance(renderEffect));
    }

    public static boolean setElevation(View view, float elevation) {
        return OplusRenderNodeAnimator.nSetElevation(view.getViewWrapper().getRenderNode().mNativeRenderNode, elevation);
    }

    public static boolean setBackgroundRenderEffect(View view, RenderEffect renderEffect) {
        return OplusRenderNodeAnimator.nSetBackgroundRenderEffect(view.getViewWrapper().getRenderNode().mNativeRenderNode, OplusRenderEffectHelper.getNativeInstance(renderEffect));
    }

    public static boolean setOutlineSpotShadowColor(View view, int color) {
        return OplusRenderNodeAnimator.nSetSpotShadowColor(view.getViewWrapper().getRenderNode().mNativeRenderNode, color);
    }
}
