package com.bytedance.android.dy.sdk.api.login;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface AoRequestAuthCallback {
    void onAuthFail(String str);

    void onAuthSuccess(AoAuthToken aoAuthToken);
}
