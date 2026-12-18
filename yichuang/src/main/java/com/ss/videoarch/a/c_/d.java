package com.ss.videoarch.a.c_;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveURL.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class d {
    public final String a;
    public final String b;
    public String c;

    public d(String str, String str2, String str3) {
        this.c = null;
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public String a() {
        JSONObject jSONObject;
        try {
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (this.c != null) {
            jSONObject = new JSONObject(this.c);
            if (jSONObject == null && jSONObject.has("VCodec")) {
                String optString = jSONObject.optString("VCodec");
                if (TextUtils.isEmpty(optString)) {
                    return null;
                }
                return optString;
            }
        }
        jSONObject = null;
        return jSONObject == null ? null : null;
    }
}
