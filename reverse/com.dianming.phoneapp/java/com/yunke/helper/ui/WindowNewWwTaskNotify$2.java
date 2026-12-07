package com.yunke.helper.ui;
 class WindowNewWwTaskNotify$2 implements android.view.animation.Animation$AnimationListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.WindowNewWwTaskNotify b;

    WindowNewWwTaskNotify$2(com.yunke.helper.ui.WindowNewWwTaskNotify p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p2)
    {
        p2 = this.a;
        if (p2 == 4) {
            com.yunke.helper.ui.WindowNewWwTaskNotify.d(this.b, p2);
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
