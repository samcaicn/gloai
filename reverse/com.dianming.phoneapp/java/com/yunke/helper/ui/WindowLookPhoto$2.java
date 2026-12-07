package com.yunke.helper.ui;
 class WindowLookPhoto$2 extends android.animation.AnimatorListenerAdapter {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.WindowLookPhoto b;

    WindowLookPhoto$2(com.yunke.helper.ui.WindowLookPhoto p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onAnimationEnd(android.animation.Animator p2)
    {
        super.onAnimationEnd(p2);
        com.yunke.helper.ui.WindowLookPhoto.e(this.b, this.a);
        return;
    }
}
