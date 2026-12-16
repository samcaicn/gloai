package android.view;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusRenderNodeAnimatorSet {
    private final List<OplusRenderNodeAnimator> mAnimators = new ArrayList();

    public void addAnimator(OplusRenderNodeAnimator animator) {
        this.mAnimators.add(animator);
    }

    public void start() {
        for (OplusRenderNodeAnimator animator : this.mAnimators) {
            animator.start();
        }
    }

    public void reverse() {
        for (OplusRenderNodeAnimator animator : this.mAnimators) {
            animator.reverse();
        }
    }

    public void cancel() {
        for (OplusRenderNodeAnimator animator : this.mAnimators) {
            animator.cancel();
        }
    }

    public void end() {
        for (OplusRenderNodeAnimator animator : this.mAnimators) {
            animator.end();
        }
    }
}
