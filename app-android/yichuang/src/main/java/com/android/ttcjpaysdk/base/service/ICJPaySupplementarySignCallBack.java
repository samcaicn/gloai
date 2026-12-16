package com.android.ttcjpaysdk.base.service;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPaySupplementarySignCallBack {
    void onFirstInputCardInfo();

    void onFragmentNextBtnClick(int i);

    void onGotoAgreementDetail(String str, String str2);

    void onUpdateCardInfoResult(JSONObject jSONObject);
}
