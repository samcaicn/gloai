package com.android.ttcjpaysdk.base.service;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayFrontCounterService extends ICJPayService {
    void preLoad();

    void startFrontETCounterActivity(Context context, String str, JSONObject jSONObject, String str2, String str3, boolean z);

    void startFrontStandardCounterActivity(Context context, String str, JSONObject jSONObject, String str2, String str3, boolean z, JSONObject jSONObject2);
}
