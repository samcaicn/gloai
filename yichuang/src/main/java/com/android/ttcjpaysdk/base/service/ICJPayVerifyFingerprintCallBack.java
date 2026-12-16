package com.android.ttcjpaysdk.base.service;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayVerifyFingerprintCallBack {
    void onFingerprintCancel(String str);

    void onFingerprintStart();

    void onTradeConfirmFailed(String str, String str2);

    void onTradeConfirmStart();
}
