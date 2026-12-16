package com.bytedance.android.livesdkapi.wallet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface BankCardUnbindView {
    void hideBankCardUnBinding();

    void onUnBindBankCardFailed(Exception exc);

    void onUnBindBankCardSuccess();

    void showBankCardUnBinding();
}
