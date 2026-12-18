package com.bytedance.android.live.base.c_;

/* compiled from: ApiException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends Exception {

    /* renamed from: a, reason: collision with root package name */
    private final int f2148a;

    public a(int i) {
        this.f2148a = i;
    }

    public int b() {
        return this.f2148a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return " TYPE = ApiException, errorCode = " + this.f2148a + " " + super.getMessage();
    }
}
