package com.yunke.view;
public final synthetic class i implements android.animation.ValueAnimator$AnimatorUpdateListener {
    public final synthetic com.yunke.view.SmartProgressBar a;

    public synthetic i(com.yunke.view.SmartProgressBar p1)
    {
        this.a = p1;
        return;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator p2)
    {
        com.yunke.view.SmartProgressBar.a(this.a, p2);
        return;
    }
}
