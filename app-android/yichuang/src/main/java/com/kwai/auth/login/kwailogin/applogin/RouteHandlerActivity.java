package com.kwai.auth.login.kwailogin.applogin;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.kwai.auth.KwaiAuthAPI;
import com.kwai.auth.common.InternalResponse;
import com.kwai.auth.common.KwaiConstants;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class RouteHandlerActivity extends Activity {
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        try {
            KwaiAuthAPI kwaiAuthAPI = KwaiAuthAPI.getInstance();
            if (intent != null) {
                try {
                    if (intent.getExtras() != null) {
                        kwaiAuthAPI.handleResponse(new LoginResponse(getIntent().getExtras()), this);
                        return;
                    }
                } catch (Throwable th) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt(InternalResponse.RESPONSE_PROP_ERROR_CODE, KwaiConstants.CODE_FAIL_APP_BAD_RETURN);
                    bundle2.putString(InternalResponse.RESPONSE_PROP_ERROR_MSG, "route exception = " + th.getMessage());
                    kwaiAuthAPI.handleResponse(new LoginResponse(bundle2), this);
                    setIntent(null);
                    finish();
                    return;
                }
            }
            Log.e(RouteHandlerActivity.class.getSimpleName(), "null intent");
            Bundle bundle3 = new Bundle();
            bundle3.putInt(InternalResponse.RESPONSE_PROP_ERROR_CODE, KwaiConstants.CODE_FAIL_APP_BAD_RETURN);
            bundle3.putString(InternalResponse.RESPONSE_PROP_ERROR_MSG, "route null intent");
            kwaiAuthAPI.handleResponse(new LoginResponse(bundle3), this);
        } catch (IllegalStateException e) {
            Log.e(RouteHandlerActivity.class.getSimpleName(), e.getMessage());
            setIntent(null);
            finish();
        }
    }
}
