package com.bytedance.sdk.open.aweme.c.c;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f {
    private long a;
    private String b;
    private JSONObject c;
    private JSONObject d;
    private long e;

    public f(long j, String str, JSONObject jSONObject, JSONObject jSONObject2, long j2) {
        this.a = j;
        this.b = str;
        this.c = jSONObject;
        this.d = jSONObject2;
        this.e = j2;
    }

    public static f a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            long optLong = jSONObject.optLong("update_time");
            JSONObject optJSONObject = jSONObject.optJSONObject("vid_info");
            if (optJSONObject == null) {
                optJSONObject = new JSONObject();
            }
            JSONObject jSONObject2 = optJSONObject;
            String optString = jSONObject.optString("ctx_info");
            String str2 = TextUtils.isEmpty(optString) ? null : optString;
            long optLong2 = jSONObject.optLong("settings_time");
            JSONObject optJSONObject2 = jSONObject.optJSONObject("settings_json");
            if (optJSONObject2 == null) {
                optJSONObject2 = new JSONObject();
            }
            return new f(optLong, str2, optJSONObject2, jSONObject2, optLong2);
        } catch (Exception e) {
            com.bytedance.sdk.open.aweme.f.d.c("SettingsModel", e.getMessage());
            return null;
        }
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("update_time", this.a);
            jSONObject.put("vid_info", this.d);
            jSONObject.put("ctx_info", this.b);
            jSONObject.put("settings_time", this.e);
            jSONObject.put("settings_json", this.c);
        } catch (JSONException e) {
            com.bytedance.sdk.open.aweme.f.d.c("SettingsModel", "toJson", e);
        }
        return jSONObject;
    }

    public boolean b() {
        return (this.a == 0 || this.e == 0) ? false : true;
    }

    public long c() {
        return this.a;
    }

    public String d() {
        return this.b;
    }

    public JSONObject e() {
        return this.c;
    }

    public JSONObject f() {
        return this.d;
    }

    public long g() {
        return this.e;
    }
}
