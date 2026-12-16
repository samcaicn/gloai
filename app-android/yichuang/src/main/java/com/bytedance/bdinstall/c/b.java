package com.bytedance.bdinstall.c;

import com.bytedance.applog.server.Api;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ParamsMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b extends com.bytedance.bdinstall.b.a.c {
    private int a = 0;
    private int b = 0;
    private int c = 0;
    private long d = 0;

    public int getType() {
        return this.a;
    }

    public void a(int i) {
        this.a = i;
    }

    public int c() {
        return this.b;
    }

    public void b(int i) {
        this.b = i;
    }

    public int d() {
        return this.c;
    }

    public void c(int i) {
        this.c = i;
    }

    public void a(long j) {
        this.d = j;
    }

    public long e() {
        return this.d;
    }

    @Override // com.bytedance.bdinstall.b.a.c
    public void b() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0L;
    }

    @Override // com.bytedance.bdinstall.b.a.c
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put(Api.KEY_DURATION, e());
            jSONObject.put("type", getType());
            jSONObject.put("state", c());
            jSONObject.put("flag", d());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
