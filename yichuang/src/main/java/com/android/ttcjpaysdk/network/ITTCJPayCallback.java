package com.android.ttcjpaysdk.network;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ITTCJPayCallback {
    void onFailure(JSONObject jSONObject);

    void onResponse(JSONObject jSONObject);
}
