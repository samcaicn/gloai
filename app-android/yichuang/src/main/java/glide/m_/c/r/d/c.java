package glide.m_.c.r.d;

import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.qrcode.detector.FinderPatternFinder;
import glide.m_.c.g;
import glide.m_.c.h;
import glide.m_.c.k.f;
import glide.m_.c.k.j;
import java.util.Map;

/* compiled from: Detector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class c {
    public final glide.m_.c.k.b a;
    public h b;

    public c(glide.m_.c.k.b bVar) {
        this.a = bVar;
    }

    public static int c(g gVar, g gVar2, g gVar3, float f2) {
        int c = ((glide.m_.c.k.l.a.c(g.b(gVar, gVar2) / f2) + glide.m_.c.k.l.a.c(g.b(gVar, gVar3) / f2)) / 2) + 7;
        int i = c & 3;
        if (i == 0) {
            return c + 1;
        }
        if (i == 2) {
            return c - 1;
        }
        if (i != 3) {
            return c;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public static j d(g gVar, g gVar2, g gVar3, g gVar4, int i) {
        float c;
        float d;
        float f2;
        float f3 = i - 3.5f;
        if (gVar4 != null) {
            c = gVar4.c();
            d = gVar4.d();
            f2 = f3 - 3.0f;
        } else {
            c = (gVar2.c() - gVar.c()) + gVar3.c();
            d = (gVar2.d() - gVar.d()) + gVar3.d();
            f2 = f3;
        }
        return j.b(3.5f, 3.5f, f3, 3.5f, f2, f2, 3.5f, f3, gVar.c(), gVar.d(), gVar2.c(), gVar2.d(), c, d, gVar3.c(), gVar3.d());
    }

    public static glide.m_.c.k.b h(glide.m_.c.k.b bVar, j jVar, int i) {
        return glide.m_.c.k.h.b().d(bVar, i, i, jVar);
    }

    public final float a(g gVar, g gVar2, g gVar3) {
        return (b(gVar, gVar2) + b(gVar, gVar3)) / 2.0f;
    }

    public final float b(g gVar, g gVar2) {
        float j = j((int) gVar.c(), (int) gVar.d(), (int) gVar2.c(), (int) gVar2.d());
        float j2 = j((int) gVar2.c(), (int) gVar2.d(), (int) gVar.c(), (int) gVar.d());
        return Float.isNaN(j) ? j2 / 7.0f : Float.isNaN(j2) ? j / 7.0f : (j + j2) / 14.0f;
    }

    public final f e(Map<DecodeHintType, ?> map) {
        h hVar = map == null ? null : (h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
        this.b = hVar;
        return g(new FinderPatternFinder(this.a, hVar).e(map));
    }

    public final a f(float f2, int i, int i2, float f3) {
        int i3 = (int) (f3 * f2);
        int max = Math.max(0, i - i3);
        int min = Math.min(this.a.k() - 1, i + i3) - max;
        float f4 = 3.0f * f2;
        if (min >= f4) {
            int max2 = Math.max(0, i2 - i3);
            int min2 = Math.min(this.a.h() - 1, i2 + i3) - max2;
            if (min2 >= f4) {
                return new b(this.a, max, max2, min, min2, f2, this.b).c();
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final f g(e eVar) {
        d b = eVar.b();
        d c = eVar.c();
        d a = eVar.a();
        float a2 = a(b, c, a);
        if (a2 >= 1.0f) {
            int c2 = c(b, c, a, a2);
            glide.m_.c.r.c.g g = glide.m_.c.r.c.g.g(c2);
            int e = g.e() - 7;
            a aVar = null;
            if (g.d().length > 0) {
                float c3 = (c.c() - b.c()) + a.c();
                float d = (c.d() - b.d()) + a.d();
                float f2 = 1.0f - (3.0f / e);
                int c4 = (int) (b.c() + ((c3 - b.c()) * f2));
                int d2 = (int) (b.d() + (f2 * (d - b.d())));
                for (int i = 4; i <= 16; i <<= 1) {
                    try {
                        aVar = f(a2, c4, d2, i);
                        break;
                    } catch (NotFoundException unused) {
                    }
                }
            }
            return new f(h(this.a, d(b, c, a, aVar, c2), c2), aVar == null ? new g[]{a, b, c} : new g[]{a, b, c, aVar});
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final float i(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        c cVar;
        boolean z;
        boolean z2;
        int i10 = 1;
        boolean z3 = Math.abs(i4 - i2) > Math.abs(i3 - i);
        if (z3) {
            i6 = i;
            i5 = i2;
            i8 = i3;
            i7 = i4;
        } else {
            i5 = i;
            i6 = i2;
            i7 = i3;
            i8 = i4;
        }
        int abs = Math.abs(i7 - i5);
        int abs2 = Math.abs(i8 - i6);
        int i11 = (-abs) / 2;
        int i12 = i5 < i7 ? 1 : -1;
        int i13 = i6 < i8 ? 1 : -1;
        int i14 = i7 + i12;
        int i15 = i5;
        int i16 = i6;
        int i17 = 0;
        while (true) {
            if (i15 == i14) {
                i9 = i14;
                break;
            }
            int i18 = z3 ? i16 : i15;
            int i19 = z3 ? i15 : i16;
            if (i17 == i10) {
                cVar = this;
                z = z3;
                i9 = i14;
                z2 = true;
            } else {
                cVar = this;
                z = z3;
                i9 = i14;
                z2 = false;
            }
            if (z2 == cVar.a.e(i18, i19)) {
                if (i17 == 2) {
                    return glide.m_.c.k.l.a.b(i15, i16, i5, i6);
                }
                i17++;
            }
            i11 += abs2;
            if (i11 > 0) {
                if (i16 == i8) {
                    break;
                }
                i16 += i13;
                i11 -= abs;
            }
            i15 += i12;
            i14 = i9;
            z3 = z;
            i10 = 1;
        }
        if (i17 == 2) {
            return glide.m_.c.k.l.a.b(i9, i8, i5, i6);
        }
        return Float.NaN;
    }

    public final float j(int i, int i2, int i3, int i4) {
        float f2;
        float f3;
        float i5 = i(i, i2, i3, i4);
        int i6 = i - (i3 - i);
        int i7 = 0;
        if (i6 < 0) {
            f2 = i / (i - i6);
            i6 = 0;
        } else if (i6 >= this.a.k()) {
            f2 = ((this.a.k() - 1) - i) / (i6 - i);
            i6 = this.a.k() - 1;
        } else {
            f2 = 1.0f;
        }
        float f4 = i2;
        int i8 = (int) (f4 - ((i4 - i2) * f2));
        if (i8 < 0) {
            f3 = f4 / (i2 - i8);
        } else if (i8 >= this.a.h()) {
            f3 = ((this.a.h() - 1) - i2) / (i8 - i2);
            i7 = this.a.h() - 1;
        } else {
            i7 = i8;
            f3 = 1.0f;
        }
        return (i5 + i(i, i2, (int) (i + ((i6 - i) * f3)), i7)) - 1.0f;
    }
}
