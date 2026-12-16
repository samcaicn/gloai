package com.android.ttcjpaysdk.base.service;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayBasisPaymentService extends ICJPayService {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnPayResultCallback {
        void onCancel(int i);

        void onDisplayCMBEnterToast(Context context, String str);

        void onEvent(String str, String str2);

        void onFailure(int i);

        void onShowErrorInfo(Context context, String str);

        void onSuccess(int i);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface OnResultCallback {
        void onResult(JSONObject jSONObject);
    }

    void executePay(Context context, String str, JSONObject jSONObject, OnPayResultCallback onPayResultCallback, OnResultCallback onResultCallback);

    void pay(Context context, String str, String str2, OnPayResultCallback onPayResultCallback, OnResultCallback onResultCallback, JSONObject jSONObject);

    void releasePaySession();
}
