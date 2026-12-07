package com.yunke.material.tools.photo;
 class SmoothImageView$b implements android.animation.Animator$AnimatorListener {
    final synthetic int a;
    final synthetic com.yunke.material.tools.photo.SmoothImageView b;

    SmoothImageView$b(com.yunke.material.tools.photo.SmoothImageView p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onAnimationCancel(android.animation.Animator p1)
    {
        return;
    }

    public void onAnimationEnd(android.animation.Animator p2)
    {
        if (this.a == 1) {
            com.yunke.material.tools.photo.SmoothImageView.d(this.b, 0);
            this.b.m.a();
        }
        if (com.yunke.material.tools.photo.SmoothImageView.a(this.b) != null) {
            com.yunke.material.tools.photo.SmoothImageView.a(this.b).a(this.a);
        }
        return;
    }

    public void onAnimationRepeat(android.animation.Animator p1)
    {
        return;
    }

    public void onAnimationStart(android.animation.Animator p1)
    {
        return;
    }
}
