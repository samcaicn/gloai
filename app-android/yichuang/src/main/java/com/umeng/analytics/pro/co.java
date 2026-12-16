package com.umeng.analytics.pro;

/* compiled from: TMessage.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class co {
    public final String a;
    public final byte b;
    public final int c;

    public co() {
        this("", (byte) 0, 0);
    }

    public boolean a(co coVar) {
        return this.a.equals(coVar.a) && this.b == coVar.b && this.c == coVar.c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof co) {
            return a((co) obj);
        }
        return false;
    }

    public String toString() {
        return "<TMessage name:'" + this.a + "' type: " + ((int) this.b) + " seqid:" + this.c + ">";
    }

    public co(String str, byte b, int i) {
        this.a = str;
        this.b = b;
        this.c = i;
    }
}
