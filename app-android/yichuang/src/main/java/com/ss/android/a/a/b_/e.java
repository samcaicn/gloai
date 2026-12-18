package com.ss.android.a.a.b_;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BasicNameValuePair.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e implements com.ss.android.a.a.d, Cloneable {
    private final String a;
    private final String b;

    public e(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.a = str;
        this.b = str2;
    }

    @Override // com.ss.android.a.a.d
    public String a() {
        return this.a;
    }

    @Override // com.ss.android.a.a.d
    public String b() {
        return this.b;
    }

    public String toString() {
        int length = this.a.length();
        String str = this.b;
        if (str != null) {
            length += str.length() + 1;
        }
        com.ss.android.a.a.e_.b bVar = new com.ss.android.a.a.e_.b(length);
        bVar.a(this.a);
        if (this.b != null) {
            bVar.a("=");
            bVar.a(this.b);
        }
        return bVar.toString();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, com.ss.android.a.a.d.class)) {
            return false;
        }
        e eVar = (e) ZeusTransformUtils.preCheckCast(obj, e.class, "com.byted.broadcast.lite");
        return this.a.equals(eVar.a) && com.ss.android.a.a.e_.c.a(this.b, eVar.b);
    }

    public int hashCode() {
        return com.ss.android.a.a.e_.c.a(com.ss.android.a.a.e_.c.a(17, this.a), this.b);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
