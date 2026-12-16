package com.oplus.dynamicframerate;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AnimationVelocityCalculator {
    AnimationVelocityCalculatorImpl mImpl;

    public AnimationVelocityCalculator(Animation animation) {
        this.mImpl = new AnimationVelocityCalculatorImpl(animation);
    }

    public AnimationVelocityCalculator(ValueAnimator animator) {
        this.mImpl = new AnimationVelocityCalculatorImpl(animator);
    }

    public float calculator(Rect rect, Transformation mCurrentTransformation) {
        return this.mImpl.calculator(rect, mCurrentTransformation);
    }

    public float calculator(int width, ValueAnimator valueAnimator) {
        return this.mImpl.calculator(width, valueAnimator);
    }

    public void setOnVelocityChangeListener(OnVelocityChangeListener onVelocityChangeListener) {
        this.mImpl.setOnVelocityChangeListener(onVelocityChangeListener);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public interface OnVelocityChangeListener {
        default void onVelocityChange(float v) {
        }
    }
}
