package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: TCompactProtocol.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class ck extends cq {
    private static final cv d = new cv("");
    private static final cl e = new cl("", (byte) 0, 0);
    private static final byte[] f;
    private static final byte h = -126;
    private static final byte i = 1;
    private static final byte j = 31;
    private static final byte k = -32;
    private static final int l = 5;
    public byte[] a;
    public byte[] b;
    public byte[] c;
    private bp m;
    private short n;
    private cl o;
    private Boolean p;
    private final long q;
    private byte[] r;

    /* compiled from: TCompactProtocol.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class b {
        public static final byte a = 1;
        public static final byte b = 2;
        public static final byte c = 3;
        public static final byte d = 4;
        public static final byte e = 5;
        public static final byte f = 6;
        public static final byte g = 7;
        public static final byte h = 8;
        public static final byte i = 9;
        public static final byte j = 10;
        public static final byte k = 11;
        public static final byte l = 12;

        private b() {
        }
    }

    static {
        f = r0;
        byte[] bArr = {0, 0, 1, 3, 7, 0, 4, 0, 5, 0, 6, 8, 12, 11, 10, 9};
    }

    public ck(de deVar, long j2) {
        super(deVar);
        this.m = new bp(15);
        this.n = (short) 0;
        this.o = null;
        this.p = null;
        this.a = new byte[5];
        this.b = new byte[10];
        this.r = new byte[1];
        this.c = new byte[1];
        this.q = j2;
    }

    private int E() {
        int i2 = 0;
        if (this.g.h() >= 5) {
            byte[] f2 = this.g.f();
            int g = this.g.g();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                byte b2 = f2[g + i2];
                i3 |= (b2 & Byte.MAX_VALUE) << i4;
                if ((b2 & 128) != 128) {
                    this.g.a(i2 + 1);
                    return i3;
                }
                i4 += 7;
                i2++;
            }
        } else {
            int i5 = 0;
            while (true) {
                byte u = u();
                i2 |= (u & Byte.MAX_VALUE) << i5;
                if ((u & 128) != 128) {
                    return i2;
                }
                i5 += 7;
            }
        }
    }

    private long F() {
        int i2 = 0;
        long j2 = 0;
        if (this.g.h() >= 10) {
            byte[] f2 = this.g.f();
            int g = this.g.g();
            long j3 = 0;
            int i3 = 0;
            while (true) {
                j3 |= (r4 & Byte.MAX_VALUE) << i3;
                if ((f2[g + i2] & 128) != 128) {
                    this.g.a(i2 + 1);
                    return j3;
                }
                i3 += 7;
                i2++;
            }
        } else {
            while (true) {
                j2 |= (r0 & Byte.MAX_VALUE) << i2;
                if ((u() & 128) != 128) {
                    return j2;
                }
                i2 += 7;
            }
        }
    }

    private int c(int i2) {
        return (i2 >> 31) ^ (i2 << 1);
    }

    private long c(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    private boolean c(byte b2) {
        int i2 = b2 & cx.m;
        return i2 == 1 || i2 == 2;
    }

    private long d(long j2) {
        return (-(j2 & 1)) ^ (j2 >>> 1);
    }

    private byte[] e(int i2) {
        if (i2 == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i2];
        this.g.d(bArr, 0, i2);
        return bArr;
    }

    private void f(int i2) {
        if (i2 >= 0) {
            long j2 = this.q;
            if (j2 == -1 || i2 <= j2) {
                return;
            }
            throw new cr("Length exceeded max allowed: " + i2);
        }
        throw new cr("Negative length: " + i2);
    }

    private int g(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    @Override // com.umeng.analytics.pro.cq
    public ByteBuffer A() {
        int E = E();
        f(E);
        if (E == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[E];
        this.g.d(bArr, 0, E);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.cq
    public void B() {
        this.m.c();
        this.n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.cq
    public void a() {
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(co coVar) {
        b(h);
        d(((coVar.b << 5) & (-32)) | 1);
        b(coVar.c);
        a(coVar.a);
    }

    @Override // com.umeng.analytics.pro.cq
    public void b() {
        this.n = this.m.a();
    }

    @Override // com.umeng.analytics.pro.cq
    public void c() {
    }

    @Override // com.umeng.analytics.pro.cq
    public void d() {
        b((byte) 0);
    }

    @Override // com.umeng.analytics.pro.cq
    public void e() {
    }

    @Override // com.umeng.analytics.pro.cq
    public void f() {
    }

    @Override // com.umeng.analytics.pro.cq
    public void g() {
    }

    @Override // com.umeng.analytics.pro.cq
    public co h() {
        byte u = u();
        if (u == -126) {
            byte u2 = u();
            byte b2 = (byte) (u2 & j);
            if (b2 == 1) {
                return new co(z(), (byte) ((u2 >> 5) & 3), E());
            }
            throw new cr("Expected version 1 but got " + ((int) b2));
        }
        throw new cr("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(u));
    }

    @Override // com.umeng.analytics.pro.cq
    public void i() {
    }

    @Override // com.umeng.analytics.pro.cq
    public cv j() {
        this.m.a(this.n);
        this.n = (short) 0;
        return d;
    }

    @Override // com.umeng.analytics.pro.cq
    public void k() {
        this.n = this.m.a();
    }

    @Override // com.umeng.analytics.pro.cq
    public cl l() {
        short s;
        byte u = u();
        if (u == 0) {
            return e;
        }
        short s2 = (short) ((u & 240) >> 4);
        if (s2 == 0) {
            s = v();
        } else {
            s = (short) (this.n + s2);
        }
        byte b2 = (byte) (u & cx.m);
        cl clVar = new cl("", d(b2), s);
        if (c(u)) {
            this.p = b2 == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.n = clVar.c;
        return clVar;
    }

    @Override // com.umeng.analytics.pro.cq
    public void m() {
    }

    @Override // com.umeng.analytics.pro.cq
    public cn n() {
        int E = E();
        byte u = E == 0 ? (byte) 0 : u();
        return new cn(d((byte) (u >> 4)), d((byte) (u & cx.m)), E);
    }

    @Override // com.umeng.analytics.pro.cq
    public void o() {
    }

    @Override // com.umeng.analytics.pro.cq
    public cm p() {
        byte u = u();
        int i2 = (u >> 4) & 15;
        if (i2 == 15) {
            i2 = E();
        }
        return new cm(d(u), i2);
    }

    @Override // com.umeng.analytics.pro.cq
    public void q() {
    }

    @Override // com.umeng.analytics.pro.cq
    public cu r() {
        return new cu(p());
    }

    @Override // com.umeng.analytics.pro.cq
    public void s() {
    }

    @Override // com.umeng.analytics.pro.cq
    public boolean t() {
        Boolean bool = this.p;
        if (bool == null) {
            return u() == 1;
        }
        boolean booleanValue = bool.booleanValue();
        this.p = null;
        return booleanValue;
    }

    @Override // com.umeng.analytics.pro.cq
    public byte u() {
        if (this.g.h() > 0) {
            byte b2 = this.g.f()[this.g.g()];
            this.g.a(1);
            return b2;
        }
        this.g.d(this.c, 0, 1);
        return this.c[0];
    }

    @Override // com.umeng.analytics.pro.cq
    public short v() {
        return (short) g(E());
    }

    @Override // com.umeng.analytics.pro.cq
    public int w() {
        return g(E());
    }

    @Override // com.umeng.analytics.pro.cq
    public long x() {
        return d(F());
    }

    @Override // com.umeng.analytics.pro.cq
    public double y() {
        byte[] bArr = new byte[8];
        this.g.d(bArr, 0, 8);
        return Double.longBitsToDouble(a(bArr));
    }

    @Override // com.umeng.analytics.pro.cq
    public String z() {
        int E = E();
        f(E);
        if (E == 0) {
            return "";
        }
        try {
            if (this.g.h() >= E) {
                String str = new String(this.g.f(), this.g.g(), E, "UTF-8");
                this.g.a(E);
                return str;
            }
            return new String(e(E), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new bx("UTF-8 not supported!");
        }
    }

    /* compiled from: TCompactProtocol.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class a implements cs {
        private final long a;

        public a() {
            this.a = -1L;
        }

        @Override // com.umeng.analytics.pro.cs
        public cq a(de deVar) {
            return new ck(deVar, this.a);
        }

        public a(int i) {
            this.a = i;
        }
    }

    private void b(int i2) {
        int i3 = 0;
        while ((i2 & (-128)) != 0) {
            this.a[i3] = (byte) ((i2 & 127) | 128);
            i2 >>>= 7;
            i3++;
        }
        byte[] bArr = this.a;
        bArr[i3] = (byte) i2;
        this.g.b(bArr, 0, i3 + 1);
    }

    private void d(int i2) {
        b((byte) i2);
    }

    private byte d(byte b2) {
        byte b3 = (byte) (b2 & cx.m);
        switch (b3) {
            case 0:
                return (byte) 0;
            case 1:
            case 2:
                return (byte) 2;
            case 3:
                return (byte) 3;
            case 4:
                return (byte) 6;
            case 5:
                return (byte) 8;
            case 6:
                return (byte) 10;
            case 7:
                return (byte) 4;
            case 8:
                return (byte) 11;
            case 9:
                return cx.m;
            case 10:
                return cx.l;
            case 11:
                return cx.k;
            case 12:
                return (byte) 12;
            default:
                throw new cr("don't know what type: " + ((int) b3));
        }
    }

    private byte e(byte b2) {
        return f[b2];
    }

    private void b(long j2) {
        int i2 = 0;
        while (((-128) & j2) != 0) {
            this.b[i2] = (byte) ((127 & j2) | 128);
            j2 >>>= 7;
            i2++;
        }
        byte[] bArr = this.b;
        bArr[i2] = (byte) j2;
        this.g.b(bArr, 0, i2 + 1);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(cv cvVar) {
        this.m.a(this.n);
        this.n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(cl clVar) {
        if (clVar.b == 2) {
            this.o = clVar;
        } else {
            a(clVar, (byte) -1);
        }
    }

    private void b(byte b2) {
        byte[] bArr = this.r;
        bArr[0] = b2;
        this.g.b(bArr);
    }

    private void a(cl clVar, byte b2) {
        if (b2 == -1) {
            b2 = e(clVar.b);
        }
        short s = clVar.c;
        short s2 = this.n;
        if (s > s2 && s - s2 <= 15) {
            d(b2 | ((s - s2) << 4));
        } else {
            b(b2);
            a(clVar.c);
        }
        this.n = clVar.c;
    }

    public ck(de deVar) {
        this(deVar, -1L);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(cn cnVar) {
        int i2 = cnVar.c;
        if (i2 == 0) {
            d(0);
            return;
        }
        b(i2);
        d(e(cnVar.b) | (e(cnVar.a) << 4));
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(cm cmVar) {
        a(cmVar.a, cmVar.b);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(cu cuVar) {
        a(cuVar.a, cuVar.b);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(boolean z) {
        cl clVar = this.o;
        if (clVar != null) {
            a(clVar, z ? (byte) 1 : (byte) 2);
            this.o = null;
        } else {
            b(z ? (byte) 1 : (byte) 2);
        }
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(byte b2) {
        b(b2);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(short s) {
        b(c((int) s));
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(int i2) {
        b(c(i2));
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(long j2) {
        b(c(j2));
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(double d2) {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        a(Double.doubleToLongBits(d2), bArr, 0);
        this.g.b(bArr);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new bx("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(ByteBuffer byteBuffer) {
        a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    private void a(byte[] bArr, int i2, int i3) {
        b(i3);
        this.g.b(bArr, i2, i3);
    }

    public void a(byte b2, int i2) {
        if (i2 <= 14) {
            d(e(b2) | (i2 << 4));
        } else {
            d(e(b2) | 240);
            b(i2);
        }
    }

    private void a(long j2, byte[] bArr, int i2) {
        bArr[i2 + 0] = (byte) (j2 & 255);
        bArr[i2 + 1] = (byte) ((j2 >> 8) & 255);
        bArr[i2 + 2] = (byte) ((j2 >> 16) & 255);
        bArr[i2 + 3] = (byte) ((j2 >> 24) & 255);
        bArr[i2 + 4] = (byte) ((j2 >> 32) & 255);
        bArr[i2 + 5] = (byte) ((j2 >> 40) & 255);
        bArr[i2 + 6] = (byte) ((j2 >> 48) & 255);
        bArr[i2 + 7] = (byte) ((j2 >> 56) & 255);
    }

    private long a(byte[] bArr) {
        return ((bArr[7] & 255) << 56) | ((bArr[6] & 255) << 48) | ((bArr[5] & 255) << 40) | ((bArr[4] & 255) << 32) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8) | (255 & bArr[0]);
    }
}
