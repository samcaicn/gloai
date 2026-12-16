package com.bytedance.android.dy.sdk.api.auth;

import android.app.Activity;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IAuthInjection {
    AuthToken getToken();

    void requestAuth(Activity activity, IAuthCallback iAuthCallback);
}
