package com.tencent.liteav.base.util;

import android.os.MessageQueue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class d implements MessageQueue.IdleHandler {
    private final CustomHandler a;

    private d(CustomHandler customHandler) {
        this.a = customHandler;
    }

    public static MessageQueue.IdleHandler a(CustomHandler customHandler) {
        return new d(customHandler);
    }

    @Override // android.os.MessageQueue.IdleHandler
    public final boolean queueIdle() {
        return CustomHandler.a(this.a);
    }
}
