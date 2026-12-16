package com.lynx.tasm.animation.b;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* compiled from: OpacityAnimation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class h extends Animation {
    private final View a;
    private final float b;
    private final float c;

    @Override // android.view.animation.Animation
    public boolean willChangeBounds() {
        return false;
    }

    public h(View view, float f, float f2) {
        this.a = view;
        this.b = f;
        this.c = f2 - f;
    }

    @Override // android.view.animation.Animation
    public void applyTransformation(float f, Transformation transformation) {
        this.a.setAlpha(this.b + (this.c * f));
    }
}
