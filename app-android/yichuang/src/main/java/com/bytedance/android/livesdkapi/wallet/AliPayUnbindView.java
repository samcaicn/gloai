package com.bytedance.android.livesdkapi.wallet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface AliPayUnbindView {
    void hideAliPayUnBinding();

    void onUnBindAliPayFailed(Exception exc);

    void onUnBindAliPaySuccess();

    void showAliPayUnBinding();
}
