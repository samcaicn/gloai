package com.android.ttcjpaysdk.base.service;

import android.app.Activity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayAliPaymentService extends ICJPayBasisPaymentService {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnSignResultCallback {
        void onResult(int i, String str);
    }

    void independentSign(Activity activity, String str, String str2, String str3, OnSignResultCallback onSignResultCallback);
}
