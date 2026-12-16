package f.m.c.p.r;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import f.m.c.g;
import f.m.c.h;
import f.m.c.p.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: RSS14Reader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class e extends a {
    public static final int[] i = {1, 10, 34, 70, 126};
    public static final int[] j = {4, 20, 48, 81};
    public static final int[] k = {0, 161, 961, 2015, 2715};
    public static final int[] l = {0, 336, 1036, 1516};
    public static final int[] m = {8, 6, 4, 3, 1};
    public static final int[] n = {2, 4, 6, 8};
    public static final int[][] o = {new int[]{3, 8, 2, 1}, new int[]{3, 5, 5, 1}, new int[]{3, 3, 7, 1}, new int[]{3, 1, 9, 1}, new int[]{2, 7, 4, 1}, new int[]{2, 5, 6, 1}, new int[]{2, 3, 8, 1}, new int[]{1, 5, 7, 1}, new int[]{1, 3, 9, 1}};
    public final List<d> g = new ArrayList();
    public final List<d> h = new ArrayList();

    public static void q(Collection<d> collection, d dVar) {
        if (dVar == null) {
            return;
        }
        boolean z = false;
        Iterator<d> it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            d next = it.next();
            if (next.b() == dVar.b()) {
                next.e();
                z = true;
                break;
            }
        }
        if (z) {
            return;
        }
        collection.add(dVar);
    }

    public static boolean s(d dVar, d dVar2) {
        int a = (dVar.a() + (dVar2.a() * 16)) % 79;
        int c = (dVar.d().c() * 9) + dVar2.d().c();
        if (c > 72) {
            c--;
        }
        if (c > 8) {
            c--;
        }
        return a == c;
    }

    public static f.m.c.f t(d dVar, d dVar2) {
        String valueOf = String.valueOf((dVar.b() * 4537077) + dVar2.b());
        StringBuilder sb = new StringBuilder(14);
        for (int length = 13 - valueOf.length(); length > 0; length--) {
            sb.append('0');
        }
        sb.append(valueOf);
        int i2 = 0;
        for (int i3 = 0; i3 < 13; i3++) {
            int charAt = sb.charAt(i3) - '0';
            if ((i3 & 1) == 0) {
                charAt *= 3;
            }
            i2 += charAt;
        }
        int i4 = 10 - (i2 % 10);
        if (i4 == 10) {
            i4 = 0;
        }
        sb.append(i4);
        g[] a = dVar.d().a();
        g[] a2 = dVar2.d().a();
        return new f.m.c.f(String.valueOf(sb.toString()), null, new g[]{a[0], a[1], a2[0], a2[1]}, BarcodeFormat.RSS_14);
    }

    @Override // f.m.c.p.k
    public f.m.c.f b(int i2, f.m.c.k.a aVar, Map<DecodeHintType, ?> map) {
        q(this.g, v(aVar, false, i2, map));
        aVar.p();
        q(this.h, v(aVar, true, i2, map));
        aVar.p();
        for (d dVar : this.g) {
            if (dVar.c() > 1) {
                for (d dVar2 : this.h) {
                    if (dVar2.c() > 1 && s(dVar, dVar2)) {
                        return t(dVar, dVar2);
                    }
                }
            }
        }
        throw NotFoundException.getNotFoundInstance();
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x003f, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0025, code lost:
    
        if (r1 < 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x003d, code lost:
    
        if (r1 < 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0041, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0042, code lost:
    
        r5 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(boolean r10, int r11) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.m.c.p.r.e.r(boolean, int):void");
    }

    @Override // f.m.c.p.k, f.m.c.e
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    public final b u(f.m.c.k.a aVar, c cVar, boolean z) {
        int[] h = h();
        h[0] = 0;
        h[1] = 0;
        h[2] = 0;
        h[3] = 0;
        h[4] = 0;
        h[5] = 0;
        h[6] = 0;
        h[7] = 0;
        if (z) {
            k.f(aVar, cVar.b()[0], h);
        } else {
            k.e(aVar, cVar.b()[1] + 1, h);
            int i2 = 0;
            for (int length = h.length - 1; i2 < length; length--) {
                int i3 = h[i2];
                h[i2] = h[length];
                h[length] = i3;
                i2++;
            }
        }
        int i4 = z ? 16 : 15;
        float d = f.m.c.k.l.a.d(h) / i4;
        int[] l2 = l();
        int[] j2 = j();
        float[] m2 = m();
        float[] k2 = k();
        for (int i5 = 0; i5 < h.length; i5++) {
            float f2 = h[i5] / d;
            int i6 = (int) (0.5f + f2);
            if (i6 <= 0) {
                i6 = 1;
            } else if (i6 > 8) {
                i6 = 8;
            }
            int i7 = i5 / 2;
            if ((i5 & 1) == 0) {
                l2[i7] = i6;
                m2[i7] = f2 - i6;
            } else {
                j2[i7] = i6;
                k2[i7] = f2 - i6;
            }
        }
        r(z, i4);
        int i8 = 0;
        int i9 = 0;
        for (int length2 = l2.length - 1; length2 >= 0; length2--) {
            i8 = (i8 * 9) + l2[length2];
            i9 += l2[length2];
        }
        int i10 = 0;
        int i11 = 0;
        for (int length3 = j2.length - 1; length3 >= 0; length3--) {
            i10 = (i10 * 9) + j2[length3];
            i11 += j2[length3];
        }
        int i12 = i8 + (i10 * 3);
        if (!z) {
            if ((i11 & 1) == 0 && i11 <= 10 && i11 >= 4) {
                int i13 = (10 - i11) / 2;
                int i14 = n[i13];
                return new b((f.b(j2, 9 - i14, false) * j[i13]) + f.b(l2, i14, true) + l[i13], i12);
            }
            throw NotFoundException.getNotFoundInstance();
        }
        if ((i9 & 1) == 0 && i9 <= 12 && i9 >= 4) {
            int i15 = (12 - i9) / 2;
            int i16 = m[i15];
            return new b((f.b(l2, i16, false) * i[i15]) + f.b(j2, 9 - i16, true) + k[i15], i12);
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final d v(f.m.c.k.a aVar, boolean z, int i2, Map<DecodeHintType, ?> map) {
        try {
            c x = x(aVar, i2, z, w(aVar, 0, z));
            h hVar = map == null ? null : (h) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK);
            if (hVar != null) {
                float f2 = (r2[0] + r2[1]) / 2.0f;
                if (z) {
                    f2 = (aVar.l() - 1) - f2;
                }
                hVar.a(new g(f2, i2));
            }
            b u = u(aVar, x, true);
            b u2 = u(aVar, x, false);
            return new d((u.b() * 1597) + u2.b(), u.a() + (u2.a() * 4), x);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public final int[] w(f.m.c.k.a aVar, int i2, boolean z) {
        int[] i3 = i();
        i3[0] = 0;
        i3[1] = 0;
        i3[2] = 0;
        i3[3] = 0;
        int l2 = aVar.l();
        boolean z2 = false;
        while (i2 < l2) {
            z2 = !aVar.h(i2);
            if (z == z2) {
                break;
            }
            i2++;
        }
        int i4 = i2;
        int i5 = 0;
        while (i2 < l2) {
            if (aVar.h(i2) ^ z2) {
                i3[i5] = i3[i5] + 1;
            } else {
                if (i5 != 3) {
                    i5++;
                } else {
                    if (a.o(i3)) {
                        return new int[]{i4, i2};
                    }
                    i4 += i3[0] + i3[1];
                    i3[0] = i3[2];
                    i3[1] = i3[3];
                    i3[2] = 0;
                    i3[3] = 0;
                    i5--;
                }
                i3[i5] = 1;
                z2 = !z2;
            }
            i2++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final c x(f.m.c.k.a aVar, int i2, boolean z, int[] iArr) {
        int i3;
        int i4;
        boolean h = aVar.h(iArr[0]);
        int i5 = iArr[0] - 1;
        while (i5 >= 0 && (aVar.h(i5) ^ h)) {
            i5--;
        }
        int i6 = i5 + 1;
        int i7 = iArr[0] - i6;
        int[] i8 = i();
        System.arraycopy(i8, 0, i8, 1, i8.length - 1);
        i8[0] = i7;
        int p = a.p(i8, o);
        int i9 = iArr[1];
        if (z) {
            int l2 = (aVar.l() - 1) - i6;
            i3 = (aVar.l() - 1) - i9;
            i4 = l2;
        } else {
            i3 = i9;
            i4 = i6;
        }
        return new c(p, new int[]{i6, iArr[1]}, i4, i3, i2);
    }
}
