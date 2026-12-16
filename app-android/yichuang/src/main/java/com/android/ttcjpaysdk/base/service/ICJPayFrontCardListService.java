package com.android.ttcjpaysdk.base.service;

import android.app.Activity;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayFrontCardListService extends ICJPayService {
    ICJPayFrontCardListCallBack getFrontCardCallBack();

    void release();

    void startCJPayFrontCardListMethodActivity(Activity activity, int i, int i2, String str, String str2, String str3, ArrayList arrayList, ICJPayFrontCardListCallBack iCJPayFrontCardListCallBack, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);
}
