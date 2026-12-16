package com.kwai.auth.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.kwai.auth.common.KwaiConstants;
import java.io.Serializable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class InternalRequest implements Serializable {
    public static final String REQUEST_CALLING_PACKAGE = "kwai_request_calling_package";
    public static final String REQUEST_PROP_APP_ID = "kwai_request_app_id";
    public static final String REQUEST_PROP_COMMAND = "kwai_command";
    private static final long serialVersionUID = -851537070778335822L;
    public String appId;
    public boolean forwardAnime;
    public String packageName;

    public abstract Intent buildIntent(Activity activity, @KwaiConstants.Platform String str);

    public String getAppId() {
        return this.appId;
    }

    public abstract String getCommand();

    public boolean hasForwardAnime() {
        return this.forwardAnime;
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setPackageName(String str) {
        this.packageName = str;
    }

    public void toBundle(Context context, Bundle bundle) {
        bundle.putString("kwai_command", getCommand());
        bundle.putString(REQUEST_PROP_APP_ID, getAppId());
        bundle.putString(REQUEST_CALLING_PACKAGE, this.packageName);
    }
}
