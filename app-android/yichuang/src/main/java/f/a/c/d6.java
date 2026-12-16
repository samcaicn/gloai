package f.a.c;

import com.LanSongSDK.box.LSODataFormatType;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class d6 extends i4 {

    /* renamed from: d, reason: collision with root package name */
    public final int f431d;

    /* renamed from: e, reason: collision with root package name */
    public final int f432e;

    /* renamed from: f, reason: collision with root package name */
    public final int f433f;
    public final int g;
    public final LSODataFormatType h;
    public y5 i;
    public f.a.c.f6.c j;
    public n6 k;
    public byte[] l;
    public byte[] m;
    public byte[] n;
    public byte[] o;
    public boolean p;
    public b6 q;
    public AtomicBoolean r;

    public d6(int i, int i2, int i3, LSODataFormatType lSODataFormatType) {
        super("yuv type_" + lSODataFormatType + "_size" + i + "x" + i2);
        this.k = null;
        this.p = false;
        this.q = null;
        this.r = new AtomicBoolean(false);
        this.h = lSODataFormatType;
        this.g = i3;
        this.f432e = i;
        this.f433f = i2;
        int i4 = i * i2;
        this.f431d = (i4 * 3) / 2;
        this.l = new byte[i4];
        if (lSODataFormatType != LSODataFormatType.YUV420P) {
            this.m = new byte[i4 / 2];
            return;
        }
        int i5 = i4 / 4;
        this.n = new byte[i5];
        this.o = new byte[i5];
    }

    @Override // f.a.c.i4
    public final b6 a() {
        synchronized (this) {
            if (this.p) {
                LSODataFormatType lSODataFormatType = this.h;
                if (lSODataFormatType != LSODataFormatType.NV12 && lSODataFormatType != LSODataFormatType.NV21) {
                    if (lSODataFormatType == LSODataFormatType.YUV420P) {
                        if (this.j == null) {
                            this.j = new f.a.c.f6.c(this.f432e, this.f433f, this.g);
                            this.k = new n6(this.f432e, this.f433f);
                        }
                        this.j.c(this.l, this.n, this.o);
                        this.k.a();
                        this.j.a();
                        a7.q(0);
                    }
                }
                if (this.i == null) {
                    this.i = new y5(this.f432e, this.f433f, this.g, this.h == LSODataFormatType.NV21);
                    this.k = new n6(this.f432e, this.f433f);
                }
                this.i.c(this.l, this.m);
                this.k.a();
                this.i.b();
                a7.q(0);
            }
            this.p = false;
        }
        n6 n6Var = this.k;
        int i = n6Var != null ? n6Var.b[0] : -1;
        if (this.q == null) {
            int i2 = this.g;
            this.q = (i2 == 90 || i2 == 270) ? new b6(i, this.f433f, this.f432e) : new b6(i, this.f432e, this.f433f);
        }
        b6 b6Var = this.q;
        b6Var.a = i;
        b6Var.f414e = this.b;
        return b6Var;
    }

    @Override // f.a.c.i4
    public final boolean b() {
        return this.r.get();
    }

    @Override // f.a.c.i4
    public final void c() {
        this.r.set(true);
        n6 n6Var = this.k;
        if (n6Var != null) {
            n6Var.b();
            this.k = null;
        }
        y5 y5Var = this.i;
        if (y5Var != null) {
            y5Var.e();
            this.i = null;
        }
        f.a.c.f6.c cVar = this.j;
        if (cVar != null) {
            cVar.d();
            this.j = null;
        }
    }

    public final void d(byte[] bArr) {
        String str;
        if (this.l == null) {
            return;
        }
        synchronized (this) {
            if (this.h == LSODataFormatType.YUV420P) {
                if (bArr == null || bArr.length < this.f431d) {
                    str = " push data error. need data length is :" + this.f431d + " but push data length is " + (bArr != null ? bArr.length : 0);
                    s.d(str);
                } else {
                    int i = this.f432e * this.f433f;
                    System.arraycopy(bArr, 0, this.l, 0, i);
                    System.arraycopy(bArr, i, this.n, 0, i / 4);
                    System.arraycopy(bArr, (i / 4) + i, this.o, 0, i / 4);
                    this.p = true;
                }
            } else if (bArr == null || bArr.length < this.f431d) {
                str = " push data error. need data length is :" + this.f431d + " but push data length is " + (bArr != null ? bArr.length : 0);
                s.d(str);
            } else {
                byte[] bArr2 = this.l;
                System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
                int i2 = this.f432e * this.f433f;
                byte[] bArr3 = this.m;
                System.arraycopy(bArr, i2, bArr3, 0, bArr3.length);
                this.p = true;
            }
        }
    }
}
