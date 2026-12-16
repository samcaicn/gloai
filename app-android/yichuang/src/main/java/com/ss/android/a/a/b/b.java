package com.ss.android.a.a.b;

import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: BasicHeaderElement.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b implements com.ss.android.a.a.c, Cloneable {
    private final String a;
    private final String b;
    private final com.ss.android.a.a.d[] c;

    public b(String str, String str2, com.ss.android.a.a.d[] dVarArr) {
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        this.a = str;
        this.b = str2;
        if (dVarArr != null) {
            this.c = dVarArr;
        } else {
            this.c = new com.ss.android.a.a.d[0];
        }
    }

    @Override // com.ss.android.a.a.c
    public String a() {
        return this.a;
    }

    @Override // com.ss.android.a.a.c
    public String b() {
        return this.b;
    }

    @Override // com.ss.android.a.a.c
    public com.ss.android.a.a.d[] c() {
        return (com.ss.android.a.a.d[]) this.c.clone();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, com.ss.android.a.a.c.class)) {
            return false;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite");
        return this.a.equals(bVar.a) && com.ss.android.a.a.e.c.a(this.b, bVar.b) && com.ss.android.a.a.e.c.a((Object[]) this.c, (Object[]) bVar.c);
    }

    public int hashCode() {
        int a = com.ss.android.a.a.e.c.a(com.ss.android.a.a.e.c.a(17, this.a), this.b);
        int i = 0;
        while (true) {
            com.ss.android.a.a.d[] dVarArr = this.c;
            if (i >= dVarArr.length) {
                return a;
            }
            a = com.ss.android.a.a.e.c.a(a, dVarArr[i]);
            i++;
        }
    }

    public String toString() {
        com.ss.android.a.a.e.b bVar = new com.ss.android.a.a.e.b(64);
        bVar.a(this.a);
        if (this.b != null) {
            bVar.a("=");
            bVar.a(this.b);
        }
        for (int i = 0; i < this.c.length; i++) {
            bVar.a("; ");
            bVar.a(this.c[i]);
        }
        return bVar.toString();
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
