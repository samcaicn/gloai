package com.oplus.wrapper.widget;

import android.view.WindowManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Toast {
    private final android.widget.Toast mToast;

    public Toast(android.widget.Toast toast) {
        this.mToast = toast;
    }

    public WindowManager.LayoutParams getWindowParams() {
        return this.mToast.getWindowParams();
    }
}
