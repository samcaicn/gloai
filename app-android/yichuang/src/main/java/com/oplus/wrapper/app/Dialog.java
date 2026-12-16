package com.oplus.wrapper.app;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class Dialog {
    private final android.app.Dialog mDialog;

    public Dialog(android.app.Dialog dialog) {
        this.mDialog = dialog;
    }

    public void setDismissOverride(Runnable override) {
        this.mDialog.setDismissOverride(override);
    }
}
