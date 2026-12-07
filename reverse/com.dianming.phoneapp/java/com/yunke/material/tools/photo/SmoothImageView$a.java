package com.yunke.material.tools.photo;
 class SmoothImageView$a implements android.animation.ValueAnimator$AnimatorUpdateListener {
    final synthetic com.yunke.material.tools.photo.SmoothImageView a;

    SmoothImageView$a(com.yunke.material.tools.photo.SmoothImageView p1)
    {
        this.a = p1;
        return;
    }

    public declared_synchronized void onAnimationUpdate(android.animation.ValueAnimator p3)
    {
        com.yunke.material.tools.photo.SmoothImageView.b(this.a).c = ((Float) p3.getAnimatedValue("scale")).floatValue();
        com.yunke.material.tools.photo.SmoothImageView.b(this.a).f.a = ((Float) p3.getAnimatedValue("left")).floatValue();
        com.yunke.material.tools.photo.SmoothImageView.b(this.a).f.b = ((Float) p3.getAnimatedValue("top")).floatValue();
        com.yunke.material.tools.photo.SmoothImageView.b(this.a).f.c = ((Float) p3.getAnimatedValue("width")).floatValue();
        com.yunke.material.tools.photo.SmoothImageView.b(this.a).f.d = ((Float) p3.getAnimatedValue("height")).floatValue();
        com.yunke.material.tools.photo.SmoothImageView.c(this.a, ((Integer) p3.getAnimatedValue("alpha")).intValue());
        this.a.invalidate();
        ((android.app.Activity) this.a.getContext()).getWindow().getDecorView().invalidate();
        return;
    }
}
