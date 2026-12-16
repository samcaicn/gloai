package com.tencent.liteav.base.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class s extends Handler {
    private int a;
    private boolean b;
    private final a c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface a {
        void onTimeout();
    }

    public s(Looper looper, a aVar) {
        super(looper);
        this.b = false;
        this.c = aVar;
    }

    public final void a(int i, int i2) {
        a();
        this.a = i2;
        this.b = true;
        sendEmptyMessageDelayed(0, i);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.b) {
            removeMessages(0);
            sendEmptyMessageDelayed(0, this.a);
        }
        a aVar = this.c;
        if (aVar != null) {
            aVar.onTimeout();
        }
    }

    public final void a() {
        while (hasMessages(0)) {
            removeMessages(0);
        }
        this.b = false;
    }
}
