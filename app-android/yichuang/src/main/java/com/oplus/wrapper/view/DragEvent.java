package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class DragEvent {
    private final android.view.DragEvent mDragEvent;

    public DragEvent(android.view.DragEvent dragEvent) {
        this.mDragEvent = dragEvent;
    }

    public android.view.SurfaceControl getDragSurface() {
        return this.mDragEvent.getDragSurface();
    }

    public float getOffsetX() {
        return this.mDragEvent.getOffsetX();
    }

    public float getOffsetY() {
        return this.mDragEvent.getOffsetY();
    }
}
