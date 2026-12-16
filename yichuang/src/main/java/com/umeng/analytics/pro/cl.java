package com.umeng.analytics.pro;

/* compiled from: TField.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class cl {
    public final String a;
    public final byte b;
    public final short c;

    public cl() {
        this("", (byte) 0, (short) 0);
    }

    public boolean a(cl clVar) {
        return this.b == clVar.b && this.c == clVar.c;
    }

    public String toString() {
        return "<TField name:'" + this.a + "' type:" + ((int) this.b) + " field-id:" + ((int) this.c) + ">";
    }

    public cl(String str, byte b, short s) {
        this.a = str;
        this.b = b;
        this.c = s;
    }
}
