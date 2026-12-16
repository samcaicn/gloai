package f.m.c.p.r.g;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import f.m.c.f;
import f.m.c.g;
import f.m.c.p.k;
import f.m.c.p.r.g.e.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: RSSExpandedReader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d extends f.m.c.p.r.a {
    public static final int[] k = {7, 5, 4, 3, 1};
    public static final int[] l = {4, 20, 52, 104, 204};
    public static final int[] m = {0, 348, 1388, 2948, 3988};
    public static final int[][] n = {new int[]{1, 8, 4, 1}, new int[]{3, 6, 4, 1}, new int[]{3, 4, 6, 1}, new int[]{3, 2, 8, 1}, new int[]{2, 6, 5, 1}, new int[]{2, 2, 9, 1}};
    public static final int[][] o = {new int[]{1, 3, 9, 27, 81, 32, 96, 77}, new int[]{20, 60, 180, 118, 143, 7, 21, 63}, new int[]{189, 145, 13, 39, 117, 140, 209, 205}, new int[]{193, 157, 49, 147, 19, 57, 171, 91}, new int[]{62, 186, 136, 197, 169, 85, 44, 132}, new int[]{185, 133, 188, 142, 4, 12, 36, 108}, new int[]{113, 128, 173, 97, 80, 29, 87, 50}, new int[]{150, 28, 84, 41, 123, 158, 52, 156}, new int[]{46, 138, 203, 187, 139, 206, 196, 166}, new int[]{76, 17, 51, 153, 37, 111, 122, 155}, new int[]{43, 129, 176, 106, 107, 110, 119, 146}, new int[]{16, 48, 144, 10, 30, 90, 59, 177}, new int[]{109, 116, 137, 200, 178, 112, 125, 164}, new int[]{70, 210, 208, 202, 184, 130, 179, 115}, new int[]{134, 191, 151, 31, 93, 68, 204, 190}, new int[]{148, 22, 66, 198, 172, 94, 71, 2}, new int[]{6, 18, 54, 162, 64, 192, 154, 40}, new int[]{120, 149, 25, 75, 14, 42, 126, 167}, new int[]{79, 26, 78, 23, 69, 207, 199, 175}, new int[]{103, 98, 83, 38, 114, 131, 182, 124}, new int[]{161, 61, 183, 127, 170, 88, 53, 159}, new int[]{55, 165, 73, 8, 24, 72, 5, 15}, new int[]{45, 135, 194, 160, 58, 174, 100, 89}};
    public static final int[][] p = {new int[]{0, 0}, new int[]{0, 1, 1}, new int[]{0, 2, 1, 3}, new int[]{0, 4, 1, 3, 2}, new int[]{0, 4, 1, 3, 3, 5}, new int[]{0, 4, 1, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 2, 3, 3}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 4}, new int[]{0, 0, 1, 1, 2, 2, 3, 4, 5, 5}, new int[]{0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 5}};
    public final List<b> g = new ArrayList(11);
    public final List<c> h = new ArrayList();
    public final int[] i = new int[2];
    public boolean j;

    public static boolean A(Iterable<b> iterable, Iterable<c> iterable2) {
        boolean z;
        boolean z2;
        Iterator<c> it = iterable2.iterator();
        do {
            z = false;
            if (!it.hasNext()) {
                return false;
            }
            c next = it.next();
            Iterator<b> it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = true;
                    break;
                }
                b next2 = it2.next();
                Iterator<b> it3 = next.a().iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (next2.equals(it3.next())) {
                        z2 = true;
                        break;
                    }
                }
                if (!z2) {
                    break;
                }
            }
        } while (!z);
        return true;
    }

    public static boolean B(List<b> list) {
        boolean z;
        for (int[] iArr : p) {
            if (list.size() <= iArr.length) {
                int i = 0;
                while (true) {
                    if (i >= list.size()) {
                        z = true;
                        break;
                    }
                    if (list.get(i).b().c() != iArr[i]) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (z) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void D(List<b> list, List<c> list2) {
        boolean z;
        Iterator<c> it = list2.iterator();
        while (it.hasNext()) {
            c next = it.next();
            if (next.a().size() != list.size()) {
                Iterator<b> it2 = next.a().iterator();
                while (true) {
                    z = false;
                    boolean z2 = true;
                    if (!it2.hasNext()) {
                        z = true;
                        break;
                    }
                    b next2 = it2.next();
                    Iterator<b> it3 = list.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            z2 = false;
                            break;
                        } else if (next2.equals(it3.next())) {
                            break;
                        }
                    }
                    if (!z2) {
                        break;
                    }
                }
                if (z) {
                    it.remove();
                }
            }
        }
    }

    public static void F(int[] iArr) {
        int length = iArr.length;
        for (int i = 0; i < length / 2; i++) {
            int i2 = iArr[i];
            int i3 = (length - i) - 1;
            iArr[i] = iArr[i3];
            iArr[i3] = i2;
        }
    }

    public static f u(List<b> list) {
        String d = j.a(a.a(list)).d();
        g[] a = list.get(0).b().a();
        g[] a2 = list.get(list.size() - 1).b().a();
        return new f(d, null, new g[]{a[0], a[1], a2[0], a2[1]}, BarcodeFormat.RSS_EXPANDED);
    }

    public static int y(f.m.c.k.a aVar, int i) {
        if (aVar.h(i)) {
            return aVar.j(aVar.k(i));
        }
        return aVar.k(aVar.j(i));
    }

    public static boolean z(f.m.c.p.r.c cVar, boolean z, boolean z2) {
        return (cVar.c() == 0 && z && z2) ? false : true;
    }

    public final f.m.c.p.r.c C(f.m.c.k.a aVar, int i, boolean z) {
        int i2;
        int i3;
        int i4;
        if (z) {
            int i5 = this.i[0] - 1;
            while (i5 >= 0 && !aVar.h(i5)) {
                i5--;
            }
            int i6 = i5 + 1;
            int[] iArr = this.i;
            i4 = iArr[0] - i6;
            i2 = iArr[1];
            i3 = i6;
        } else {
            int[] iArr2 = this.i;
            int i7 = iArr2[0];
            int k2 = aVar.k(iArr2[1] + 1);
            i2 = k2;
            i3 = i7;
            i4 = k2 - this.i[1];
        }
        int[] i8 = i();
        System.arraycopy(i8, 0, i8, 1, i8.length - 1);
        i8[0] = i4;
        try {
            return new f.m.c.p.r.c(f.m.c.p.r.a.p(i8, n), new int[]{i3, i2}, i3, i2, i);
        } catch (NotFoundException unused) {
            return null;
        }
    }

    public b E(f.m.c.k.a aVar, List<b> list, int i) {
        f.m.c.p.r.c C;
        f.m.c.p.r.b bVar;
        boolean z = list.size() % 2 == 0;
        if (this.j) {
            z = !z;
        }
        int i2 = -1;
        boolean z2 = true;
        do {
            x(aVar, list, i2);
            C = C(aVar, i, z);
            if (C == null) {
                i2 = y(aVar, this.i[0]);
            } else {
                z2 = false;
            }
        } while (z2);
        f.m.c.p.r.b v = v(aVar, C, z, true);
        if (!list.isEmpty() && list.get(list.size() - 1).f()) {
            throw NotFoundException.getNotFoundInstance();
        }
        try {
            bVar = v(aVar, C, z, false);
        } catch (NotFoundException unused) {
            bVar = null;
        }
        return new b(v, bVar, C, true);
    }

    public final void G(int i, boolean z) {
        boolean z2 = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            if (i2 >= this.h.size()) {
                break;
            }
            c cVar = this.h.get(i2);
            if (cVar.b() > i) {
                z2 = cVar.c(this.g);
                break;
            } else {
                z3 = cVar.c(this.g);
                i2++;
            }
        }
        if (z2 || z3 || A(this.g, this.h)) {
            return;
        }
        this.h.add(i2, new c(this.g, i, z));
        D(this.g, this.h);
    }

    @Override // f.m.c.p.k
    public f b(int i, f.m.c.k.a aVar, Map<DecodeHintType, ?> map) {
        this.g.clear();
        this.j = false;
        try {
            return u(w(i, aVar));
        } catch (NotFoundException unused) {
            this.g.clear();
            this.j = true;
            return u(w(i, aVar));
        }
    }

    public final void q(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int d = f.m.c.k.l.a.d(l());
        int d2 = f.m.c.k.l.a.d(j());
        boolean z5 = true;
        if (d > 13) {
            z = false;
            z2 = true;
        } else {
            z = d < 4;
            z2 = false;
        }
        if (d2 > 13) {
            z3 = false;
            z4 = true;
        } else {
            z3 = d2 < 4;
            z4 = false;
        }
        int i2 = (d + d2) - i;
        boolean z6 = (d & 1) == 1;
        boolean z7 = (d2 & 1) == 0;
        if (i2 == 1) {
            if (z6) {
                if (z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z5 = z;
                z2 = true;
            } else {
                if (!z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z5 = z;
                z4 = true;
            }
        } else if (i2 == -1) {
            if (z6) {
                if (z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
            } else {
                if (!z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z5 = z;
                z3 = true;
            }
        } else {
            if (i2 != 0) {
                throw NotFoundException.getNotFoundInstance();
            }
            if (z6) {
                if (!z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                if (d >= d2) {
                    z5 = z;
                    z3 = true;
                    z2 = true;
                }
                z4 = true;
            } else {
                if (z7) {
                    throw NotFoundException.getNotFoundInstance();
                }
                z5 = z;
            }
        }
        if (z5) {
            if (!z2) {
                f.m.c.p.r.a.n(l(), m());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z2) {
            f.m.c.p.r.a.g(l(), m());
        }
        if (z3) {
            if (!z4) {
                f.m.c.p.r.a.n(j(), m());
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        if (z4) {
            f.m.c.p.r.a.g(j(), k());
        }
    }

    public final boolean r() {
        b bVar = this.g.get(0);
        f.m.c.p.r.b c = bVar.c();
        f.m.c.p.r.b d = bVar.d();
        if (d == null) {
            return false;
        }
        int a = d.a();
        int i = 2;
        for (int i2 = 1; i2 < this.g.size(); i2++) {
            b bVar2 = this.g.get(i2);
            a += bVar2.c().a();
            i++;
            f.m.c.p.r.b d2 = bVar2.d();
            if (d2 != null) {
                a += d2.a();
                i++;
            }
        }
        return ((i + (-4)) * 211) + (a % 211) == c.b();
    }

    @Override // f.m.c.p.k, f.m.c.e
    public void reset() {
        this.g.clear();
        this.h.clear();
    }

    public final List<b> s(List<c> list, int i) {
        while (i < this.h.size()) {
            c cVar = this.h.get(i);
            this.g.clear();
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                this.g.addAll(it.next().a());
            }
            this.g.addAll(cVar.a());
            if (B(this.g)) {
                if (r()) {
                    return this.g;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list);
                arrayList.add(cVar);
                try {
                    return s(arrayList, i + 1);
                } catch (NotFoundException unused) {
                    continue;
                }
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final List<b> t(boolean z) {
        List<b> list = null;
        if (this.h.size() > 25) {
            this.h.clear();
            return null;
        }
        this.g.clear();
        if (z) {
            Collections.reverse(this.h);
        }
        try {
            list = s(new ArrayList(), 0);
        } catch (NotFoundException unused) {
        }
        if (z) {
            Collections.reverse(this.h);
        }
        return list;
    }

    public f.m.c.p.r.b v(f.m.c.k.a aVar, f.m.c.p.r.c cVar, boolean z, boolean z2) {
        int[] h = h();
        h[0] = 0;
        h[1] = 0;
        h[2] = 0;
        h[3] = 0;
        h[4] = 0;
        h[5] = 0;
        h[6] = 0;
        h[7] = 0;
        if (z2) {
            k.f(aVar, cVar.b()[0], h);
        } else {
            k.e(aVar, cVar.b()[1], h);
            int i = 0;
            for (int length = h.length - 1; i < length; length--) {
                int i2 = h[i];
                h[i] = h[length];
                h[length] = i2;
                i++;
            }
        }
        float d = f.m.c.k.l.a.d(h) / 17.0f;
        float f2 = (cVar.b()[1] - cVar.b()[0]) / 15.0f;
        if (Math.abs(d - f2) / f2 <= 0.3f) {
            int[] l2 = l();
            int[] j = j();
            float[] m2 = m();
            float[] k2 = k();
            for (int i3 = 0; i3 < h.length; i3++) {
                float f3 = (h[i3] * 1.0f) / d;
                int i4 = (int) (0.5f + f3);
                if (i4 <= 0) {
                    if (f3 < 0.3f) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    i4 = 1;
                } else if (i4 > 8) {
                    if (f3 > 8.7f) {
                        throw NotFoundException.getNotFoundInstance();
                    }
                    i4 = 8;
                }
                int i5 = i3 / 2;
                if ((i3 & 1) == 0) {
                    l2[i5] = i4;
                    m2[i5] = f3 - i4;
                } else {
                    j[i5] = i4;
                    k2[i5] = f3 - i4;
                }
            }
            q(17);
            int c = (((cVar.c() * 4) + (z ? 0 : 2)) + (!z2 ? 1 : 0)) - 1;
            int i6 = 0;
            int i7 = 0;
            for (int length2 = l2.length - 1; length2 >= 0; length2--) {
                if (z(cVar, z, z2)) {
                    i6 += l2[length2] * o[c][length2 * 2];
                }
                i7 += l2[length2];
            }
            int i8 = 0;
            for (int length3 = j.length - 1; length3 >= 0; length3--) {
                if (z(cVar, z, z2)) {
                    i8 += j[length3] * o[c][(length3 * 2) + 1];
                }
            }
            int i9 = i6 + i8;
            if ((i7 & 1) == 0 && i7 <= 13 && i7 >= 4) {
                int i10 = (13 - i7) / 2;
                int i11 = k[i10];
                return new f.m.c.p.r.b((f.m.c.p.r.f.b(l2, i11, true) * l[i10]) + f.m.c.p.r.f.b(j, 9 - i11, false) + m[i10], i9);
            }
            throw NotFoundException.getNotFoundInstance();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public List<b> w(int i, f.m.c.k.a aVar) {
        while (true) {
            try {
                this.g.add(E(aVar, this.g, i));
            } catch (NotFoundException e) {
                if (!this.g.isEmpty()) {
                    if (r()) {
                        return this.g;
                    }
                    boolean z = !this.h.isEmpty();
                    G(i, false);
                    if (z) {
                        List<b> t = t(false);
                        if (t != null) {
                            return t;
                        }
                        List<b> t2 = t(true);
                        if (t2 != null) {
                            return t2;
                        }
                    }
                    throw NotFoundException.getNotFoundInstance();
                }
                throw e;
            }
        }
    }

    public final void x(f.m.c.k.a aVar, List<b> list, int i) {
        int[] i2 = i();
        i2[0] = 0;
        i2[1] = 0;
        i2[2] = 0;
        i2[3] = 0;
        int l2 = aVar.l();
        if (i < 0) {
            i = list.isEmpty() ? 0 : list.get(list.size() - 1).b().b()[1];
        }
        boolean z = list.size() % 2 != 0;
        if (this.j) {
            z = !z;
        }
        boolean z2 = false;
        while (i < l2) {
            z2 = !aVar.h(i);
            if (!z2) {
                break;
            } else {
                i++;
            }
        }
        boolean z3 = z2;
        int i3 = 0;
        int i4 = i;
        while (i < l2) {
            if (aVar.h(i) ^ z3) {
                i2[i3] = i2[i3] + 1;
            } else {
                if (i3 == 3) {
                    if (z) {
                        F(i2);
                    }
                    if (f.m.c.p.r.a.o(i2)) {
                        int[] iArr = this.i;
                        iArr[0] = i4;
                        iArr[1] = i;
                        return;
                    }
                    if (z) {
                        F(i2);
                    }
                    i4 += i2[0] + i2[1];
                    i2[0] = i2[2];
                    i2[1] = i2[3];
                    i2[2] = 0;
                    i2[3] = 0;
                    i3--;
                } else {
                    i3++;
                }
                i2[i3] = 1;
                z3 = !z3;
            }
            i++;
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
