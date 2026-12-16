package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class KeyEvent {
    public static final int KEYCODE_SYSTEM_FINGERPRINT_KEYMODE = getFingerPrintKeyMode();
    private final android.view.KeyEvent mKeyEvent;

    public KeyEvent(android.view.KeyEvent keyEvent) {
        this.mKeyEvent = keyEvent;
    }

    public final void setDisplayId(int displayId) {
        this.mKeyEvent.setDisplayId(displayId);
    }

    public final void recycle() {
        this.mKeyEvent.recycle();
    }

    public static android.view.KeyEvent obtain(long downTime, long eventTime, int action, int code, int repeat, int metaState, int deviceId, int scanCode, int flags, int source, int displayId, String characters) {
        return android.view.KeyEvent.obtain(downTime, eventTime, action, code, repeat, metaState, deviceId, scanCode, flags, source, displayId, characters);
    }

    private static int getFingerPrintKeyMode() {
        return 317;
    }
}
