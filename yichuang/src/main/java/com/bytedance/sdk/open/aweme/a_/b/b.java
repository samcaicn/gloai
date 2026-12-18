package com.bytedance.sdk.open.aweme.a_.b;

import android.os.Bundle;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class b {
    public int errorCode;
    public String errorMsg;
    public Bundle extras;
    public Bundle callbackExtras = new Bundle();
    public com.bytedance.sdk.open.aweme.c.a_.a openExtraData = null;

    public boolean checkArgs() {
        return true;
    }

    public void fromBundle(Bundle bundle) {
        this.errorCode = bundle.getInt("_bytedance_params_error_code");
        this.errorMsg = bundle.getString("_bytedance_params_error_msg");
        this.extras = bundle.getBundle("_bytedance_params_extra");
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

    public abstract int getType();

    public boolean isCancel() {
        return this.errorCode == -2;
    }

    public boolean isSuccess() {
        return this.errorCode == 0;
    }

    public void toBundle(Bundle bundle) {
        bundle.putInt("_bytedance_params_error_code", this.errorCode);
        bundle.putString("_bytedance_params_error_msg", this.errorMsg);
        bundle.putInt("_bytedance_params_type", getType());
        bundle.putBundle("_bytedance_params_extra", this.extras);
        bundle.putBundle("__aweme_open_sdk_params_callback_extra", this.callbackExtras);
        com.bytedance.sdk.open.aweme.c.a_.a aVar = this.openExtraData;
        if (aVar != null) {
            bundle.putString("__aweme_open_sdk_params_open_extra_data", aVar.c());
        }
    }
}
