package com.oplus.wrapper.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class CanvasProperty<T> {
    private final android.graphics.CanvasProperty<T> mCanvasProperty;

    private CanvasProperty(android.graphics.CanvasProperty<T> canvasProperty) {
        this.mCanvasProperty = canvasProperty;
    }

    public static CanvasProperty<android.graphics.Paint> createPaint(android.graphics.Paint initialValue) {
        android.graphics.CanvasProperty<android.graphics.Paint> canvasProperty = android.graphics.CanvasProperty.createPaint(initialValue);
        return new CanvasProperty<>(canvasProperty);
    }

    public static CanvasProperty<Float> createFloat(float initialValue) {
        android.graphics.CanvasProperty<Float> canvasProperty = android.graphics.CanvasProperty.createFloat(initialValue);
        return new CanvasProperty<>(canvasProperty);
    }

    public android.graphics.CanvasProperty<T> getCanvasProperty() {
        return this.mCanvasProperty;
    }
}
