package com.oplus.wrapper.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Message {
    private final android.os.Message mMessage;

    public Message(android.os.Message message) {
        this.mMessage = message;
    }

    public android.os.Message setCallback(Runnable runnable) {
        return this.mMessage.setCallback(runnable);
    }
}
