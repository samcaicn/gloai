package com.bytedance.android.live.base.c_;

/* compiled from: ApiServerException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class b extends a {

    /* renamed from: a, reason: collision with root package name */
    private String f2149a;

    /* renamed from: b, reason: collision with root package name */
    private String f2150b;

    /* renamed from: c, reason: collision with root package name */
    private String f2151c;
    private boolean d;
    private String e;

    public b(int i) {
        super(i);
    }

    public b a(String str) {
        this.f2149a = str;
        return this;
    }

    public String a() {
        return this.f2149a;
    }

    public b b(String str) {
        this.f2150b = str;
        return this;
    }

    public String c() {
        return this.f2150b;
    }

    public String d() {
        return this.f2151c;
    }

    public b c(String str) {
        this.f2151c = str;
        return this;
    }

    public String e() {
        return this.e;
    }

    public b d(String str) {
        this.e = str;
        return this;
    }

    public boolean f() {
        return this.d;
    }

    public b a(boolean z) {
        this.d = z;
        return this;
    }

    @Override // com.bytedance.android.live.base.c_.a, java.lang.Throwable
    public String getMessage() {
        return " TYPE = ApiServerException, errorMsg = " + this.f2149a + " extra = " + this.e + " " + super.getMessage();
    }
}
