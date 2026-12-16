package com.oplus.wrapper.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RectF {
    private final android.graphics.RectF mTarget;

    public RectF(android.graphics.RectF rectF) {
        this.mTarget = rectF;
    }

    public void scale(float scale) {
        this.mTarget.scale(scale);
    }

    public android.graphics.RectF getRectF() {
        return this.mTarget;
    }
}
