package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Surface {
    private final android.view.Surface mSurface;

    public Surface() {
        this.mSurface = new android.view.Surface();
    }

    public Surface(android.view.Surface surface) {
        this.mSurface = surface;
    }

    public void destroy() {
        this.mSurface.destroy();
    }

    public android.view.Surface getSurface() {
        return this.mSurface;
    }
}
