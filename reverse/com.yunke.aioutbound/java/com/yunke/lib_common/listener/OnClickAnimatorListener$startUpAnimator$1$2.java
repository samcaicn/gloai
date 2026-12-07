package com.yunke.lib_common.listener;
public final class OnClickAnimatorListener$startUpAnimator$1$2 extends android.animation.AnimatorListenerAdapter {
    final synthetic boolean $isCancel;
    final synthetic android.view.View $view;
    final synthetic com.yunke.lib_common.listener.OnClickAnimatorListener this$0;

    public OnClickAnimatorListener$startUpAnimator$1$2(boolean p1, com.yunke.lib_common.listener.OnClickAnimatorListener p2, android.view.View p3)
    {
        this.$isCancel = p1;
        this.this$0 = p2;
        this.$view = p3;
        return;
    }

    public void onAnimationEnd(android.animation.Animator p7)
    {
        p7.getClass();
        super.onAnimationEnd(p7);
        if (!this.$isCancel) {
            long v0 = System.currentTimeMillis();
            if ((v0 - com.yunke.lib_common.listener.OnClickAnimatorListener.access$getLastTime$p(this.this$0)) > ((long) com.yunke.lib_common.listener.OnClickAnimatorListener.access$getINTERVAL_TIME$p(this.this$0))) {
                com.yunke.lib_common.listener.OnClickAnimatorListener.access$setLastTime$p(this.this$0, v0);
                this.this$0.onClickListener(this.$view);
            }
        }
        return;
    }
}
