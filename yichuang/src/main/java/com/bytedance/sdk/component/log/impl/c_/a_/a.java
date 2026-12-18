package com.bytedance.sdk.component.log.impl.c_.a_;

import android.text.TextUtils;
import com.bytedance.applog.server.Api;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: AdLogEvent.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a implements com.bytedance.sdk.component.log.impl.c_.a {
    protected JSONObject a;
    private b b;
    private byte c;
    private byte d;
    private long e;
    private long f;
    private long g;
    private String h;
    private String i;
    private byte j;
    private String k;

    public a(String str, JSONObject jSONObject) {
        this.i = str;
        this.a = jSONObject;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public b a() {
        return this.b;
    }

    private a() {
    }

    public String j() {
        return this.k;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public synchronized JSONObject g() {
        b bVar;
        if (this.a == null && (bVar = this.b) != null) {
            this.a = bVar.a(j());
        }
        return this.a;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public static com.bytedance.sdk.component.log.impl.c_.a c(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("type");
            int optInt2 = jSONObject.optInt("priority");
            a aVar = new a();
            aVar.a((byte) optInt);
            aVar.b((byte) optInt2);
            aVar.a(jSONObject.optJSONObject(Api.KEY_V1));
            aVar.a(jSONObject.optString("localId"));
            aVar.b(jSONObject.optString("genTime"));
            return aVar;
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public byte b() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public String c() {
        return this.i;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public byte d() {
        return this.c;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public void a(byte b) {
        this.c = b;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public void a(String str) {
        this.i = str;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public void b(String str) {
        this.h = str;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public void a(long j) {
        this.e = j;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public long h() {
        return this.e;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public void b(long j) {
        this.f = j;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public long i() {
        return this.f;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public void c(long j) {
        this.g = j;
    }

    public String k() {
        return this.h;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public void b(byte b) {
        this.d = b;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public byte e() {
        return this.d;
    }

    @Override // com.bytedance.sdk.component.log.impl.c_.a
    public String f() {
        if (TextUtils.isEmpty(this.i)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("localId", this.i);
            jSONObject.put(Api.KEY_V1, g());
            jSONObject.put("genTime", k());
            jSONObject.put("priority", (int) this.d);
            jSONObject.put("type", (int) this.c);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }
}
