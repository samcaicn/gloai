package com.bytedance.android.dy.sdk.api.feed;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public interface IGetMassTokenCallback {
    void onFail(String str);

    void onSuccess(JSONObject jSONObject);
}
