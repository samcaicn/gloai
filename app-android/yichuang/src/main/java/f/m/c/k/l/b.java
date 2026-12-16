package f.m.c.k.l;

import com.google.zxing.NotFoundException;
import f.m.c.g;

/* compiled from: WhiteRectangleDetector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class b {
    public final f.m.c.k.b a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f327f;
    public final int g;

    public b(f.m.c.k.b bVar) {
        this(bVar, 10, bVar.k() / 2, bVar.h() / 2);
    }

    public final g[] a(g gVar, g gVar2, g gVar3, g gVar4) {
        float c = gVar.c();
        float d = gVar.d();
        float c2 = gVar2.c();
        float d2 = gVar2.d();
        float c3 = gVar3.c();
        float d3 = gVar3.d();
        float c4 = gVar4.c();
        float d4 = gVar4.d();
        return c < ((float) this.c) / 2.0f ? new g[]{new g(c4 - 1.0f, d4 + 1.0f), new g(c2 + 1.0f, d2 + 1.0f), new g(c3 - 1.0f, d3 - 1.0f), new g(c + 1.0f, d - 1.0f)} : new g[]{new g(c4 + 1.0f, d4 + 1.0f), new g(c2 + 1.0f, d2 - 1.0f), new g(c3 - 1.0f, d3 + 1.0f), new g(c - 1.0f, d - 1.0f)};
    }

    public final boolean b(int i, int i2, int i3, boolean z) {
        if (z) {
            while (i <= i2) {
                if (this.a.e(i, i3)) {
                    return true;
                }
                i++;
            }
            return false;
        }
        while (i <= i2) {
            if (this.a.e(i3, i)) {
                return true;
            }
            i++;
        }
        return false;
    }

    public g[] c() {
        int i = this.d;
        int i2 = this.e;
        int i3 = this.g;
        int i4 = this.f327f;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        while (z2) {
            boolean z8 = true;
            boolean z9 = false;
            while (true) {
                if ((z8 || !z3) && i2 < this.c) {
                    z8 = b(i3, i4, i2, false);
                    if (z8) {
                        i2++;
                        z3 = true;
                        z9 = true;
                    } else if (!z3) {
                        i2++;
                    }
                }
            }
            if (i2 < this.c) {
                boolean z10 = true;
                while (true) {
                    if ((z10 || !z4) && i4 < this.b) {
                        z10 = b(i, i2, i4, true);
                        if (z10) {
                            i4++;
                            z4 = true;
                            z9 = true;
                        } else if (!z4) {
                            i4++;
                        }
                    }
                }
                if (i4 < this.b) {
                    boolean z11 = true;
                    while (true) {
                        if ((z11 || !z5) && i >= 0) {
                            z11 = b(i3, i4, i, false);
                            if (z11) {
                                i--;
                                z5 = true;
                                z9 = true;
                            } else if (!z5) {
                                i--;
                            }
                        }
                    }
                    if (i >= 0) {
                        z2 = z9;
                        boolean z12 = true;
                        while (true) {
                            if ((z12 || !z7) && i3 >= 0) {
                                z12 = b(i, i2, i3, true);
                                if (z12) {
                                    i3--;
                                    z2 = true;
                                    z7 = true;
                                } else if (!z7) {
                                    i3--;
                                }
                            }
                        }
                        if (i3 >= 0) {
                            if (z2) {
                                z6 = true;
                            }
                        }
                    }
                }
            }
            z = true;
            break;
        }
        if (z || !z6) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i5 = i2 - i;
        g gVar = null;
        g gVar2 = null;
        for (int i6 = 1; gVar2 == null && i6 < i5; i6++) {
            gVar2 = d(i, i4 - i6, i + i6, i4);
        }
        if (gVar2 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        g gVar3 = null;
        for (int i7 = 1; gVar3 == null && i7 < i5; i7++) {
            gVar3 = d(i, i3 + i7, i + i7, i3);
        }
        if (gVar3 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        g gVar4 = null;
        for (int i8 = 1; gVar4 == null && i8 < i5; i8++) {
            gVar4 = d(i2, i3 + i8, i2 - i8, i3);
        }
        if (gVar4 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        for (int i9 = 1; gVar == null && i9 < i5; i9++) {
            gVar = d(i2, i4 - i9, i2 - i9, i4);
        }
        if (gVar != null) {
            return a(gVar, gVar2, gVar4, gVar3);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final g d(float f2, float f3, float f4, float f5) {
        int c = a.c(a.a(f2, f3, f4, f5));
        float f6 = c;
        float f7 = (f4 - f2) / f6;
        float f8 = (f5 - f3) / f6;
        for (int i = 0; i < c; i++) {
            float f9 = i;
            int c2 = a.c((f9 * f7) + f2);
            int c3 = a.c((f9 * f8) + f3);
            if (this.a.e(c2, c3)) {
                return new g(c2, c3);
            }
        }
        return null;
    }

    public b(f.m.c.k.b bVar, int i, int i2, int i3) {
        this.a = bVar;
        int h = bVar.h();
        this.b = h;
        int k = bVar.k();
        this.c = k;
        int i4 = i / 2;
        int i5 = i2 - i4;
        this.d = i5;
        int i6 = i2 + i4;
        this.e = i6;
        int i7 = i3 - i4;
        this.g = i7;
        int i8 = i3 + i4;
        this.f327f = i8;
        if (i7 < 0 || i5 < 0 || i8 >= h || i6 >= k) {
            throw NotFoundException.getNotFoundInstance();
        }
    }
}
