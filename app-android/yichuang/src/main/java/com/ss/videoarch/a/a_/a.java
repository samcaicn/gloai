package com.ss.videoarch.a.a_;

import android.util.Log;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LiveError.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a extends Error {
    public int a;
    public Map b;
    public long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i, String str, Map<String, String> map) {
        super(str);
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        this.a = i;
        this.b = map2;
        this.c = System.currentTimeMillis();
    }

    public String a() {
        if (this.b == null) {
            this.b = new HashMap();
        }
        JSONObject jSONObject = new JSONObject(this.b);
        try {
            jSONObject.put("timestamp", this.c);
            jSONObject.put("message", super.toString());
        } catch (JSONException e2) {
            Log.d("Live Error", e2.toString());
        }
        return jSONObject.toString();
    }

    @Override // java.lang.Throwable
    public String toString() {
        if (this.b == null) {
            this.b = new HashMap();
        }
        JSONObject jSONObject = new JSONObject(this.b);
        try {
            jSONObject.put("message", super.toString());
            jSONObject.put("code", this.a);
            jSONObject.put("timestamp", this.c);
        } catch (JSONException e2) {
            Log.d("Live Error", e2.toString());
        }
        return jSONObject.toString();
    }
}
