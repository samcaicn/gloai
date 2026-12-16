package com.android.internal.graphics;

import android.animation.AnimationHandler;
import android.view.Choreographer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class SfVsyncFrameCallbackProvider implements AnimationHandler.AnimationFrameCallbackProvider {
    private final Choreographer mChoreographer;

    public SfVsyncFrameCallbackProvider() {
        this.mChoreographer = Choreographer.getSfInstance();
    }

    public SfVsyncFrameCallbackProvider(Choreographer choreographer) {
        this.mChoreographer = choreographer;
    }

    public void postFrameCallback(Choreographer.FrameCallback callback) {
        this.mChoreographer.postFrameCallback(callback);
    }

    public void postCommitCallback(Runnable runnable) {
        this.mChoreographer.postCallback(4, runnable, null);
    }

    public long getFrameTime() {
        return this.mChoreographer.getFrameTime();
    }

    public long getFrameDelay() {
        return Choreographer.getFrameDelay();
    }

    public void setFrameDelay(long delay) {
        Choreographer.setFrameDelay(delay);
    }
}
