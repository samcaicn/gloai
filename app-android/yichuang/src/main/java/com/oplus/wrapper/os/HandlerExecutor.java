package com.oplus.wrapper.os;

import java.util.concurrent.Executor;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class HandlerExecutor {
    private final android.os.HandlerExecutor mHandlerExecutor;

    public HandlerExecutor(android.os.Handler handler) {
        this.mHandlerExecutor = new android.os.HandlerExecutor(handler);
    }

    public Executor getHandlerExecutor() {
        return this.mHandlerExecutor;
    }
}
