package com.ss.android.a.a.b;

/* compiled from: ParserCursor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class h {
    private final int a;
    private final int b;
    private int c;

    public h(int i, int i2) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("Lower bound cannot be negative");
        }
        if (i > i2) {
            throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
        }
        this.a = i;
        this.b = i2;
        this.c = i;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public void a(int i) {
        if (i < this.a) {
            throw new IndexOutOfBoundsException();
        }
        if (i > this.b) {
            throw new IndexOutOfBoundsException();
        }
        this.c = i;
    }

    public boolean c() {
        return this.c >= this.b;
    }

    public String toString() {
        com.ss.android.a.a.e.b bVar = new com.ss.android.a.a.e.b(16);
        bVar.a('[');
        bVar.a(Integer.toString(this.a));
        bVar.a('>');
        bVar.a(Integer.toString(this.c));
        bVar.a('>');
        bVar.a(Integer.toString(this.b));
        bVar.a(']');
        return bVar.toString();
    }
}
