package com.yunke.module_auxiliary.util;
public final class OnClickAnimatorListener$startUpAnimator$1$2 extends android.animation.AnimatorListenerAdapter {
    final synthetic android.view.View $view;
    final synthetic com.yunke.module_auxiliary.util.OnClickAnimatorListener this$0;

    public OnClickAnimatorListener$startUpAnimator$1$2(com.yunke.module_auxiliary.util.OnClickAnimatorListener p1, android.view.View p2)
    {
        this.this$0 = p1;
        this.$view = p2;
        return;
    }

    public void onAnimationEnd(android.animation.Animator p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "animation");
        super.onAnimationEnd(p7);
        android.view.View v0_2 = System.currentTimeMillis();
        if ((v0_2 - com.yunke.module_auxiliary.util.OnClickAnimatorListener.access$getLastTime$p(this.this$0)) > ((long) com.yunke.module_auxiliary.util.OnClickAnimatorListener.access$getINTERVAL_TIME$p(this.this$0))) {
            com.yunke.module_auxiliary.util.OnClickAnimatorListener.access$setLastTime$p(this.this$0, v0_2);
            this.this$0.onClickListener(this.$view);
        }
        return;
    }
}
