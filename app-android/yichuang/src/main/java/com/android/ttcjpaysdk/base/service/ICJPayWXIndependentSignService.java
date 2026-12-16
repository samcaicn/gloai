package com.android.ttcjpaysdk.base.service;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayWXIndependentSignService extends ICJPayService {
    void independentSign(Context context, String str, String str2, JSONObject jSONObject);
}
