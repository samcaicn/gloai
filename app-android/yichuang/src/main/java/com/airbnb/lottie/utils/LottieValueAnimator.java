package com.airbnb.lottie.utils;

import android.view.Choreographer;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieManager;
import com.airbnb.lottie.opt.DrawFpsTracerHelper;
import com.airbnb.lottie.opt.IntelligentFrameRateOptimizer;
import com.airbnb.lottie.opt.OptConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieValueAnimator extends BaseLottieAnimator implements Choreographer.FrameCallback {
    private static final AnimationFrameCallbackProvider DEFAULT_PROVIDER;
    private static AnimationFrameCallbackProvider mProvider;
    private LottieComposition composition;
    private IntelligentFrameRateOptimizer frameRateOptimizer;
    private float speed = 1.0f;
    private boolean speedReversedForRepeatMode = false;
    private long lastFrameTimeNs = 0;
    private float frame = 0.0f;
    private int repeatCount = 0;
    private float minFrame = -2.14748365E9f;
    private float maxFrame = 2.14748365E9f;
    protected boolean running = false;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface AnimationFrameCallbackProvider {
        void postFrameCallback(Choreographer.FrameCallback frameCallback);

        void removeFrameCallback(Choreographer.FrameCallback frameCallback);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(getAnimatedValueAbsolute());
    }

    public float getAnimatedValueAbsolute() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return 0.0f;
        }
        return (this.frame - lottieComposition.getStartFrame()) / (this.composition.getEndFrame() - this.composition.getStartFrame());
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float minFrame;
        float maxFrame;
        float minFrame2;
        if (this.composition == null) {
            return 0.0f;
        }
        if (isReversed()) {
            minFrame = getMaxFrame() - this.frame;
            maxFrame = getMaxFrame();
            minFrame2 = getMinFrame();
        } else {
            minFrame = this.frame - getMinFrame();
            maxFrame = getMaxFrame();
            minFrame2 = getMinFrame();
        }
        return minFrame / (maxFrame - minFrame2);
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        if (this.composition == null) {
            return 0L;
        }
        return r0.getDuration();
    }

    public float getFrame() {
        return this.frame;
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.running;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        long nanoTime;
        long j2;
        postFrameCallback();
        if (this.composition == null || !isRunning()) {
            return;
        }
        if (OptConfig.AB.optSwitch) {
            long j3 = this.lastFrameTimeNs;
            j2 = j3 != 0 ? j - j3 : 0L;
            if (OptConfig.AB.optFrameRate) {
                if (this.frameRateOptimizer == null) {
                    this.frameRateOptimizer = new IntelligentFrameRateOptimizer();
                }
                IntelligentFrameRateOptimizer intelligentFrameRateOptimizer = this.frameRateOptimizer;
                if (intelligentFrameRateOptimizer != null && intelligentFrameRateOptimizer.optimizer(this.composition.getFrameRate(), j)) {
                    return;
                }
            }
            nanoTime = j;
        } else {
            nanoTime = System.nanoTime();
            j2 = nanoTime - this.lastFrameTimeNs;
        }
        float frameDurationNs = ((float) j2) / getFrameDurationNs();
        float f = this.frame;
        if (isReversed()) {
            frameDurationNs = -frameDurationNs;
        }
        float f2 = f + frameDurationNs;
        this.frame = f2;
        boolean z = !MiscUtils.contains(f2, getMinFrame(), getMaxFrame());
        this.frame = MiscUtils.clamp(this.frame, getMinFrame(), getMaxFrame());
        this.lastFrameTimeNs = nanoTime;
        DrawFpsTracerHelper.setCurrentFrameTimeNanos(j);
        DrawFpsTracerHelper.onAnimatorDoFrame(null);
        notifyUpdate();
        if (z) {
            if (getRepeatCount() != -1 && this.repeatCount >= getRepeatCount()) {
                if (OptConfig.AB.optSwitch) {
                    this.frame = this.speed < 0.0f ? getMinFrame() : getMaxFrame();
                } else {
                    this.frame = getMaxFrame();
                }
                removeFrameCallback();
                notifyEnd(isReversed());
            } else {
                notifyRepeat();
                this.repeatCount++;
                if (getRepeatMode() == 2) {
                    this.speedReversedForRepeatMode = !this.speedReversedForRepeatMode;
                    reverseAnimationSpeed();
                } else {
                    this.frame = isReversed() ? getMaxFrame() : getMinFrame();
                }
                this.lastFrameTimeNs = nanoTime;
            }
        }
        verifyFrame();
    }

    private float getFrameDurationNs() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / lottieComposition.getFrameRate()) / Math.abs(this.speed);
    }

    public void clearComposition() {
        this.composition = null;
        this.minFrame = -2.14748365E9f;
        this.maxFrame = 2.14748365E9f;
    }

    public void setComposition(LottieComposition lottieComposition) {
        boolean z = this.composition == null;
        this.composition = lottieComposition;
        if (z) {
            setMinAndMaxFrames((int) Math.max(this.minFrame, lottieComposition.getStartFrame()), (int) Math.min(this.maxFrame, lottieComposition.getEndFrame()));
        } else {
            setMinAndMaxFrames((int) lottieComposition.getStartFrame(), (int) lottieComposition.getEndFrame());
        }
        setFrame((int) this.frame);
        if (OptConfig.AB.optSwitch) {
            return;
        }
        this.lastFrameTimeNs = System.nanoTime();
    }

    public void setFrame(int i) {
        float f = i;
        if (this.frame == f) {
            return;
        }
        this.frame = MiscUtils.clamp(f, getMinFrame(), getMaxFrame());
        if (OptConfig.AB.optSwitch) {
            this.lastFrameTimeNs = 0L;
        } else {
            this.lastFrameTimeNs = System.nanoTime();
        }
        notifyUpdate();
    }

    public void setMinFrame(int i) {
        setMinAndMaxFrames(i, (int) this.maxFrame);
    }

    public void setMaxFrame(int i) {
        setMinAndMaxFrames((int) this.minFrame, i);
    }

    public void setMinAndMaxFrames(int i, int i2) {
        LottieComposition lottieComposition = this.composition;
        float startFrame = lottieComposition == null ? -3.4028235E38f : lottieComposition.getStartFrame();
        LottieComposition lottieComposition2 = this.composition;
        float endFrame = lottieComposition2 == null ? Float.MAX_VALUE : lottieComposition2.getEndFrame();
        float f = i;
        this.minFrame = MiscUtils.clamp(f, startFrame, endFrame);
        float f2 = i2;
        this.maxFrame = MiscUtils.clamp(f2, startFrame, endFrame);
        setFrame((int) MiscUtils.clamp(this.frame, f, f2));
    }

    public void reverseAnimationSpeed() {
        setSpeed(-getSpeed());
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public float getSpeed() {
        return this.speed;
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.speedReversedForRepeatMode) {
            return;
        }
        this.speedReversedForRepeatMode = false;
        reverseAnimationSpeed();
    }

    public void playAnimation() {
        this.running = true;
        notifyStart(isReversed());
        setFrame((int) (isReversed() ? getMaxFrame() : getMinFrame()));
        if (OptConfig.AB.optSwitch) {
            this.lastFrameTimeNs = 0L;
        } else {
            this.lastFrameTimeNs = System.nanoTime();
        }
        this.repeatCount = 0;
        postFrameCallback();
    }

    public void endAnimation() {
        removeFrameCallback();
        notifyEnd(isReversed());
    }

    public void pauseAnimation() {
        removeFrameCallback();
    }

    public void resumeAnimation() {
        this.running = true;
        postFrameCallback();
        if (OptConfig.AB.optSwitch) {
            this.lastFrameTimeNs = 0L;
        } else {
            this.lastFrameTimeNs = System.nanoTime();
        }
        if (isReversed() && getFrame() == getMinFrame()) {
            this.frame = getMaxFrame();
        } else {
            if (isReversed() || getFrame() != getMaxFrame()) {
                return;
            }
            this.frame = getMinFrame();
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        notifyCancel();
        removeFrameCallback();
    }

    private boolean isReversed() {
        return getSpeed() < 0.0f;
    }

    public float getMinFrame() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.minFrame;
        return f == -2.14748365E9f ? lottieComposition.getStartFrame() : f;
    }

    public float getMaxFrame() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            return 0.0f;
        }
        float f = this.maxFrame;
        return f == 2.14748365E9f ? lottieComposition.getEndFrame() : f;
    }

    public void postFrameCallback() {
        if (isRunning()) {
            removeFrameCallback(false);
            mProvider.postFrameCallback(this);
        }
    }

    public void removeFrameCallback() {
        removeFrameCallback(true);
    }

    public void removeFrameCallback(boolean z) {
        mProvider.removeFrameCallback(this);
        if (z) {
            this.running = false;
        }
    }

    private void verifyFrame() {
        if (this.composition == null) {
            return;
        }
        float f = this.frame;
        if (f < this.minFrame || f > this.maxFrame) {
            LottieManager.getInstance().reportError(new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.minFrame), Float.valueOf(this.maxFrame), Float.valueOf(this.frame))), "resId=" + this.composition.errorReportResId);
        }
    }

    static {
        AnimationFrameCallbackProvider animationFrameCallbackProvider = new AnimationFrameCallbackProvider() { // from class: com.airbnb.lottie.utils.LottieValueAnimator.1
            @Override // com.airbnb.lottie.utils.LottieValueAnimator.AnimationFrameCallbackProvider
            public void postFrameCallback(Choreographer.FrameCallback frameCallback) {
                Choreographer.getInstance().postFrameCallback((Choreographer.FrameCallback) ZeusTransformUtils.wrapperContextForParams(frameCallback, Choreographer.FrameCallback.class, "com.byted.broadcast.lite"));
            }

            @Override // com.airbnb.lottie.utils.LottieValueAnimator.AnimationFrameCallbackProvider
            public void removeFrameCallback(Choreographer.FrameCallback frameCallback) {
                Choreographer.getInstance().removeFrameCallback((Choreographer.FrameCallback) ZeusTransformUtils.wrapperContextForParams(frameCallback, Choreographer.FrameCallback.class, "com.byted.broadcast.lite"));
            }
        };
        DEFAULT_PROVIDER = animationFrameCallbackProvider;
        mProvider = animationFrameCallbackProvider;
    }

    public static void setProvider(AnimationFrameCallbackProvider animationFrameCallbackProvider) {
        AnimationFrameCallbackProvider animationFrameCallbackProvider2 = (AnimationFrameCallbackProvider) ZeusTransformUtils.wrapperContextForParams(animationFrameCallbackProvider, AnimationFrameCallbackProvider.class, "com.byted.broadcast.lite");
        if (animationFrameCallbackProvider2 == null) {
            animationFrameCallbackProvider2 = DEFAULT_PROVIDER;
        }
        mProvider = animationFrameCallbackProvider2;
    }
}
