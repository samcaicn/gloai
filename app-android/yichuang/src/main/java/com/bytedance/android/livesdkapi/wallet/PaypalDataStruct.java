package com.bytedance.android.livesdkapi.wallet;

import com.bytedance.android.livesdkapi.app.AppConstants;
import com.google.gson.annotations.SerializedName;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class PaypalDataStruct {

    @SerializedName("available")
    public boolean mAvailable;

    @SerializedName("description")
    public String mDescription;

    @SerializedName("paypal_auth")
    public boolean mPaypalAuth;

    @SerializedName("unavailable_description")
    public String mUnavailableDescription;

    @SerializedName("url")
    public String mUrl;

    @SerializedName(AppConstants.BUNDLE_TITLE)
    public String mUrlTitle;

    public boolean ismPaypalAuth() {
        return this.mPaypalAuth;
    }

    public void setmPaypalAuth(boolean z) {
        this.mPaypalAuth = z;
    }

    public String getmUrl() {
        return this.mUrl;
    }

    public void setmUrl(String str) {
        this.mUrl = str;
    }

    public boolean ismAvailable() {
        return this.mAvailable;
    }

    public void setmAvailable(boolean z) {
        this.mAvailable = z;
    }

    public String getmUnavailableDescription() {
        return this.mUnavailableDescription;
    }

    public void setmUnavailableDescription(String str) {
        this.mUnavailableDescription = str;
    }

    public String getmDescription() {
        return this.mDescription;
    }

    public void setmDescription(String str) {
        this.mDescription = str;
    }

    public String getmUrlTitle() {
        return this.mUrlTitle;
    }

    public void setmUrlTitle(String str) {
        this.mUrlTitle = str;
    }
}
