package com.oplus.wrapper.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Paint {
    private final android.graphics.Paint mTarget;

    public Paint(android.graphics.Paint paint) {
        this.mTarget = paint;
    }

    public boolean hasShadowLayer() {
        return this.mTarget.hasShadowLayer();
    }
}
