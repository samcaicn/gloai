package com.bytedance.android.livehostapi.platform;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface TokenRefreshCallbackWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.livehostapi.platform.TokenRefreshCallback";

    void onFailed(Throwable th);

    void onSuccess(TokenInfoWrapper tokenInfoWrapper);
}
