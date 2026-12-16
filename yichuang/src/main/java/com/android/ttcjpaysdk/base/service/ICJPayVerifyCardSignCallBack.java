package com.android.ttcjpaysdk.base.service;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayVerifyCardSignCallBack {
    void onCardSignFailed(String str);

    void onCardSignStart();

    void onCardSignSuccess();

    void onTradeConfirmFailed(String str);

    void onTradeConfirmStart();
}
