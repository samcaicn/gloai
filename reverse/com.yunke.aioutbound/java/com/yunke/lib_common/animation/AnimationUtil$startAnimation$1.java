package com.yunke.lib_common.animation;
public final class AnimationUtil$startAnimation$1 implements android.view.animation.Animation$AnimationListener {
    final synthetic com.yunke.lib_common.animation.AnimationUtil$AnimationListener $listener;

    public AnimationUtil$startAnimation$1(com.yunke.lib_common.animation.AnimationUtil$AnimationListener p1)
    {
        this.$listener = p1;
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p1)
    {
        com.yunke.lib_common.animation.AnimationUtil$AnimationListener v0_1 = this.$listener;
        if (v0_1 != null) {
            v0_1.onAnimationEnd(p1);
        }
        return;
    }

    public void onAnimationRepeat(android.view.animation.Animation p1)
    {
        return;
    }

    public void onAnimationStart(android.view.animation.Animation p1)
    {
        return;
    }
}
