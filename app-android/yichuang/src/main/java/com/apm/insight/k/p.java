package com.apm.insight.k;

import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final int f709a;

    /* renamed from: b, reason: collision with root package name */
    private String f710b;

    /* renamed from: c, reason: collision with root package name */
    private JSONObject f711c;
    private byte[] d;

    public p(int i) {
        this.f709a = i;
    }

    public p(int i, Throwable th) {
        this.f709a = i;
        if (th != null) {
            this.f710b = th.getMessage();
        }
    }

    public p(int i, JSONObject jSONObject) {
        this.f709a = i;
        this.f711c = jSONObject;
    }

    public p(int i, byte[] bArr) {
        this.f709a = i;
        this.d = bArr;
    }

    public boolean a() {
        return this.f709a != 207;
    }

    public byte[] b() {
        return this.d;
    }
}
