package com.kwai.auth.login.kwailogin.applogin;

import android.os.Bundle;
import com.kwai.auth.common.InternalResponse;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class LoginResponse extends InternalResponse {
    private static final String LOGIN_RESPONSE_PROP_ACCESS_TOKEN = "kwai_response_access_token";
    private static final String LOGIN_RESPONSE_PROP_CODE = "kwai_response_code";
    private static final String LOGIN_RESPONSE_PROP_EXPIRES_IN = "kwai_response_expires_in";
    private static final String LOGIN_RESPONSE_PROP_OPENID = "kwai_response_open_id";
    private static final String LOGIN_RESPONSE_PROP_OPEN_SECRET = "kwai_response_open_secret";
    private static final String LOGIN_RESPONSE_PROP_OPEN_STOKEN = "kwai_response_open_service_token";
    private static final String LOGIN_RESPONSE_PROP_STATE = "kwai_state";

    public LoginResponse(Bundle bundle) {
        fromBundle(bundle);
    }

    @Override // com.kwai.auth.common.InternalResponse
    public void fromBundle(Bundle bundle) {
        super.fromBundle(bundle);
        this.code = bundle.getString(LOGIN_RESPONSE_PROP_CODE);
        this.state = bundle.getString(LOGIN_RESPONSE_PROP_STATE);
        this.accessToken = bundle.getString(LOGIN_RESPONSE_PROP_ACCESS_TOKEN);
    }

    @Override // com.kwai.auth.common.InternalResponse
    public boolean isSuccess() {
        return 1 == getErrorCode();
    }
}
