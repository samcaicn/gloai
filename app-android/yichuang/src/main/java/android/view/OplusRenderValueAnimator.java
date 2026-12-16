package android.view;

import android.animation.Animator;
import android.animation.OplusAnimatorUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusRenderValueAnimator extends OplusRenderNodeAnimator {
    private AnimationState mAnimationState;
    private final Animator mAnimator;
    private long mFrameNumber;
    private boolean mProxyReverse;
    private boolean mReverse;
    private boolean mRunning;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public enum AnimationState {
        INVALID,
        STARTED,
        ENDED,
        CANCEL
    }

    public OplusRenderValueAnimator(Animator animator) {
        super(nCreateValueAnimator());
        this.mAnimationState = AnimationState.INVALID;
        this.mRunning = false;
        this.mFrameNumber = 0L;
        this.mReverse = false;
        this.mProxyReverse = false;
        this.mAnimator = animator;
    }

    @Override // android.view.OplusRenderNodeAnimator
    public void setTarget(final View view) {
        this.mViewTarget = view;
        setViewListener(this);
        runAfterAttached(new Runnable() { // from class: android.view.OplusRenderValueAnimator$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                OplusRenderValueAnimator.this.lambda$setTarget$0(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setTarget$0(View view) {
        setTarget(view.mAttachInfo.mThreadedRenderer.getRootNode());
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public void start() {
        OplusAnimatorUtils.setAllowWithoutLooper(this.mAnimator, true);
        this.mAnimationState = AnimationState.STARTED;
        super.start();
    }

    @Override // android.view.OplusRenderNodeAnimator
    public void reverse() {
        OplusAnimatorUtils.setAllowWithoutLooper(this.mAnimator, true);
        this.mReverse = !this.mReverse;
        if (!isRunning()) {
            start();
        }
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public void cancel() {
        OplusAnimatorUtils.setAllowWithoutLooper(this.mAnimator, true);
        this.mAnimationState = AnimationState.CANCEL;
        super.cancel();
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public void end() {
        OplusAnimatorUtils.setAllowWithoutLooper(this.mAnimator, true);
        if (this.mAnimationState != AnimationState.CANCEL) {
            this.mAnimationState = AnimationState.ENDED;
        }
        super.end();
    }

    public long getFrameNumber() {
        return this.mFrameNumber;
    }

    @Override // android.view.OplusRenderNodeAnimator
    protected boolean onUpdated(long frameTime, long frameNumber) {
        this.mFrameNumber = frameNumber;
        if (this.mReverse != this.mProxyReverse) {
            OplusAnimatorUtils.startWithoutPulsing(this.mAnimator, true);
            this.mRunning = true;
            this.mProxyReverse = !this.mProxyReverse;
        }
        if (!this.mRunning) {
            if (this.mAnimationState == AnimationState.STARTED) {
                OplusAnimatorUtils.startWithoutPulsing(this.mAnimator, false);
                this.mRunning = true;
            }
        } else if (this.mAnimationState == AnimationState.ENDED) {
            this.mAnimator.end();
            this.mRunning = false;
        } else if (this.mAnimationState == AnimationState.CANCEL) {
            this.mAnimator.cancel();
            this.mRunning = false;
        }
        if (this.mRunning) {
            return OplusAnimatorUtils.pulseAnimationFrame(this.mAnimator, frameTime);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.OplusRenderNodeAnimator
    public void onFinishedAsync() {
        super.onFinishedAsync();
        this.mRunning = false;
        if (this.mAnimator.isRunning()) {
            this.mAnimator.cancel();
        }
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public void setStartDelay(long startDelay) {
        this.mAnimator.setStartDelay(startDelay);
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public long getStartDelay() {
        return this.mAnimator.getStartDelay();
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public OplusRenderValueAnimator setDuration(long duration) {
        this.mAnimator.setDuration(duration);
        return this;
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public long getDuration() {
        return this.mAnimator.getDuration();
    }

    @Override // android.view.OplusRenderNodeAnimator, android.animation.Animator
    public long getTotalDuration() {
        return this.mAnimator.getTotalDuration();
    }
}
