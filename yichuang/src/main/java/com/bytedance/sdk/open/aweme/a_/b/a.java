package com.bytedance.sdk.open.aweme.a_.b;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class a {
    public String callerLocalEntry;
    public String callerPackage;
    public String callerVersion;
    public Bundle extras;
    public long sdkLaunchTime;
    public Bundle callbackExtras = new Bundle();
    public com.bytedance.sdk.open.aweme.c.a_.a openExtraData = null;

    public boolean checkArgs() {
        return true;
    }

    public void fromBundle(Bundle bundle) {
        this.callerPackage = bundle.getString("_bytedance_params_type_caller_package");
        this.callerVersion = bundle.getString("__bytedance_base_caller_version");
        this.extras = bundle.getBundle("_bytedance_params_extra");
        this.callerLocalEntry = bundle.getString("_bytedance_params_from_entry");
        this.sdkLaunchTime = bundle.getLong("_aweme_open_sdk_params_sdk_launch_time");
        Bundle bundle2 = bundle.getBundle("__aweme_open_sdk_params_callback_extra");
        this.callbackExtras = bundle2;
        if (bundle2 == null) {
            this.callbackExtras = new Bundle();
        }
        com.bytedance.sdk.open.aweme.c.a_.a a = com.bytedance.sdk.open.aweme.c.a_.a.a(bundle.getString("__aweme_open_sdk_params_open_extra_data"));
        if (a != null) {
            this.openExtraData = a;
        }
    }

    public String getCallerLocalEntry() {
        return this.callerLocalEntry;
    }

    public String getCallerPackage() {
        return this.callerPackage;
    }

    public String getCallerVersion() {
        return this.callerVersion;
    }

    public abstract int getType();

    public void toBundle(Bundle bundle) {
        bundle.putInt("_bytedance_params_type", getType());
        bundle.putBundle("_bytedance_params_extra", this.extras);
        bundle.putString("_bytedance_params_type_caller_package", this.callerPackage);
        bundle.putString("_bytedance_params_from_entry", this.callerLocalEntry);
        bundle.putString("_aweme_params_caller_open_sdk_common_name", "opensdk-common");
        bundle.putString("_aweme_params_caller_open_sdk_common_version", "0.2.0.10");
        bundle.putLong("_aweme_open_sdk_params_sdk_launch_time", System.currentTimeMillis());
        bundle.putBundle("__aweme_open_sdk_params_callback_extra", this.callbackExtras);
        com.bytedance.sdk.open.aweme.c.a_.a aVar = this.openExtraData;
        if (aVar != null) {
            bundle.putString("__aweme_open_sdk_params_open_extra_data", aVar.c());
        }
    }
}
