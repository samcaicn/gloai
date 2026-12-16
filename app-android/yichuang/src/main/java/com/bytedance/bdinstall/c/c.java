package com.bytedance.bdinstall.c;

import com.bytedance.applog.server.Api;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RegisterMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class c extends com.bytedance.bdinstall.b.a.c {
    private long a = 0;
    private long b = 0;
    private int c = 0;
    private boolean d = false;
    private boolean e = false;
    private int f = 0;
    private int g = 0;
    private boolean h = false;

    public boolean c() {
        return this.h;
    }

    public void setResult(boolean z) {
        this.h = z;
    }

    public void a(int i) {
        this.g = i;
    }

    public int d() {
        return this.g;
    }

    public void b(int i) {
        this.f = i;
    }

    public int e() {
        return this.f;
    }

    public boolean f() {
        return this.e;
    }

    public void a(boolean z) {
        this.e = z;
    }

    public boolean g() {
        return this.d;
    }

    public void b(boolean z) {
        this.d = z;
    }

    public long h() {
        return this.c;
    }

    public long i() {
        return this.b - this.a;
    }

    public void c(int i) {
        this.c = i;
    }

    public void j() {
        if (this.a > 0) {
            return;
        }
        this.a = System.currentTimeMillis();
    }

    public void k() {
        if (this.b > 0) {
            return;
        }
        this.b = System.currentTimeMillis();
    }

    @Override // com.bytedance.bdinstall.b.a.c
    public void b() {
        this.a = 0L;
        this.b = 0L;
        this.c = 0;
        this.d = false;
        this.e = false;
        this.h = false;
    }

    @Override // com.bytedance.bdinstall.b.a.c
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("params_for_special", "uc_login");
            jSONObject.put(Api.KEY_DURATION, i());
            jSONObject.put("retry_count", h());
            jSONObject.put("is_first", f());
            jSONObject.put("did_change", g());
            jSONObject.put("is_new_user_mode", e());
            jSONObject.put("scene", d());
            jSONObject.put("result", c());
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }
}
