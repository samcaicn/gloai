package com.android.ttcjpaysdk.base.service;

import android.app.Activity;
import android.content.Context;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayFrontMyBankCardService extends ICJPayService {
    void startFrontMyBankCard(Context context, JSONObject jSONObject);

    void startFrontMyBankCardProcess(Activity activity, ICJPayServiceCallBack iCJPayServiceCallBack, JSONObject jSONObject);
}
