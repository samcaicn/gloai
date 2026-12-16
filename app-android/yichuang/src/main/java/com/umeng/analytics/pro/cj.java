package com.umeng.analytics.pro;

import androidx.exifinterface.media.ExifInterface;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: TBinaryProtocol.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public class cj extends cq {
    public static final int a = -65536;
    public static final int b = -2147418112;
    private static final cv h = new cv();
    public boolean c;
    public boolean d;
    public int e;
    public boolean f;
    private byte[] i;
    private byte[] j;
    private byte[] k;
    private byte[] l;
    private byte[] m;
    private byte[] n;
    private byte[] o;
    private byte[] p;

    /* compiled from: TBinaryProtocol.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
    public static class a implements cs {
        public boolean a;
        public boolean b;
        public int c;

        public a() {
            this(false, true);
        }

        @Override // com.umeng.analytics.pro.cs
        public cq a(de deVar) {
            cj cjVar = new cj(deVar, this.a, this.b);
            int i = this.c;
            if (i != 0) {
                cjVar.c(i);
            }
            return cjVar;
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.a = false;
            this.b = true;
            this.a = z;
            this.b = z2;
            this.c = i;
        }
    }

    public cj(de deVar) {
        this(deVar, false, true);
    }

    @Override // com.umeng.analytics.pro.cq
    public ByteBuffer A() {
        int w = w();
        d(w);
        if (this.g.h() >= w) {
            ByteBuffer wrap = ByteBuffer.wrap(this.g.f(), this.g.g(), w);
            this.g.a(w);
            return wrap;
        }
        byte[] bArr = new byte[w];
        this.g.d(bArr, 0, w);
        return ByteBuffer.wrap(bArr);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a() {
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(co coVar) {
        if (this.d) {
            a((-2147418112) | coVar.b);
            a(coVar.a);
            a(coVar.c);
        } else {
            a(coVar.a);
            a(coVar.b);
            a(coVar.c);
        }
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(cv cvVar) {
    }

    public String b(int i) {
        try {
            d(i);
            byte[] bArr = new byte[i];
            this.g.d(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            throw new bx("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.cq
    public void b() {
    }

    @Override // com.umeng.analytics.pro.cq
    public void c() {
    }

    public void c(int i) {
        this.e = i;
        this.f = true;
    }

    @Override // com.umeng.analytics.pro.cq
    public void d() {
        a((byte) 0);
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
        int w = w();
        if (w < 0) {
            if (((-65536) & w) == -2147418112) {
                return new co(z(), (byte) (w & 255), w());
            }
            throw new cr(4, "Bad version in readMessageBegin");
        }
        if (!this.c) {
            return new co(b(w), u(), w());
        }
        throw new cr(4, "Missing version in readMessageBegin, old client?");
    }

    @Override // com.umeng.analytics.pro.cq
    public void i() {
    }

    @Override // com.umeng.analytics.pro.cq
    public cv j() {
        return h;
    }

    @Override // com.umeng.analytics.pro.cq
    public void k() {
    }

    @Override // com.umeng.analytics.pro.cq
    public cl l() {
        byte u = u();
        return new cl("", u, u == 0 ? (short) 0 : v());
    }

    @Override // com.umeng.analytics.pro.cq
    public void m() {
    }

    @Override // com.umeng.analytics.pro.cq
    public cn n() {
        return new cn(u(), u(), w());
    }

    @Override // com.umeng.analytics.pro.cq
    public void o() {
    }

    @Override // com.umeng.analytics.pro.cq
    public cm p() {
        return new cm(u(), w());
    }

    @Override // com.umeng.analytics.pro.cq
    public void q() {
    }

    @Override // com.umeng.analytics.pro.cq
    public cu r() {
        return new cu(u(), w());
    }

    @Override // com.umeng.analytics.pro.cq
    public void s() {
    }

    @Override // com.umeng.analytics.pro.cq
    public boolean t() {
        return u() == 1;
    }

    @Override // com.umeng.analytics.pro.cq
    public byte u() {
        if (this.g.h() >= 1) {
            byte b2 = this.g.f()[this.g.g()];
            this.g.a(1);
            return b2;
        }
        a(this.m, 0, 1);
        return this.m[0];
    }

    @Override // com.umeng.analytics.pro.cq
    public short v() {
        byte[] bArr = this.n;
        int i = 0;
        if (this.g.h() >= 2) {
            bArr = this.g.f();
            i = this.g.g();
            this.g.a(2);
        } else {
            a(this.n, 0, 2);
        }
        return (short) ((bArr[i + 1] & ExifInterface.MARKER) | ((bArr[i] & ExifInterface.MARKER) << 8));
    }

    @Override // com.umeng.analytics.pro.cq
    public int w() {
        byte[] bArr = this.o;
        int i = 0;
        if (this.g.h() >= 4) {
            bArr = this.g.f();
            i = this.g.g();
            this.g.a(4);
        } else {
            a(this.o, 0, 4);
        }
        return (bArr[i + 3] & ExifInterface.MARKER) | ((bArr[i] & ExifInterface.MARKER) << 24) | ((bArr[i + 1] & ExifInterface.MARKER) << 16) | ((bArr[i + 2] & ExifInterface.MARKER) << 8);
    }

    @Override // com.umeng.analytics.pro.cq
    public long x() {
        byte[] bArr = this.p;
        int i = 0;
        if (this.g.h() >= 8) {
            bArr = this.g.f();
            i = this.g.g();
            this.g.a(8);
        } else {
            a(this.p, 0, 8);
        }
        return (bArr[i + 7] & ExifInterface.MARKER) | ((bArr[i] & ExifInterface.MARKER) << 56) | ((bArr[i + 1] & ExifInterface.MARKER) << 48) | ((bArr[i + 2] & ExifInterface.MARKER) << 40) | ((bArr[i + 3] & ExifInterface.MARKER) << 32) | ((bArr[i + 4] & ExifInterface.MARKER) << 24) | ((bArr[i + 5] & ExifInterface.MARKER) << 16) | ((bArr[i + 6] & ExifInterface.MARKER) << 8);
    }

    @Override // com.umeng.analytics.pro.cq
    public double y() {
        return Double.longBitsToDouble(x());
    }

    @Override // com.umeng.analytics.pro.cq
    public String z() {
        int w = w();
        if (this.g.h() >= w) {
            try {
                String str = new String(this.g.f(), this.g.g(), w, "UTF-8");
                this.g.a(w);
                return str;
            } catch (UnsupportedEncodingException unused) {
                throw new bx("JVM DOES NOT SUPPORT UTF-8");
            }
        }
        return b(w);
    }

    public cj(de deVar, boolean z, boolean z2) {
        super(deVar);
        this.c = false;
        this.d = true;
        this.f = false;
        this.i = new byte[1];
        this.j = new byte[2];
        this.k = new byte[4];
        this.l = new byte[8];
        this.m = new byte[1];
        this.n = new byte[2];
        this.o = new byte[4];
        this.p = new byte[8];
        this.c = z;
        this.d = z2;
    }

    public void d(int i) {
        if (i >= 0) {
            if (this.f) {
                int i2 = this.e - i;
                this.e = i2;
                if (i2 >= 0) {
                    return;
                }
                throw new cr("Message length exceeded: " + i);
            }
            return;
        }
        throw new cr("Negative length: " + i);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(cl clVar) {
        a(clVar.b);
        a(clVar.c);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(cn cnVar) {
        a(cnVar.a);
        a(cnVar.b);
        a(cnVar.c);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(cm cmVar) {
        a(cmVar.a);
        a(cmVar.b);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(cu cuVar) {
        a(cuVar.a);
        a(cuVar.b);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(boolean z) {
        a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(byte b2) {
        byte[] bArr = this.i;
        bArr[0] = b2;
        this.g.b(bArr, 0, 1);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(short s) {
        byte[] bArr = this.j;
        bArr[0] = (byte) ((s >> 8) & 255);
        bArr[1] = (byte) (s & 255);
        this.g.b(bArr, 0, 2);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(int i) {
        byte[] bArr = this.k;
        bArr[0] = (byte) ((i >> 24) & 255);
        bArr[1] = (byte) ((i >> 16) & 255);
        bArr[2] = (byte) ((i >> 8) & 255);
        bArr[3] = (byte) (i & 255);
        this.g.b(bArr, 0, 4);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(long j) {
        byte[] bArr = this.l;
        bArr[0] = (byte) ((j >> 56) & 255);
        bArr[1] = (byte) ((j >> 48) & 255);
        bArr[2] = (byte) ((j >> 40) & 255);
        bArr[3] = (byte) ((j >> 32) & 255);
        bArr[4] = (byte) ((j >> 24) & 255);
        bArr[5] = (byte) ((j >> 16) & 255);
        bArr[6] = (byte) ((j >> 8) & 255);
        bArr[7] = (byte) (j & 255);
        this.g.b(bArr, 0, 8);
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(double d) {
        a(Double.doubleToLongBits(d));
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            a(bytes.length);
            this.g.b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException unused) {
            throw new bx("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.cq
    public void a(ByteBuffer byteBuffer) {
        int limit = byteBuffer.limit() - byteBuffer.position();
        a(limit);
        this.g.b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), limit);
    }

    private int a(byte[] bArr, int i, int i2) {
        d(i2);
        return this.g.d(bArr, i, i2);
    }
}
