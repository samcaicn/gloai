package com.oplus.wrapper.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Insets {
    private final android.graphics.Insets mTarget;

    public Insets(android.graphics.Insets target) {
        this.mTarget = target;
    }

    public android.graphics.Rect toRect() {
        return this.mTarget.toRect();
    }
}
