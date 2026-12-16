package f.m.c.q.d.j;

import com.google.zxing.ChecksumException;

/* compiled from: ErrorCorrection.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class a {
    public final b a = b.f335f;

    public int a(int[] iArr, int i, int[] iArr2) {
        c cVar = new c(this.a, iArr);
        int[] iArr3 = new int[i];
        boolean z = false;
        for (int i2 = i; i2 > 0; i2--) {
            int b = cVar.b(this.a.c(i2));
            iArr3[i - i2] = b;
            if (b != 0) {
                z = true;
            }
        }
        if (!z) {
            return 0;
        }
        c d = this.a.d();
        if (iArr2 != null) {
            for (int i3 : iArr2) {
                int c = this.a.c((iArr.length - 1) - i3);
                b bVar = this.a;
                d = d.g(new c(bVar, new int[]{bVar.j(0, c), 1}));
            }
        }
        c[] d2 = d(this.a.b(i, 1), new c(this.a, iArr3), i);
        c cVar2 = d2[0];
        c cVar3 = d2[1];
        int[] b2 = b(cVar2);
        int[] c2 = c(cVar3, cVar2, b2);
        for (int i4 = 0; i4 < b2.length; i4++) {
            int length = (iArr.length - 1) - this.a.h(b2[i4]);
            if (length >= 0) {
                iArr[length] = this.a.j(iArr[length], c2[i4]);
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
        return b2.length;
    }

    public final int[] b(c cVar) {
        int d = cVar.d();
        int[] iArr = new int[d];
        int i = 0;
        for (int i2 = 1; i2 < this.a.e() && i < d; i2++) {
            if (cVar.b(i2) == 0) {
                iArr[i] = this.a.g(i2);
                i++;
            }
        }
        if (i == d) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    public final int[] c(c cVar, c cVar2, int[] iArr) {
        int d = cVar2.d();
        int[] iArr2 = new int[d];
        for (int i = 1; i <= d; i++) {
            iArr2[d - i] = this.a.i(i, cVar2.c(i));
        }
        c cVar3 = new c(this.a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            int g = this.a.g(iArr[i2]);
            iArr3[i2] = this.a.i(this.a.j(0, cVar.b(g)), this.a.g(cVar3.b(g)));
        }
        return iArr3;
    }

    public final c[] d(c cVar, c cVar2, int i) {
        if (cVar.d() < cVar2.d()) {
            cVar2 = cVar;
            cVar = cVar2;
        }
        c f2 = this.a.f();
        c d = this.a.d();
        while (true) {
            c cVar3 = cVar2;
            cVar2 = cVar;
            cVar = cVar3;
            c cVar4 = d;
            c cVar5 = f2;
            f2 = cVar4;
            if (cVar.d() >= i / 2) {
                if (!cVar.e()) {
                    c f3 = this.a.f();
                    int g = this.a.g(cVar.c(cVar.d()));
                    while (cVar2.d() >= cVar.d() && !cVar2.e()) {
                        int d2 = cVar2.d() - cVar.d();
                        int i2 = this.a.i(cVar2.c(cVar2.d()), g);
                        f3 = f3.a(this.a.b(d2, i2));
                        cVar2 = cVar2.j(cVar.h(d2, i2));
                    }
                    d = f3.g(f2).j(cVar5).i();
                } else {
                    throw ChecksumException.getChecksumInstance();
                }
            } else {
                int c = f2.c(0);
                if (c != 0) {
                    int g2 = this.a.g(c);
                    return new c[]{f2.f(g2), cVar.f(g2)};
                }
                throw ChecksumException.getChecksumInstance();
            }
        }
    }
}
