package com.oplus.wrapper.view;

import android.graphics.Matrix;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class MotionEvent {
    private final android.view.MotionEvent mMotionEvent;

    public MotionEvent(android.view.MotionEvent motionEvent) {
        this.mMotionEvent = motionEvent;
    }

    public int getDisplayId() {
        return this.mMotionEvent.getDisplayId();
    }

    public void setDisplayId(int displayId) {
        this.mMotionEvent.setDisplayId(displayId);
    }

    public final void recycle() {
        this.mMotionEvent.recycle();
    }

    public android.view.MotionEvent copy() {
        return this.mMotionEvent.copy();
    }

    public final boolean isTouchEvent() {
        return this.mMotionEvent.isTouchEvent();
    }

    public void applyTransform(Matrix matrix) {
        this.mMotionEvent.applyTransform(matrix);
    }
}
