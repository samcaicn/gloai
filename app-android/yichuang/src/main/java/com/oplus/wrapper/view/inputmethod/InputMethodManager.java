package com.oplus.wrapper.view.inputmethod;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InputMethodManager {
    private final android.view.inputmethod.InputMethodManager mInputMethodManager;

    public InputMethodManager(android.view.inputmethod.InputMethodManager inputMethodManager) {
        this.mInputMethodManager = inputMethodManager;
    }

    public int getInputMethodWindowVisibleHeight() {
        return this.mInputMethodManager.getInputMethodWindowVisibleHeight();
    }
}
