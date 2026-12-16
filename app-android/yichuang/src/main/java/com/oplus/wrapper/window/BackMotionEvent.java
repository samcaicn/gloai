package com.oplus.wrapper.window;

import com.oplus.wrapper.view.RemoteAnimationTarget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BackMotionEvent {
    private final android.window.BackMotionEvent mBackMotionEvent;

    @Deprecated
    public BackMotionEvent(float touchX, float touchY, float progress, float velocityX, float velocityY, int swipeEdge, RemoteAnimationTarget departingAnimationTarget) {
        this.mBackMotionEvent = new android.window.BackMotionEvent(touchX, touchY, progress, velocityX, velocityY, false, swipeEdge, departingAnimationTarget.getRemoteAnimationTarget());
    }

    public BackMotionEvent(float touchX, float touchY, float progress, float velocityX, float velocityY, boolean triggerBack, int swipeEdge, RemoteAnimationTarget departingAnimationTarget) {
        this.mBackMotionEvent = new android.window.BackMotionEvent(touchX, touchY, progress, velocityX, velocityY, triggerBack, swipeEdge, departingAnimationTarget.getRemoteAnimationTarget());
    }

    public android.window.BackMotionEvent getBackMotionEvent() {
        return this.mBackMotionEvent;
    }

    public RemoteAnimationTarget getDepartingAnimationTarget() {
        return new RemoteAnimationTarget(this.mBackMotionEvent.getDepartingAnimationTarget());
    }

    public float getTouchX() {
        return this.mBackMotionEvent.getTouchX();
    }

    public float getTouchY() {
        return this.mBackMotionEvent.getTouchY();
    }
}
