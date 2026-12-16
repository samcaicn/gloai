package com.bytedance.android.dy.sdk.api.login;

import android.app.Activity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface AoAuthInjection {
    AoAuthToken getHostAccessToken();

    void requestAuth(Activity activity, Boolean bool, AoRequestAuthCallback aoRequestAuthCallback);

    void revokeToken(AoAuthToken aoAuthToken);
}
