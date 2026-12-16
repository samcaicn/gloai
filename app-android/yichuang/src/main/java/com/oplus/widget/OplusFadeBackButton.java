package com.oplus.widget;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.animation.OplusBezierInterpolator;
import android.widget.Button;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusFadeBackButton extends Button {
    private static final int TOUCH_END_DURATION = 300;
    private static final int TOUCH_START_DURATION = 200;
    private ValueAnimator mAnimator;
    private float mCurrentScale;
    private OplusBezierInterpolator mTouchEndInterpolator;
    private OplusBezierInterpolator mTouchStartInterpolator;

    public OplusFadeBackButton(Context context) {
        this(context, null);
    }

    public OplusFadeBackButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public OplusFadeBackButton(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mTouchStartInterpolator = new OplusBezierInterpolator(0.25d, 0.1d, 0.1d, 1.0d, true);
        this.mTouchEndInterpolator = new OplusBezierInterpolator(0.25d, 0.1d, 0.25d, 1.0d, true);
        this.mCurrentScale = 1.0f;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case 0:
                performTouchStartAnim();
                break;
            case 1:
            case 3:
                performTouchEndAnim();
                break;
        }
        return super.onTouchEvent(event);
    }

    private void performTouchStartAnim() {
        if (this.mAnimator != null && this.mAnimator.isRunning()) {
            this.mAnimator.cancel();
        }
        PropertyValuesHolder widthHolder = PropertyValuesHolder.ofFloat("scaleHolder", this.mCurrentScale, 0.9f);
        this.mAnimator = ValueAnimator.ofPropertyValuesHolder(widthHolder);
        this.mAnimator.setInterpolator(this.mTouchStartInterpolator);
        this.mAnimator.setDuration(200L);
        this.mAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.widget.OplusFadeBackButton$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                OplusFadeBackButton.this.lambda$performTouchStartAnim$0(valueAnimator);
            }
        });
        this.mAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performTouchStartAnim$0(ValueAnimator animation) {
        this.mCurrentScale = ((Float) animation.getAnimatedValue("scaleHolder")).floatValue();
        setScaleX(this.mCurrentScale);
        setScaleY(this.mCurrentScale);
    }

    private void performTouchEndAnim() {
        if (this.mAnimator != null && this.mAnimator.isRunning()) {
            this.mAnimator.cancel();
        }
        PropertyValuesHolder widthHolder = PropertyValuesHolder.ofFloat("scaleHolder", this.mCurrentScale, 1.0f);
        this.mAnimator = ValueAnimator.ofPropertyValuesHolder(widthHolder);
        this.mAnimator.setInterpolator(this.mTouchEndInterpolator);
        this.mAnimator.setDuration(300L);
        this.mAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.oplus.widget.OplusFadeBackButton$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                OplusFadeBackButton.this.lambda$performTouchEndAnim$1(valueAnimator);
            }
        });
        this.mAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performTouchEndAnim$1(ValueAnimator animation) {
        this.mCurrentScale = ((Float) animation.getAnimatedValue("scaleHolder")).floatValue();
        setScaleX(this.mCurrentScale);
        setScaleY(this.mCurrentScale);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mAnimator != null && this.mAnimator.isRunning()) {
            this.mAnimator.cancel();
            setScaleX(1.0f);
            setScaleY(1.0f);
        }
    }
}
