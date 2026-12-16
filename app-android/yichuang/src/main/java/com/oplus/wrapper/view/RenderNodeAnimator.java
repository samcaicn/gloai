package com.oplus.wrapper.view;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.CanvasProperty;
import android.graphics.Paint;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RenderNodeAnimator {
    private final android.view.RenderNodeAnimator mRenderNodeAnimator;

    public RenderNodeAnimator(int property, float finalValue) {
        this.mRenderNodeAnimator = new android.view.RenderNodeAnimator(property, finalValue);
    }

    public RenderNodeAnimator(CanvasProperty<Paint> property, int paintField, float finalValue) {
        this.mRenderNodeAnimator = new android.view.RenderNodeAnimator(property, paintField, finalValue);
    }

    public Animator getRenderNodeAnimator() {
        return this.mRenderNodeAnimator;
    }

    public void setInterpolator(TimeInterpolator interpolator) {
        this.mRenderNodeAnimator.setInterpolator(interpolator);
    }

    public void addListener(Animator.AnimatorListener listener) {
        this.mRenderNodeAnimator.addListener(listener);
    }

    public void setTarget(android.view.View view) {
        this.mRenderNodeAnimator.setTarget(view);
    }

    public RenderNodeAnimator setDuration(long duration) {
        this.mRenderNodeAnimator.setDuration(duration);
        return this;
    }

    public void start() {
        this.mRenderNodeAnimator.start();
    }
}
