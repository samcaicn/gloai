package com.oplus.wrapper.graphics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class RecordingCanvas {
    private final android.graphics.RecordingCanvas mRecordingCanvas;

    public RecordingCanvas(android.graphics.RecordingCanvas recordingCanvas) {
        this.mRecordingCanvas = recordingCanvas;
    }

    public void drawCircle(CanvasProperty<Float> cx, CanvasProperty<Float> cy, CanvasProperty<Float> radius, CanvasProperty<android.graphics.Paint> paint) {
        this.mRecordingCanvas.drawCircle(cx.getCanvasProperty(), cy.getCanvasProperty(), radius.getCanvasProperty(), paint.getCanvasProperty());
    }

    public void drawRoundRect(CanvasProperty<Float> left, CanvasProperty<Float> top, CanvasProperty<Float> right, CanvasProperty<Float> bottom, CanvasProperty<Float> rx, CanvasProperty<Float> ry, CanvasProperty<android.graphics.Paint> paint) {
        this.mRecordingCanvas.drawRoundRect(left.getCanvasProperty(), top.getCanvasProperty(), right.getCanvasProperty(), bottom.getCanvasProperty(), rx.getCanvasProperty(), ry.getCanvasProperty(), paint.getCanvasProperty());
    }
}
