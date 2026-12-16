package com.bytedance.frameworks.baselib.network.http.storeregion;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface StoreRegionBridge {
    void onStoreIdcChanged(String str, String str2, String str3);

    void sendFeedbackLog(String str, String str2);

    void updateTncConfig(JSONObject jSONObject, String str, String str2, boolean z);
}
