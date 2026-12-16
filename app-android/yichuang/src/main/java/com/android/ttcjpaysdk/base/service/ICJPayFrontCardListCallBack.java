package com.android.ttcjpaysdk.base.service;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayFrontCardListCallBack extends ICJPayServiceCallBack {
    JSONObject getCommonParams();

    void onCardListResult(JSONObject jSONObject, int i);

    void onClose();
}
