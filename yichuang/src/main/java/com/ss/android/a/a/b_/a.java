package com.ss.android.a.a.b_;

/* compiled from: BasicHeader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a implements com.ss.android.a.a.b, Cloneable {
    private final String a;
    private final String b;

    public a(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.a = str;
        this.b = str2;
    }

    @Override // com.ss.android.a.a.b
    public String b() {
        return this.a;
    }

    @Override // com.ss.android.a.a.b
    public String c() {
        return this.b;
    }

    public String toString() {
        return d.a_.a(null, this).toString();
    }

    @Override // com.ss.android.a.a.b
    public com.ss.android.a.a.c[] d() throws com.ss.android.a.a.e {
        String str = this.b;
        return str != null ? c.a(str, (g) null) : new com.ss.android.a.a.c[0];
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
