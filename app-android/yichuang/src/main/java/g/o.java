package g;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Segment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class o {
    final byte[] a;
    int b;
    int c;

    /* renamed from: d, reason: collision with root package name */
    boolean f1630d;

    /* renamed from: e, reason: collision with root package name */
    boolean f1631e;

    /* renamed from: f, reason: collision with root package name */
    o f1632f;

    /* renamed from: g, reason: collision with root package name */
    o f1633g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o() {
        this.a = new byte[8192];
        this.f1631e = true;
        this.f1630d = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.f1630d = z;
        this.f1631e = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o a() {
        this.f1630d = true;
        return new o(this.a, this.b, this.c, true, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public o b() {
        return new o((byte[]) this.a.clone(), this.b, this.c, false, true);
    }

    @Nullable
    public o c() {
        o oVar = this.f1632f;
        o oVar2 = oVar != this ? oVar : null;
        o oVar3 = this.f1633g;
        oVar3.f1632f = oVar;
        this.f1632f.f1633g = oVar3;
        this.f1632f = null;
        this.f1633g = null;
        return oVar2;
    }

    public o a(o oVar) {
        oVar.f1633g = this;
        oVar.f1632f = this.f1632f;
        this.f1632f.f1633g = oVar;
        this.f1632f = oVar;
        return oVar;
    }

    public o a(int i) {
        o a;
        if (i <= 0 || i > this.c - this.b) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            a = a();
        } else {
            a = p.a();
            System.arraycopy(this.a, this.b, a.a, 0, i);
        }
        a.c = a.b + i;
        this.b += i;
        this.f1633g.a(a);
        return a;
    }

    public void d() {
        o oVar = this.f1633g;
        if (oVar == this) {
            throw new IllegalStateException();
        }
        if (oVar.f1631e) {
            int i = this.c - this.b;
            if (i > (8192 - oVar.c) + (oVar.f1630d ? 0 : oVar.b)) {
                return;
            }
            a(oVar, i);
            c();
            p.a(this);
        }
    }

    public void a(o oVar, int i) {
        if (!oVar.f1631e) {
            throw new IllegalArgumentException();
        }
        int i2 = oVar.c;
        if (i2 + i > 8192) {
            if (oVar.f1630d) {
                throw new IllegalArgumentException();
            }
            int i3 = oVar.b;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = oVar.a;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            oVar.c -= oVar.b;
            oVar.b = 0;
        }
        System.arraycopy(this.a, this.b, oVar.a, oVar.c, i);
        oVar.c += i;
        this.b += i;
    }
}
