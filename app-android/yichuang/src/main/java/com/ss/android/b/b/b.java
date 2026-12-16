package com.ss.android.b.b;

/* compiled from: Host.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b extends a {

    /* renamed from: d, reason: collision with root package name */
    private String f173d;

    /* renamed from: e, reason: collision with root package name */
    private String f174e;

    /* renamed from: f, reason: collision with root package name */
    private long f175f;

    public b(String str, String str2) {
        this.f173d = str;
        this.f174e = str2;
    }

    public String e() {
        return this.f173d;
    }

    public String f() {
        return this.f174e;
    }

    public boolean a(b bVar) {
        return bVar != null && bVar.e().equals(e()) && bVar.f().equals(f());
    }

    @Override // com.ss.android.b.b.a
    public String d() {
        return f() + "://" + e();
    }

    @Override // com.ss.android.b.b.a
    public String toString() {
        return "Host{weightTime=" + this.f175f + ", schema='" + this.f174e + "', host='" + this.f173d + "'}";
    }
}
