package com.tencent.liteav.base.util;

import android.os.MessageQueue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class e implements Runnable {
    private final CustomHandler a;
    private final MessageQueue.IdleHandler b;

    private e(CustomHandler customHandler, MessageQueue.IdleHandler idleHandler) {
        this.a = customHandler;
        this.b = idleHandler;
    }

    public static Runnable a(CustomHandler customHandler, MessageQueue.IdleHandler idleHandler) {
        return new e(customHandler, idleHandler);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CustomHandler.a(this.a, this.b);
    }
}
