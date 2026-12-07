package com.yunke.view;
public final synthetic class b implements android.animation.ValueAnimator$AnimatorUpdateListener {
    public final synthetic com.yunke.view.CircularProgressView a;

    public synthetic b(com.yunke.view.CircularProgressView p1)
    {
        this.a = p1;
        return;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator p2)
    {
        com.yunke.view.CircularProgressView.a(this.a, p2);
        return;
    }
}
