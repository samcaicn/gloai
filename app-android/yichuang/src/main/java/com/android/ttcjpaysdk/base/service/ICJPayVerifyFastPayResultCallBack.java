package com.android.ttcjpaysdk.base.service;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayVerifyFastPayResultCallBack {
    void onCancel();

    void onFailed(JSONObject jSONObject, boolean z);

    void onHideLoading(String str);

    void onShowLoading();

    void onSuccess(JSONObject jSONObject, boolean z);
}
