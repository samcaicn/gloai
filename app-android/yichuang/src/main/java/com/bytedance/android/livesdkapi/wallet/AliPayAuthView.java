package com.bytedance.android.livesdkapi.wallet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface AliPayAuthView {
    void hideAliPayBinding();

    void onAliPayAuthFailed(Exception exc);

    void onAliPayAuthSuccess();

    void showAliPayBinding();
}
