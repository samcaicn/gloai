package com.bytedance.android.livesdkapi.performance;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IStallCallback {
    void onBlockReady(long j, int i, long j2);

    void onFpsReady(double d, JSONObject jSONObject);
}
