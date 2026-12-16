package com.bytedance.android.dy.sdk.api.auth;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IAuthCallback {
    void onAuthFail(String str);

    void onAuthSuccess(AuthToken authToken);
}
