package com.android.ttcjpaysdk.base.service;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayMultiProcessService extends ICJPayService {
    void pay(Context context, JSONObject jSONObject, String str, int i, String str2, String str3, String str4);

    void stop(Context context);
}
