package com.umeng.analytics.pro;

/* compiled from: TApplicationException.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class bq extends bx {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    private static final cv j = new cv("TApplicationException");
    private static final cl k = new cl("message", (byte) 11, 1);
    private static final cl l = new cl("type", (byte) 8, 2);
    private static final long m = 1;
    public int i;

    public bq() {
        this.i = 0;
    }

    public int a() {
        return this.i;
    }

    public void b(cq cqVar) {
        cqVar.a(j);
        if (getMessage() != null) {
            cqVar.a(k);
            cqVar.a(getMessage());
            cqVar.c();
        }
        cqVar.a(l);
        cqVar.a(this.i);
        cqVar.c();
        cqVar.d();
        cqVar.b();
    }

    public static bq a(cq cqVar) {
        cqVar.j();
        String str = null;
        int i = 0;
        while (true) {
            cl l2 = cqVar.l();
            byte b2 = l2.b;
            if (b2 == 0) {
                cqVar.k();
                return new bq(i, str);
            }
            short s = l2.c;
            if (s != 1) {
                if (s != 2) {
                    ct.a(cqVar, b2);
                } else if (b2 == 8) {
                    i = cqVar.w();
                } else {
                    ct.a(cqVar, b2);
                }
            } else if (b2 == 11) {
                str = cqVar.z();
            } else {
                ct.a(cqVar, b2);
            }
            cqVar.m();
        }
    }

    public bq(int i) {
        this.i = 0;
        this.i = i;
    }

    public bq(int i, String str) {
        super(str);
        this.i = 0;
        this.i = i;
    }

    public bq(String str) {
        super(str);
        this.i = 0;
    }
}
