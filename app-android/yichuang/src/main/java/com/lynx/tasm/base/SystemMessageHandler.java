package com.lynx.tasm.base;

import android.os.Handler;
import android.os.Message;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class SystemMessageHandler extends Handler {
    private long a;
    private boolean b;
    private boolean c = false;

    private native void nativeRunWork(long j);

    private SystemMessageHandler(long j) {
        this.a = 0L;
        this.b = false;
        this.a = j;
        this.b = true;
    }

    public static SystemMessageHandler create(long j) {
        return new SystemMessageHandler(j);
    }

    private void scheduleWork() {
        sendMessage(Message.obtain(this, 1));
    }

    private void scheduleDelayedWork(long j) {
        sendMessageDelayed(Message.obtain(this, 1), j);
    }

    private void stop() {
        this.b = false;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (this.b) {
            TraceEvent.a("Looper::handleMessage");
            nativeRunWork(this.a);
            TraceEvent.b("Looper::handleMessage");
        }
    }
}
