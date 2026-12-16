package com.bytedance.applog.monitor;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ReportData {
    static final String EVENT_NAME = "applog_trace";
    public String event = EVENT_NAME;
    public JSONObject jsonObject;

    public String getEvent() {
        return this.event;
    }

    public JSONObject getJsonObject() {
        return this.jsonObject;
    }

    public ReportData(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
    }
}
