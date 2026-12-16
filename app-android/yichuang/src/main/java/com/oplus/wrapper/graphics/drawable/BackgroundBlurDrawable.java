package com.oplus.wrapper.graphics.drawable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BackgroundBlurDrawable {
    private final com.android.internal.graphics.drawable.BackgroundBlurDrawable mTarget;

    public BackgroundBlurDrawable(com.android.internal.graphics.drawable.BackgroundBlurDrawable backgroundBlurDrawable) {
        this.mTarget = backgroundBlurDrawable;
    }

    public void setColor(int color) {
        this.mTarget.setColor(color);
    }

    public void setBlurRadius(int blurRadius) {
        this.mTarget.setBlurRadius(blurRadius);
    }

    public void setCornerRadius(float cornerRadius) {
        this.mTarget.setCornerRadius(cornerRadius);
    }
}
