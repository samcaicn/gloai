package com.android.ttcjpaysdk.base.network;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayCallback {
    void onFailure(JSONObject jSONObject);

    void onResponse(JSONObject jSONObject);
}
