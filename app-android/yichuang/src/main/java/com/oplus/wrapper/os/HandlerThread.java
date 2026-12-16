package com.oplus.wrapper.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class HandlerThread {
    private final android.os.HandlerThread mTarget;

    public HandlerThread(android.os.HandlerThread handlerThread) {
        this.mTarget = handlerThread;
    }

    public android.os.Handler getThreadHandler() {
        return this.mTarget.getThreadHandler();
    }
}
