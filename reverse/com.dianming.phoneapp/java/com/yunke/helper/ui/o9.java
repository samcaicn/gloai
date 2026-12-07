package com.yunke.helper.ui;
public final synthetic class o9 implements android.animation.ValueAnimator$AnimatorUpdateListener {
    public final synthetic com.yunke.helper.ui.WindowLookPhoto a;
    public final synthetic com.yunke.common.net.entity.material.ImageViewLocationEntity b;
    public final synthetic int c;
    public final synthetic int d;
    public final synthetic int e;
    public final synthetic int f;

    public synthetic o9(com.yunke.helper.ui.WindowLookPhoto p1, com.yunke.common.net.entity.material.ImageViewLocationEntity p2, int p3, int p4, int p5, int p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        return;
    }

    public final void onAnimationUpdate(android.animation.ValueAnimator p8)
    {
        com.yunke.helper.ui.WindowLookPhoto.b(this.a, this.b, this.c, this.d, this.e, this.f, p8);
        return;
    }
}
