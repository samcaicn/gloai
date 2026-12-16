package android.animation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AnimatorExtImpl implements IAnimatorExt {
    private boolean mAllowWithoutLooper = false;
    private final Animator mAnimator;

    public AnimatorExtImpl(Object animator) {
        this.mAnimator = (Animator) animator;
    }

    public void setAllowWithoutLooper(boolean allow) {
        this.mAllowWithoutLooper = allow;
        if (this.mAnimator instanceof AnimatorSet) {
            ((AnimatorSet) this.mAnimator).getWrapper().setAllowWithoutLooper(allow);
        }
    }

    public boolean isAllowWithoutLooper() {
        return this.mAllowWithoutLooper;
    }
}
