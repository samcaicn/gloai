package com.ss.videoarch.a.c_;

import org.json.JSONObject;

/* compiled from: LivePullData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {
    String a;
    String b;
    c c;

    public b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("options").getJSONObject("default_quality");
            this.a = jSONObject2.getString("name");
            this.b = jSONObject2.getString("sdk_key");
            this.c = new c(new JSONObject(jSONObject.getString("stream_data")));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public String a() {
        return this.b;
    }

    public c b() {
        return this.c;
    }
}
