package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InputDevice {
    private final android.view.InputDevice mTarget;

    public InputDevice(android.view.InputDevice inputDevice) {
        this.mTarget = inputDevice;
    }

    public boolean isFullKeyboard() {
        return this.mTarget.isFullKeyboard();
    }
}
