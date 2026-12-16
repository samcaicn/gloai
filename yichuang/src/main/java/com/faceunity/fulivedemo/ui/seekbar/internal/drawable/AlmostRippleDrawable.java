package com.faceunity.fulivedemo.ui.seekbar.internal.drawable;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.os.SystemClock;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class AlmostRippleDrawable extends StateDrawable implements Animatable {
    private static final float ACTIVE_SCALE = 1.0f;
    private static final int ANIMATION_DURATION = 250;
    private static final long FRAME_DURATION = 16;
    private static final float INACTIVE_SCALE = 0.0f;
    private float mAnimationInitialValue;
    private float mCurrentScale;
    private int mDisabledColor;
    private int mDuration;
    private int mFocusedColor;
    private Interpolator mInterpolator;
    private int mPressedColor;
    private boolean mReverse;
    private int mRippleBgColor;
    private int mRippleColor;
    private boolean mRunning;
    private long mStartTime;
    private final Runnable mUpdater;

    public AlmostRippleDrawable(@NonNull ColorStateList colorStateList) {
        super(colorStateList);
        this.mCurrentScale = 0.0f;
        this.mReverse = false;
        this.mRunning = false;
        this.mDuration = ANIMATION_DURATION;
        this.mUpdater = new Runnable() { // from class: com.faceunity.fulivedemo.ui.seekbar.internal.drawable.AlmostRippleDrawable.1
            @Override // java.lang.Runnable
            public void run() {
                long uptimeMillis = SystemClock.uptimeMillis();
                long j = uptimeMillis - AlmostRippleDrawable.this.mStartTime;
                if (j < AlmostRippleDrawable.this.mDuration) {
                    float interpolation = AlmostRippleDrawable.this.mInterpolator.getInterpolation(((float) j) / AlmostRippleDrawable.this.mDuration);
                    AlmostRippleDrawable almostRippleDrawable = AlmostRippleDrawable.this;
                    almostRippleDrawable.scheduleSelf(almostRippleDrawable.mUpdater, uptimeMillis + AlmostRippleDrawable.FRAME_DURATION);
                    AlmostRippleDrawable.this.updateAnimation(interpolation);
                    return;
                }
                AlmostRippleDrawable almostRippleDrawable2 = AlmostRippleDrawable.this;
                almostRippleDrawable2.unscheduleSelf(almostRippleDrawable2.mUpdater);
                AlmostRippleDrawable.this.mRunning = false;
                AlmostRippleDrawable.this.updateAnimation(AlmostRippleDrawable.ACTIVE_SCALE);
            }
        };
        this.mInterpolator = new AccelerateDecelerateInterpolator();
        setColor(colorStateList);
    }

    private int decreasedAlpha(int i) {
        return (i * 100) >> 8;
    }

    private static int getModulatedAlphaColor(int i, int i2) {
        return Color.argb((Color.alpha(i2) * (i + (i >> 7))) >> 8, Color.red(i2), Color.green(i2), Color.blue(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAnimation(float f2) {
        float f3 = this.mAnimationInitialValue;
        this.mCurrentScale = f3 + (((this.mReverse ? 0.0f : ACTIVE_SCALE) - f3) * f2);
        invalidateSelf();
    }

    public void animateToNormal() {
        unscheduleSelf(this.mUpdater);
        float f2 = this.mCurrentScale;
        if (f2 > 0.0f) {
            this.mReverse = true;
            this.mRunning = true;
            this.mAnimationInitialValue = f2;
            this.mDuration = (int) ((ACTIVE_SCALE - ((f2 - ACTIVE_SCALE) / (-1.0f))) * 250.0f);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.mStartTime = uptimeMillis;
            scheduleSelf(this.mUpdater, uptimeMillis + FRAME_DURATION);
        }
    }

    public void animateToPressed() {
        unscheduleSelf(this.mUpdater);
        float f2 = this.mCurrentScale;
        if (f2 < ACTIVE_SCALE) {
            this.mReverse = false;
            this.mRunning = true;
            this.mAnimationInitialValue = f2;
            this.mDuration = (int) ((ACTIVE_SCALE - ((f2 - 0.0f) / ACTIVE_SCALE)) * 250.0f);
            long uptimeMillis = SystemClock.uptimeMillis();
            this.mStartTime = uptimeMillis;
            scheduleSelf(this.mUpdater, uptimeMillis + FRAME_DURATION);
        }
    }

    @Override // com.faceunity.fulivedemo.ui.seekbar.internal.drawable.StateDrawable
    public void doDraw(Canvas canvas, Paint paint) {
        Rect bounds = getBounds();
        int min = Math.min(bounds.width(), bounds.height());
        float f2 = this.mCurrentScale;
        int i = this.mRippleColor;
        int i2 = this.mRippleBgColor;
        float f3 = min / 2;
        float f4 = f3 * f2;
        if (f2 > 0.0f) {
            if (i2 != 0) {
                paint.setColor(i2);
                paint.setAlpha(decreasedAlpha(Color.alpha(i2)));
                canvas.drawCircle(bounds.centerX(), bounds.centerY(), f3, paint);
            }
            if (i != 0) {
                paint.setColor(i);
                paint.setAlpha(modulateAlpha(Color.alpha(i)));
                canvas.drawCircle(bounds.centerX(), bounds.centerY(), f4, paint);
            }
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.mRunning;
    }

    public void setColor(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.mFocusedColor = colorStateList.getColorForState(new int[]{R.attr.state_enabled, R.attr.state_focused}, defaultColor);
        this.mPressedColor = colorStateList.getColorForState(new int[]{R.attr.state_enabled, R.attr.state_pressed}, defaultColor);
        this.mDisabledColor = colorStateList.getColorForState(new int[]{-16842910}, defaultColor);
        this.mFocusedColor = getModulatedAlphaColor(130, this.mFocusedColor);
        this.mPressedColor = getModulatedAlphaColor(130, this.mPressedColor);
        this.mDisabledColor = getModulatedAlphaColor(130, this.mDisabledColor);
    }

    @Override // com.faceunity.fulivedemo.ui.seekbar.internal.drawable.StateDrawable, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        boolean z = false;
        for (int i : getState()) {
            if (i == 16842919) {
                z = true;
            }
        }
        super.setState(iArr);
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        for (int i2 : iArr) {
            if (i2 == 16842908) {
                z4 = true;
            } else if (i2 == 16842919) {
                z3 = true;
            } else if (i2 == 16842910) {
                z2 = false;
            }
        }
        if (z2) {
            unscheduleSelf(this.mUpdater);
            this.mRippleColor = this.mDisabledColor;
            this.mRippleBgColor = 0;
            this.mCurrentScale = 0.5f;
            invalidateSelf();
        } else if (z3) {
            animateToPressed();
            int i3 = this.mPressedColor;
            this.mRippleBgColor = i3;
            this.mRippleColor = i3;
        } else if (z) {
            int i4 = this.mPressedColor;
            this.mRippleBgColor = i4;
            this.mRippleColor = i4;
            animateToNormal();
        } else if (z4) {
            this.mRippleColor = this.mFocusedColor;
            this.mRippleBgColor = 0;
            this.mCurrentScale = ACTIVE_SCALE;
            invalidateSelf();
        } else {
            this.mRippleColor = 0;
            this.mRippleBgColor = 0;
            this.mCurrentScale = 0.0f;
            invalidateSelf();
        }
        return true;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
    }
}
