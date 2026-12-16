package com.bytedance.bdinstall.c;

import com.bytedance.applog.server.Api;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ActivateMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends com.bytedance.bdinstall.b.a.c {
    private long a = 0;
    private long b = 0;
    private long c = 0;
    private boolean d = false;
    private int e = 0;
    private int f = 0;
    private boolean g = false;

    public boolean c() {
        return this.g;
    }

    public void setResult(boolean z) {
        this.g = z;
    }

    public void a(int i) {
        this.f = i;
    }

    public int d() {
        return this.f;
    }

    public void b(int i) {
        this.e = i;
    }

    public int e() {
        return this.e;
    }

    public boolean f() {
        return this.d;
    }

    public void a(boolean z) {
        this.d = z;
    }

    public void g() {
        if (this.a > 0) {
            return;
        }
        this.a = System.currentTimeMillis();
    }

    public void h() {
        if (this.b > 0) {
            return;
        }
        this.b = System.currentTimeMillis();
    }

    public long i() {
        return this.b - this.a;
    }

    public long j() {
        return this.c;
    }

    public void a(long j) {
        this.c = j;
    }

    @Override // com.bytedance.bdinstall.b.a.c
    public void b() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0L;
        this.d = false;
        this.g = false;
    }

    @Override // com.bytedance.bdinstall.b.a.c
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put(Api.KEY_DURATION, i());
            jSONObject.put("retry_count", j());
            jSONObject.put("is_first", f());
            jSONObject.put("is_new_user_mode", e());
            jSONObject.put("scene", d());
            jSONObject.put("result", c());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
