package com.oplus.wrapper.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Canvas {
    private final android.graphics.Canvas mCanvas;

    public Canvas(android.graphics.Canvas canvas) {
        this.mCanvas = canvas;
    }

    public static void freeCaches() {
        android.graphics.Canvas.freeCaches();
    }

    public static void freeTextLayoutCaches() {
        android.graphics.Canvas.freeTextLayoutCaches();
    }

    public void release() {
        this.mCanvas.release();
    }

    public void setHwFeaturesInSwModeEnabled(boolean enabled) {
        this.mCanvas.setHwFeaturesInSwModeEnabled(enabled);
    }
}
