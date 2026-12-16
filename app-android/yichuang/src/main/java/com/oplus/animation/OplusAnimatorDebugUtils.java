package com.oplus.animation;

import android.animation.ValueAnimator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusAnimatorDebugUtils {
    public static final int INFORMATION_TYPE_FRAME_TIMES = 0;

    private OplusAnimatorDebugUtils() {
    }

    public static void setAnimatorDebug(Object animator, boolean animatorDebug) {
        try {
            if (animator instanceof ValueAnimator) {
                ((ValueAnimator) animator).getAnimatorWrapper().getAnimationMonitorExt().setAnimatorDebug(animatorDebug);
            }
            if (animator instanceof com.android.internal.dynamicanimation.animation.DynamicAnimation) {
                ((com.android.internal.dynamicanimation.animation.DynamicAnimation) animator).getAnimatorWrapper().getAnimationMonitorExt().setAnimatorDebug(animatorDebug);
            }
            if (animator instanceof DynamicAnimation) {
                ((DynamicAnimation) animator).getAnimationMonitorExt().setAnimatorDebug(animatorDebug);
            }
        } catch (Exception e) {
        }
    }

    public static String getAnimatorDebugInformation(Object animator, int type) {
        try {
            if (animator instanceof ValueAnimator) {
                return ((ValueAnimator) animator).getAnimatorWrapper().getAnimationMonitorExt().getAnimatorDebugInformation(type);
            }
            if (animator instanceof com.android.internal.dynamicanimation.animation.DynamicAnimation) {
                return ((com.android.internal.dynamicanimation.animation.DynamicAnimation) animator).getAnimatorWrapper().getAnimationMonitorExt().getAnimatorDebugInformation(type);
            }
            if (animator instanceof DynamicAnimation) {
                return ((DynamicAnimation) animator).getAnimationMonitorExt().getAnimatorDebugInformation(type);
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }
}
