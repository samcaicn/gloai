package com.yunke.base.widget;
final class CountDownLoadingAnimImageView$animator$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.base.widget.CountDownLoadingAnimImageView this$0;

    public CountDownLoadingAnimImageView$animator$2(com.yunke.base.widget.CountDownLoadingAnimImageView p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final android.animation.ObjectAnimator invoke()
    {
        long v0_4 = new float[2];
        v0_4 = {1135869952, 0};
        android.animation.ObjectAnimator v2_2 = android.animation.ObjectAnimator.ofFloat(this.this$0, "rotation", v0_4);
        v2_2.setRepeatCount(-1);
        v2_2.setRepeatMode(1);
        v2_2.setInterpolator(new android.view.animation.LinearInterpolator());
        v2_2.setDuration(1000);
        return v2_2;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
