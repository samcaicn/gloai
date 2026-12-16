package com.oplus.dynamicframerate;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import com.oplus.dynamicframerate.AnimationVelocityCalculator;
import java.util.Arrays;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AnimationVelocityCalculatorImpl {
    Animation mAnimation;
    ValueAnimator mAnimator;
    long mCurrentTime;
    long mLastTime;
    float mLastTimeF;
    Transformation mLastTransformation = new Transformation();
    float mLastValue = 0.0f;
    AnimationVelocityCalculator.OnVelocityChangeListener mOnVelocityChangeListener;
    static String TAG = "AnimationVelocityCalculator";
    static float DEFAULT_VELOCITY = 0.0f;
    static boolean DEBUG = OplusDebugUtil.DEBUG_PANIC;

    public AnimationVelocityCalculatorImpl(Animation animation) {
        this.mAnimation = animation;
    }

    public AnimationVelocityCalculatorImpl(ValueAnimator animator) {
        this.mAnimator = animator;
    }

    public float calculator(Rect rect, Transformation mCurrentTransformation) {
        this.mCurrentTime = AnimationUtils.currentAnimationTimeMillis();
        float v = calculator(rect, this.mLastTransformation, this.mLastTime, mCurrentTransformation, this.mCurrentTime);
        this.mLastTransformation.set(mCurrentTransformation);
        this.mLastTime = this.mCurrentTime;
        if (this.mOnVelocityChangeListener != null) {
            this.mOnVelocityChangeListener.onVelocityChange(v);
        }
        return v;
    }

    public float calculator(int width, ValueAnimator valueAnimator) {
        if (valueAnimator == null || valueAnimator.getDuration() == 0) {
            return 0.0f;
        }
        float currentTime = ((float) valueAnimator.getCurrentPlayTime()) / ((float) valueAnimator.getDuration());
        float currentValue = valueAnimator.getAnimatedFraction();
        if (currentTime == this.mLastTimeF) {
            return 0.0f;
        }
        float v = 0.0f;
        if (currentTime != 0.0f && currentValue != 0.0f) {
            v = (width * (currentValue - this.mLastValue)) / (currentTime - this.mLastTimeF);
        }
        this.mLastValue = currentValue;
        this.mLastTimeF = currentTime;
        if (DEBUG) {
            OplusDebugUtil.i(TAG, "onAnimationUpdate: " + v + " " + valueAnimator.getDuration() + " " + valueAnimator.getCurrentPlayTime() + " " + valueAnimator.getInterpolator().getInterpolation(((float) valueAnimator.getCurrentPlayTime()) / ((float) valueAnimator.getTotalDuration())) + " " + valueAnimator.getAnimatedFraction() + " " + valueAnimator.getAnimatedValue());
        }
        if (this.mOnVelocityChangeListener != null) {
            this.mOnVelocityChangeListener.onVelocityChange(v);
        }
        return v;
    }

    private static float calculator(Rect rect, Transformation lastTransformation, long lastTime, Transformation currentTransformation, long currentTime) {
        if (rect == null || lastTransformation == null || currentTransformation == null || lastTime < 0 || currentTime < 0) {
            return DEFAULT_VELOCITY;
        }
        if (DEBUG) {
            OplusDebugUtil.i(TAG, "calculator:  rect " + rect + " lastTransformation " + lastTransformation + " mLastTime " + lastTime + " mCurrentTransformation " + currentTransformation + " mCurrentTime " + currentTime);
        }
        int x = rect.left;
        int y = rect.top;
        int width = rect.width();
        int height = rect.height();
        float[] top_left = {x, y, 1.0f};
        float[] top_right = {x + width, y, 1.0f};
        float[] bottom_left = {x, y + height, 1.0f};
        float[] bottom_right = {x + width, y + height, 1.0f};
        float[] float91 = new float[9];
        lastTransformation.getMatrix().getValues(float91);
        float[] float92 = new float[9];
        currentTransformation.getMatrix().getValues(float92);
        float top_left_v = calculatePointVelocity(top_left, float91, lastTime, float92, currentTime);
        float top_right_v = calculatePointVelocity(top_right, float91, lastTime, float92, currentTime);
        float bottom_left_v = calculatePointVelocity(bottom_left, float91, lastTime, float92, currentTime);
        float bottom_right_v = calculatePointVelocity(bottom_right, float91, lastTime, float92, currentTime);
        return findMaxValue(new float[]{top_left_v, top_right_v, bottom_left_v, bottom_right_v});
    }

    private static float calculatePointVelocity(float[] point, float[] mLastTransformation, long mLastTime, float[] mCurrentTransformation, long mCurrentTime) {
        if (DEBUG) {
            OplusDebugUtil.i(TAG, "calculatePointVelocity: " + Arrays.toString(point));
        }
        float[] last = matrixMultiplication(mLastTransformation, point);
        float[] current = matrixMultiplication(mCurrentTransformation, point);
        return calculateDelta(mLastTime, mCurrentTime, current, last);
    }

    private static float[] matrixMultiplication(float[] mat1, float[] mat2) {
        if (mat1.length != 9 || mat2.length != 3) {
            Log.e(TAG, "The dimension of the input parameter is incorrect");
            return new float[]{0.0f, 0.0f, 0.0f};
        }
        if (DEBUG) {
            OplusDebugUtil.i(TAG, "matrixMultiplication: " + Arrays.toString(mat1) + " " + Arrays.toString(mat2));
        }
        float[] result = new float[3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result[i] = result[i] + (mat1[(i * 3) + j] * mat2[j]);
            }
        }
        return result;
    }

    private static float calculateDelta(long mLastTime, long mCurrentTime, float[] mCurrent, float[] mLast) {
        if (mCurrent.length != 3 || mLast.length != 3) {
            throw new IllegalArgumentException("The dimension of the input parameter is incorrect");
        }
        double v = 0.0d;
        for (int i = 0; i < mCurrent.length; i++) {
            float delta = mCurrent[i] - mLast[i];
            float deltaT = (float) (mCurrentTime - mLastTime);
            if (deltaT != 0.0f) {
                v += Math.pow(delta / deltaT, 2.0d);
            }
        }
        return ((float) Math.sqrt(v)) * 1000.0f;
    }

    private static float findMaxValue(float[] array) {
        if (DEBUG) {
            OplusDebugUtil.i(TAG, "findMaxValue: " + Arrays.toString(array));
        }
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("The array is empty or null.");
        }
        float max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    public void setOnVelocityChangeListener(AnimationVelocityCalculator.OnVelocityChangeListener onVelocityChangeListener) {
        this.mOnVelocityChangeListener = onVelocityChangeListener;
    }
}
