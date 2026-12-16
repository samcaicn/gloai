package com.oplus.wrapper.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Handler {
    private final android.os.Handler mHandler;

    public Handler(android.os.Handler handler) {
        this.mHandler = handler;
    }

    public final boolean hasMessagesOrCallbacks() {
        return this.mHandler.hasMessagesOrCallbacks();
    }

    public final void removeEqualMessages(int what, Object object) {
        this.mHandler.removeEqualMessages(what, object);
    }

    public static android.os.Handler getMain() {
        return android.os.Handler.getMain();
    }
}
