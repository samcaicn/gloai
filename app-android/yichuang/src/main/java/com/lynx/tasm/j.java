package com.lynx.tasm;

import com.bytedance.android.livesdkapi.roomplayer.PlayerMonitorEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LynxError.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class j {
    private int a;
    private String b;
    private JSONObject c;

    public j(String str, int i) {
        this.b = "";
        this.a = i;
        this.b = str;
    }

    public j(JSONObject jSONObject, int i) {
        this.b = "";
        this.c = jSONObject;
        this.a = i;
        try {
            if (jSONObject.has(PlayerMonitorEvent.LEVEL_ERROR)) {
                this.b = this.c.getString(PlayerMonitorEvent.LEVEL_ERROR);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public int a() {
        return this.a;
    }

    public String b() {
        JSONObject jSONObject = this.c;
        return jSONObject == null ? this.b : jSONObject.toString();
    }

    public String toString() {
        return "{\"code\": " + this.a + ",\"msg\":" + b() + "}";
    }
}
