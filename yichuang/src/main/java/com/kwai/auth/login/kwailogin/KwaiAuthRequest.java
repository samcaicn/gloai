package com.kwai.auth.login.kwailogin;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.kwai.auth.KwaiAuthAPI;
import com.kwai.auth.common.InternalRequest;
import com.kwai.auth.common.KwaiConstants;
import com.kwai.auth.login.kwailogin.applogin.LoginRequest;
import com.kwai.auth.login.kwailogin.h5login.H5LoginRequest;
import com.kwai.auth.utils.ResourceManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class KwaiAuthRequest {
    private static final String TAG = "GameKwaiLoginRequest";
    private String appId;
    private String authType;

    @KwaiConstants.LoginType
    private int loginType;
    private InternalRequest mRequest;

    @KwaiConstants.Platform
    private String[] platformArray;
    private String scope;
    private String state;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static final class Builder {

        @KwaiConstants.AuthMode
        private String authMode;

        @KwaiConstants.LoginType
        private int loginType;

        @KwaiConstants.Platform
        private String[] platformArray;
        private String state;

        public KwaiAuthRequest build() {
            KwaiAuthRequest kwaiAuthRequest = new KwaiAuthRequest();
            String appId = KwaiAuthAPI.getInstance().getAppId();
            if (!TextUtils.isEmpty(appId)) {
                kwaiAuthRequest.appId = appId;
                String appScope = KwaiAuthAPI.getInstance().getAppScope();
                if (!TextUtils.isEmpty(appScope)) {
                    kwaiAuthRequest.scope = appScope;
                    if (!TextUtils.isEmpty(this.state)) {
                        kwaiAuthRequest.setState(this.state);
                        int i = this.loginType;
                        if (i != 1 && i != 2) {
                            throw new IllegalArgumentException("loginType is illegal");
                        }
                        kwaiAuthRequest.setLoginType(i);
                        if (this.authMode.equals(KwaiConstants.AuthMode.AUTHORIZE)) {
                            kwaiAuthRequest.setAuthType(this.authMode);
                            String[] strArr = this.platformArray;
                            if (strArr == null || strArr.length == 0) {
                                this.platformArray = new String[]{"kwai_app"};
                            }
                            kwaiAuthRequest.setPlatformArray(this.platformArray);
                            kwaiAuthRequest.createRequest();
                            return kwaiAuthRequest;
                        }
                        throw new IllegalArgumentException("authMode is illegal");
                    }
                    throw new IllegalArgumentException("state is empty");
                }
                throw new IllegalArgumentException("scope is empty");
            }
            throw new IllegalArgumentException("appId is empty, please set in build.gradle");
        }

        public Builder setAuthMode(String str) {
            this.authMode = str;
            return this;
        }

        public Builder setLoginType(@KwaiConstants.LoginType int i) {
            this.loginType = i;
            return this;
        }

        public Builder setPlatformArray(@KwaiConstants.Platform String[] strArr) {
            this.platformArray = strArr;
            return this;
        }

        public Builder setState(String str) {
            this.state = str;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createRequest() {
        int i = this.loginType;
        if (i == 1) {
            this.mRequest = new LoginRequest(this.scope, this.state, this.authType);
        } else if (i == 2) {
            this.mRequest = new H5LoginRequest(this.scope, this.state, this.authType);
        }
        this.mRequest.setAppId(this.appId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toBundle(Activity activity, Bundle bundle) {
        this.mRequest.setPackageName(activity.getPackageName());
        this.mRequest.toBundle(activity.getApplicationContext(), bundle);
    }

    public boolean execute(final KwaiAuthAPI kwaiAuthAPI, final Activity activity, @KwaiConstants.Platform final String str) {
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        activity.runOnUiThread(new Runnable() { // from class: com.kwai.auth.login.kwailogin.KwaiAuthRequest.1
            @Override // java.lang.Runnable
            public void run() {
                Intent buildIntent = KwaiAuthRequest.this.mRequest.buildIntent(activity, str);
                Bundle bundle = new Bundle();
                KwaiAuthRequest.this.toBundle(activity, bundle);
                buildIntent.putExtras(bundle);
                try {
                    if (activity.isFinishing()) {
                        Log.e(KwaiAuthRequest.TAG, "Please don't finish activity");
                        return;
                    }
                    activity.startActivityForResult(buildIntent, 0);
                    if (KwaiAuthRequest.this.mRequest.hasForwardAnime()) {
                        Activity activity2 = activity;
                        activity2.overridePendingTransition(ResourceManager.findAnimByName(activity2, "kwai_fade_in"), 0);
                    }
                } catch (Exception unused) {
                    Log.e(KwaiAuthRequest.TAG, "Kwai activity not found");
                    kwaiAuthAPI.getLoginListener().onFailed("fail", 0, "Kwai activity not found");
                }
            }
        });
        return true;
    }

    public int getLoginType() {
        return this.loginType;
    }

    @KwaiConstants.Platform
    public String[] getPlatformArray() {
        return this.platformArray;
    }

    public String getState() {
        return this.state;
    }

    public void setAuthType(String str) {
        this.authType = str;
    }

    public void setLoginType(int i) {
        this.loginType = i;
    }

    public void setPlatformArray(@KwaiConstants.Platform String[] strArr) {
        this.platformArray = strArr;
    }

    public void setState(String str) {
        this.state = str;
    }

    private KwaiAuthRequest() {
    }
}
