package com.yunke.lib_common.animation;
public final class AnimationUtil {

    public AnimationUtil()
    {
        return;
    }

    public final void endAnimation(android.content.Context p1, android.view.View p2, int p3, com.yunke.lib_common.animation.AnimationUtil$AnimationListener p4)
    {
        p1.getClass();
        this = android.view.animation.AnimationUtils.loadAnimation(p1, p3);
        if (p2 != null) {
            p2.startAnimation(this);
        }
        this.setAnimationListener(new com.yunke.lib_common.animation.AnimationUtil$endAnimation$1(p4));
        return;
    }

    public final void startAnimation(android.content.Context p1, android.view.View p2, int p3, com.yunke.lib_common.animation.AnimationUtil$AnimationListener p4)
    {
        p1.getClass();
        this = android.view.animation.AnimationUtils.loadAnimation(p1, p3);
        if (p2 != null) {
            p2.startAnimation(this);
        }
        this.setAnimationListener(new com.yunke.lib_common.animation.AnimationUtil$startAnimation$1(p4));
        return;
    }
}
