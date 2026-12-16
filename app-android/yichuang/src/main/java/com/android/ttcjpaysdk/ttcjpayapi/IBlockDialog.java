package com.android.ttcjpaysdk.ttcjpayapi;

import android.app.Activity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface IBlockDialog {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface IDialogCallback {
        void onClose();
    }

    void showBlockDialog(Activity activity, boolean z, IDialogCallback iDialogCallback);
}
