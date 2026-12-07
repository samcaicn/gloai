package com.yunke.helper.ui;
 class WindowToast$3 implements android.view.animation.Animation$AnimationListener {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.WindowToast b;

    WindowToast$3(com.yunke.helper.ui.WindowToast p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onAnimationEnd(android.view.animation.Animation p2)
    {
        p2 = this.a;
        if (p2 == 4) {
            com.yunke.helper.ui.WindowToast.f(this.b, p2);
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
