package com.android.ttcjpaysdk.base.service;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayVerifyQueryParams {
    String getAppId();

    JSONObject getHttpRiskInfo(boolean z);

    String getMerchantId();

    JSONObject getProcessInfo();

    int getQueryResultTimes();

    String getTradeNo();
}
