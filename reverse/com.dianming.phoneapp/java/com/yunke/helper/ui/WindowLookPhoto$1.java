package com.yunke.helper.ui;
 class WindowLookPhoto$1 extends android.animation.AnimatorListenerAdapter {
    final synthetic com.yunke.common.net.entity.material.ImageViewLocationEntity a;
    final synthetic com.yunke.helper.ui.WindowLookPhoto b;

    WindowLookPhoto$1(com.yunke.helper.ui.WindowLookPhoto p1, com.yunke.common.net.entity.material.ImageViewLocationEntity p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onAnimationEnd(android.animation.Animator p4)
    {
        super.onAnimationEnd(p4);
        com.yunke.helper.ui.WindowLookPhoto.d(this.b).setVisibility(0);
        com.yunke.common.h.a().i(this.b.getContext(), this.a.getUrl(), com.yunke.helper.ui.WindowLookPhoto.d(this.b));
        return;
    }
}
