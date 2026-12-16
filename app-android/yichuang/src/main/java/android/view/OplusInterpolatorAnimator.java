package android.view;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.animation.HasNativeInterpolator;
import android.os.Handler;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusInterpolatorAnimator extends OplusRenderNodeAnimator {
    private TimeInterpolator mInterpolator;
    private long mUnscaledDuration;

    public OplusInterpolatorAnimator(int property, float finalValue, TimeInterpolator interpolator) {
        super(nCreateAnimator(property, finalValue));
        this.mUnscaledDuration = 300L;
        this.mRenderProperty = property;
        this.mFinalValue = finalValue;
        this.mUiThreadHandlesDelay = true;
        this.mInterpolator = interpolator;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public OplusInterpolatorAnimator(long ptr) {
        super(ptr);
        this.mUnscaledDuration = 300L;
    }

    static boolean isNativeInterpolator(TimeInterpolator interpolator) {
        return interpolator.getClass().isAnnotationPresent(HasNativeInterpolator.class);
    }

    private void applyInterpolator() {
        if (this.mInterpolator == null || this.mNativePtr == null) {
            return;
        }
        if (isNativeInterpolator(this.mInterpolator)) {
            long ni = this.mInterpolator.createNativeInterpolator();
            nSetInterpolator(this.mNativePtr.get(), ni);
            return;
        }
        throw new IllegalStateException("The interpolator is not a NativeInterpolator!");
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public void start() {
        if (this.mWaitingAttach) {
            runAfterAttached(new Runnable() { // from class: android.view.OplusInterpolatorAnimator$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    OplusInterpolatorAnimator.this.start();
                }
            });
            return;
        }
        if (this.mTarget == null) {
            throw new IllegalStateException("Missing target!");
        }
        if (this.mState != 0) {
            throw new IllegalStateException("Already started!");
        }
        this.mState = 1;
        if (this.mHandler == null) {
            this.mHandler = new Handler(true);
        }
        applyInterpolator();
        if (this.mNativePtr == null) {
            cancel();
        } else if (this.mStartDelay <= 0 || !this.mUiThreadHandlesDelay) {
            nSetStartDelay(this.mNativePtr.get(), this.mStartDelay);
            doStart();
        } else {
            getHelper().addDelayedAnimation(this);
        }
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public OplusRenderNodeAnimator setDuration(long duration) {
        checkMutable();
        if (duration < 0) {
            throw new IllegalArgumentException("duration must be positive; " + duration);
        }
        this.mUnscaledDuration = duration;
        nSetDuration(this.mNativePtr.get(), ((float) duration) * ValueAnimator.getDurationScale());
        return this;
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public long getDuration() {
        return this.mUnscaledDuration;
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public long getTotalDuration() {
        return this.mUnscaledDuration + this.mUnscaledStartDelay;
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public void setInterpolator(TimeInterpolator interpolator) {
        checkMutable();
        this.mInterpolator = interpolator;
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public TimeInterpolator getInterpolator() {
        return this.mInterpolator;
    }
}
