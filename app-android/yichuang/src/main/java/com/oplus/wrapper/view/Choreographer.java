package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Choreographer {
    private final android.view.Choreographer mChoreographer;

    public Choreographer(android.view.Choreographer choreographer) {
        this.mChoreographer = choreographer;
    }

    public void postCallback(int callbackType, Runnable action, Object token) {
        this.mChoreographer.postCallback(callbackType, action, token);
    }

    public void removeCallbacks(int callbackType, Runnable action, Object token) {
        this.mChoreographer.removeCallbacks(callbackType, action, token);
    }

    public static android.view.Choreographer getSfInstance() {
        return android.view.Choreographer.getSfInstance();
    }

    public long getVsyncId() {
        return this.mChoreographer.getVsyncId();
    }
}
