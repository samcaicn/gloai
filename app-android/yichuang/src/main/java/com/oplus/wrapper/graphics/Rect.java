package com.oplus.wrapper.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Rect {
    private final android.graphics.Rect mTarget;

    public Rect(android.graphics.Rect rect) {
        this.mTarget = rect;
    }

    public void scale(float scale) {
        this.mTarget.scale(scale);
    }

    public android.graphics.Rect getRect() {
        return this.mTarget;
    }

    public void inset(android.graphics.Rect insets) {
        this.mTarget.inset(insets);
    }

    public boolean isValid() {
        return this.mTarget.isValid();
    }
}
