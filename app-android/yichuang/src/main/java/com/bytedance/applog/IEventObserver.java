package com.bytedance.applog;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IEventObserver {
    public static final int STAGE_PRE_PROCESS = 2;
    public static final int STAGE_PRE_RECEIVE = 1;
    public static final int STAGE_PRE_STORE = 0;

    void onEvent(String str, String str2, String str3, long j, long j2, String str4);

    void onEventV3(String str, JSONObject jSONObject);

    void onMiscEvent(String str, JSONObject jSONObject);
}
