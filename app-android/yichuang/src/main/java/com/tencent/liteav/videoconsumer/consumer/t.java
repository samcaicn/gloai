package com.tencent.liteav.videoconsumer.consumer;

import android.os.Handler;
import android.os.Message;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class t implements Handler.Callback {
    private final j a;

    private t(j jVar) {
        this.a = jVar;
    }

    public static Handler.Callback a(j jVar) {
        return new t(jVar);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return this.a.a(message);
    }
}
