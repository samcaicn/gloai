package com.six.nicevideoplayer;

import android.content.Context;
import android.view.TextureView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class NiceTextureView2 extends TextureView {
    public int a;
    public int b;

    public NiceTextureView2(Context context) {
        super(context);
    }

    public void a(int i, int i2) {
        if (this.b == i || this.a == i2) {
            return;
        }
        this.b = i;
        this.a = i2;
        requestLayout();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(this.b, this.a);
    }

    @Override // android.view.View
    public void setRotation(float f2) {
        if (f2 != getRotation()) {
            super.setRotation(f2);
            requestLayout();
        }
    }
}
