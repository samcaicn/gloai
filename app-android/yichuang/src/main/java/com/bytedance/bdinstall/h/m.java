package com.bytedance.bdinstall.h;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: OaidModel.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class m {
    public final String a;
    public final String b;
    public final Boolean c;
    public final Long d;
    public final Long e;
    public final Integer f;
    public final Long g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(String str, String str2, Boolean bool, Long l, Long l2, Integer num, Long l3) {
        this.a = str;
        this.b = str2;
        this.c = bool;
        this.d = l;
        this.e = l2;
        this.f = num;
        this.g = l3;
    }

    public String toString() {
        return b().toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, String> a() {
        HashMap hashMap = new HashMap();
        j.a(hashMap, "id", this.a);
        j.a(hashMap, "req_id", this.b);
        j.a(hashMap, "is_track_limited", String.valueOf(this.c));
        j.a(hashMap, "take_ms", String.valueOf(this.d));
        j.a(hashMap, "time", String.valueOf(this.e));
        j.a(hashMap, "query_times", String.valueOf(this.f));
        j.a(hashMap, "hw_id_version_code", String.valueOf(this.g));
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        j.a(jSONObject, "id", this.a);
        j.a(jSONObject, "req_id", this.b);
        j.a(jSONObject, "is_track_limited", this.c);
        j.a(jSONObject, "take_ms", this.d);
        j.a(jSONObject, "time", this.e);
        j.a(jSONObject, "query_times", this.f);
        j.a(jSONObject, "hw_id_version_code", this.g);
        return jSONObject;
    }

    public static m a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new m(jSONObject.optString("id", null), jSONObject.optString("req_id", null), jSONObject.has("is_track_limited") ? Boolean.valueOf(jSONObject.optBoolean("is_track_limited")) : null, jSONObject.has("take_ms") ? Long.valueOf(jSONObject.optLong("take_ms", -1L)) : null, jSONObject.has("time") ? Long.valueOf(jSONObject.optLong("time", -1L)) : null, jSONObject.has("query_times") ? Integer.valueOf(jSONObject.optInt("query_times", -1)) : null, jSONObject.has("hw_id_version_code") ? Long.valueOf(jSONObject.optLong("hw_id_version_code", -1L)) : null);
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
