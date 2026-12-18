package com.bytedance.android.livesdk.log;

import com.bytedance.android.live.core.monitor.f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MonitorLogger.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class m {
    private JSONObject a = new JSONObject();
    private JSONObject b = new JSONObject();

    public m a(String str, Object obj) {
        try {
            this.b.put(str, obj);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return this;
    }

    public m a(JSONObject jSONObject) {
        this.b = jSONObject;
        return this;
    }

    public void a(String str, int i) {
        glide.a(str, i, this.a, this.b);
    }
}
