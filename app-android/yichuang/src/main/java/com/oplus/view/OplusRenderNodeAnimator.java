package com.oplus.view;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.graphics.animation.HasNativeInterpolator;
import android.view.OSpringInterpolator;
import android.view.OplusClipAnimator;
import android.view.OplusInterpolatorAnimator;
import android.view.OplusRenderValueAnimator;
import android.view.OplusSurfaceAnimator;
import android.view.SurfaceControl;
import android.view.View;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusRenderNodeAnimator {
    public static final int ALPHA = 11;
    public static final int ROTATION = 5;
    public static final int ROTATION_X = 6;
    public static final int ROTATION_Y = 7;
    public static final int SCALE_X = 3;
    public static final int SCALE_Y = 4;
    public static final int TRANSLATION_X = 0;
    public static final int TRANSLATION_Y = 1;
    public static final int TRANSLATION_Z = 2;
    public static final float UNSET = Float.MAX_VALUE;
    public static final int X = 8;
    public static final int Y = 9;
    public static final int Z = 10;
    private android.view.OplusRenderNodeAnimator mOplusRenderNodeAnimator;

    private OplusRenderNodeAnimator() {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class SpringProperty {
        private float mFinalPosition = Float.MAX_VALUE;
        private float mStiffness = Float.MAX_VALUE;
        private float mDampingRatio = Float.MAX_VALUE;
        private float mStartValue = 0.0f;
        private float mStartVelocity = 0.0f;
        private float mMinimumVisibleChange = 1.0f;
        private float mMaxValue = Float.MAX_VALUE;
        private float mMinValue = -3.4028235E38f;

        public SpringProperty setStartValue(float startValue) {
            this.mStartValue = startValue;
            return this;
        }

        public SpringProperty setStartVelocity(float startVelocity) {
            this.mStartVelocity = startVelocity;
            return this;
        }

        public SpringProperty setFinalPosition(float finalPosition) {
            this.mFinalPosition = finalPosition;
            return this;
        }

        public SpringProperty setStiffness(float stiffness) {
            this.mStiffness = stiffness;
            return this;
        }

        public SpringProperty setDampingRatio(float dampingRatio) {
            this.mDampingRatio = dampingRatio;
            return this;
        }

        public SpringProperty setMinimumVisibleChange(float minimumVisibleChange) {
            this.mMinimumVisibleChange = minimumVisibleChange;
            return this;
        }

        public SpringProperty setMaxValue(float maxValue) {
            this.mMaxValue = maxValue;
            return this;
        }

        public SpringProperty setMinValue(float minValue) {
            this.mMinValue = minValue;
            return this;
        }

        public float getStartValue() {
            return this.mStartValue;
        }

        public float getStartVelocity() {
            return this.mStartVelocity;
        }

        public float getFinalPosition() {
            return this.mFinalPosition;
        }

        public float getStiffness() {
            return this.mStiffness;
        }

        public float getDampingRatio() {
            return this.mDampingRatio;
        }

        public float getMinimumVisibleChange() {
            return this.mMinimumVisibleChange;
        }

        public float getMaxValue() {
            return this.mMaxValue;
        }

        public float getMinValue() {
            return this.mMinValue;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class SurfaceProperty {
        public static final int ALPHA = 6;
        public static final int ROTATION_ANTICLOCKWISE = 5;
        public static final int ROTATION_CLOCKWISE = 4;
        public static final int SCALE_X = 2;
        public static final int SCALE_Y = 3;
        public static final int TRANSLATION_X = 0;
        public static final int TRANSLATION_Y = 1;
        private float mFinalPosition;
        private TimeInterpolator mInterpolator;
        private long mInterpolatorPtr;
        private float mStartValue;
        private int mType;

        public SurfaceProperty setType(int type) {
            this.mType = type;
            return this;
        }

        public float getType() {
            return this.mType;
        }

        public SurfaceProperty setInterpolator(TimeInterpolator interpolator) {
            this.mInterpolator = interpolator;
            if (interpolator.getClass().isAnnotationPresent(HasNativeInterpolator.class)) {
                this.mInterpolatorPtr = this.mInterpolator.createNativeInterpolator();
                return this;
            }
            throw new RuntimeException("Please provide a NativeInterpolator!");
        }

        public long getInterpolator() {
            return this.mInterpolatorPtr;
        }

        public SurfaceProperty setStartValue(float startValue) {
            this.mStartValue = startValue;
            return this;
        }

        public float getStartValue() {
            return this.mStartValue;
        }

        public SurfaceProperty setFinalPosition(float finalPosition) {
            this.mFinalPosition = finalPosition;
            return this;
        }

        public float getFinalPosition() {
            return this.mFinalPosition;
        }
    }

    public static OplusRenderNodeAnimator createPropertyAnimator(int property, SpringProperty springPro) {
        OplusRenderNodeAnimator animator = new OplusRenderNodeAnimator();
        animator.createRenderPropertyAnimator(property, springPro);
        return animator;
    }

    public static OplusRenderNodeAnimator createClipAnimator(SpringProperty clip, SpringProperty radius, SpringProperty alpha) {
        OplusRenderNodeAnimator animator = new OplusRenderNodeAnimator();
        animator.createRenderClipAnimator(clip, radius, alpha);
        return animator;
    }

    public static OplusRenderNodeAnimator createClipAnimator(SpringProperty clip, SpringProperty radius, float alpha) {
        OplusRenderNodeAnimator animator = new OplusRenderNodeAnimator();
        animator.createRenderClipAnimator(clip, radius, alpha);
        return animator;
    }

    public static OplusRenderNodeAnimator createClipAnimator(SpringProperty clip, float radius, float alpha) {
        OplusRenderNodeAnimator animator = new OplusRenderNodeAnimator();
        animator.createRenderClipAnimator(clip, radius, alpha);
        return animator;
    }

    public static OplusRenderNodeAnimator createInterpolatorAnimator(int property, float finalValue, TimeInterpolator interpolator) {
        OplusRenderNodeAnimator animator = new OplusRenderNodeAnimator();
        animator.createInterpolatorAnim(property, finalValue, interpolator);
        return animator;
    }

    public static OplusRenderNodeAnimator createSurfaceAnimator(SurfaceControl surfaceControl, List<SurfaceProperty> properties) {
        OplusRenderNodeAnimator animator = new OplusRenderNodeAnimator();
        animator.createSurfaceAnim(surfaceControl, properties);
        return animator;
    }

    public static Animator createRenderValueAnimator(Animator animator, View target) {
        OplusRenderValueAnimator renderAnimator = new OplusRenderValueAnimator(animator);
        renderAnimator.setTarget(target);
        return renderAnimator;
    }

    public static TimeInterpolator createOSpringInterpolator(double stiffness, double dampingRatio, double velocity, float cutRatio, float velocityUnit) {
        return new OSpringInterpolator(stiffness, dampingRatio, velocity, cutRatio, velocityUnit);
    }

    public static long getFrameNumber(Animator animator) {
        if (animator instanceof OplusRenderValueAnimator) {
            return ((OplusRenderValueAnimator) animator).getFrameNumber();
        }
        return 0L;
    }

    public Animator getRenderNodeAnimator() {
        return this.mOplusRenderNodeAnimator;
    }

    public void setTarget(View view) {
        this.mOplusRenderNodeAnimator.setTarget(view);
    }

    public void setStartDelay(long startDelay) {
        this.mOplusRenderNodeAnimator.setStartDelay(startDelay);
    }

    public void setStartValue(float startValue) {
        this.mOplusRenderNodeAnimator.setStartValue(startValue);
    }

    public void start() {
        this.mOplusRenderNodeAnimator.start();
    }

    public void reverse() {
        this.mOplusRenderNodeAnimator.reverse();
    }

    private void createRenderPropertyAnimator(int property, SpringProperty springPro) {
        checkPropertyValid(property);
        this.mOplusRenderNodeAnimator = new android.view.OplusRenderNodeAnimator(property, springPro);
    }

    private void createRenderClipAnimator(SpringProperty clip, SpringProperty radius, SpringProperty alpha) {
        this.mOplusRenderNodeAnimator = new OplusClipAnimator(clip, radius, alpha);
    }

    private void createRenderClipAnimator(SpringProperty clip, SpringProperty radius, float alpha) {
        this.mOplusRenderNodeAnimator = new OplusClipAnimator(clip, radius, alpha);
    }

    private void createRenderClipAnimator(SpringProperty clip, float radius, float alpha) {
        this.mOplusRenderNodeAnimator = new OplusClipAnimator(clip, radius, alpha);
    }

    private void createInterpolatorAnim(int property, float finalValue, TimeInterpolator interpolator) {
        this.mOplusRenderNodeAnimator = new OplusInterpolatorAnimator(property, finalValue, interpolator);
    }

    private void createSurfaceAnim(SurfaceControl surfaceControl, List<SurfaceProperty> properties) {
        this.mOplusRenderNodeAnimator = new OplusSurfaceAnimator(surfaceControl, properties);
    }

    public long getNativePtr() {
        return this.mOplusRenderNodeAnimator.getNativeAnimator();
    }

    private void checkPropertyValid(int property) {
        if (property > 11 || property < 0) {
            throw new RuntimeException("The property must between 0 and 11");
        }
    }
}
