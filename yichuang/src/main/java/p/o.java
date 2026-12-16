package p;

import javax.annotation.Nullable;

/* compiled from: Segment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class o {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public o f462f;

    /* renamed from: g, reason: collision with root package name */
    public o f463g;

    public o() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final void a() {
        o oVar = this.f463g;
        if (oVar != this) {
            if (oVar.e) {
                int i2 = this.c - this.b;
                if (i2 > (8192 - oVar.c) + (oVar.d ? 0 : oVar.b)) {
                    return;
                }
                f(oVar, i2);
                b();
                p.a(this);
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Nullable
    public final o b() {
        o oVar = this.f462f;
        o oVar2 = oVar != this ? oVar : null;
        o oVar3 = this.f463g;
        oVar3.f462f = oVar;
        this.f462f.f463g = oVar3;
        this.f462f = null;
        this.f463g = null;
        return oVar2;
    }

    public final o c(o oVar) {
        oVar.f463g = this;
        oVar.f462f = this.f462f;
        this.f462f.f463g = oVar;
        this.f462f = oVar;
        return oVar;
    }

    public final o d() {
        this.d = true;
        return new o(this.a, this.b, this.c, true, false);
    }

    public final o e(int i2) {
        o b;
        if (i2 > 0 && i2 <= this.c - this.b) {
            if (i2 >= 1024) {
                b = d();
            } else {
                b = p.b();
                System.arraycopy(this.a, this.b, b.a, 0, i2);
            }
            b.c = b.b + i2;
            this.b += i2;
            this.f463g.c(b);
            return b;
        }
        throw new IllegalArgumentException();
    }

    public final void f(o oVar, int i2) {
        if (oVar.e) {
            int i3 = oVar.c;
            if (i3 + i2 > 8192) {
                if (!oVar.d) {
                    int i4 = oVar.b;
                    if ((i3 + i2) - i4 <= 8192) {
                        byte[] bArr = oVar.a;
                        System.arraycopy(bArr, i4, bArr, 0, i3 - i4);
                        oVar.c -= oVar.b;
                        oVar.b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.a, this.b, oVar.a, oVar.c, i2);
            oVar.c += i2;
            this.b += i2;
            return;
        }
        throw new IllegalArgumentException();
    }

    public o(byte[] bArr, int i2, int i3, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i2;
        this.c = i3;
        this.d = z;
        this.e = z2;
    }
}
