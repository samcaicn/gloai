package com.umeng.analytics.pro;

import com.umeng.analytics.pro.ck;

/* compiled from: TProtocolUtil.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class ct {
    private static int a = Integer.MAX_VALUE;

    public static void a(int i) {
        a = i;
    }

    public static void a(cq cqVar, byte b) {
        a(cqVar, b, a);
    }

    public static void a(cq cqVar, byte b, int i) {
        if (i > 0) {
            int i2 = 0;
            switch (b) {
                case 2:
                    cqVar.t();
                    return;
                case 3:
                    cqVar.u();
                    return;
                case 4:
                    cqVar.y();
                    return;
                case 5:
                case 7:
                case 9:
                default:
                    return;
                case 6:
                    cqVar.v();
                    return;
                case 8:
                    cqVar.w();
                    return;
                case 10:
                    cqVar.x();
                    return;
                case 11:
                    cqVar.A();
                    return;
                case 12:
                    cqVar.j();
                    while (true) {
                        byte b2 = cqVar.l().b;
                        if (b2 == 0) {
                            cqVar.k();
                            return;
                        } else {
                            a(cqVar, b2, i - 1);
                            cqVar.m();
                        }
                    }
                case 13:
                    cn n = cqVar.n();
                    while (i2 < n.c) {
                        int i3 = i - 1;
                        a(cqVar, n.a, i3);
                        a(cqVar, n.b, i3);
                        i2++;
                    }
                    cqVar.o();
                    return;
                case 14:
                    cu r = cqVar.r();
                    while (i2 < r.b) {
                        a(cqVar, r.a, i - 1);
                        i2++;
                    }
                    cqVar.s();
                    return;
                case 15:
                    cm p = cqVar.p();
                    while (i2 < p.b) {
                        a(cqVar, p.a, i - 1);
                        i2++;
                    }
                    cqVar.q();
                    return;
            }
        } else {
            throw new bx("Maximum skip depth exceeded");
        }
    }

    public static cs a(byte[] bArr, cs csVar) {
        if (bArr[0] > 16) {
            return new ck.a();
        }
        return (bArr.length <= 1 || (bArr[1] & 128) == 0) ? csVar : new ck.a();
    }
}
