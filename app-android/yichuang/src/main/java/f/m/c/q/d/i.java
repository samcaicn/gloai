package f.m.c.q.d;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.pdf417.decoder.DecodedBitStreamParser;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* compiled from: PDF417ScanningDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class i {
    public static final f.m.c.q.d.j.a a = new f.m.c.q.d.j.a();

    public static c a(g gVar) {
        int[] j;
        if (gVar == null || (j = gVar.j()) == null) {
            return null;
        }
        int p = p(j);
        int i = 0;
        int i2 = 0;
        for (int i3 : j) {
            i2 += p - i3;
            if (i3 > 0) {
                break;
            }
        }
        d[] d = gVar.d();
        for (int i4 = 0; i2 > 0 && d[i4] == null; i4++) {
            i2--;
        }
        for (int length = j.length - 1; length >= 0; length--) {
            i += p - j[length];
            if (j[length] > 0) {
                break;
            }
        }
        for (int length2 = d.length - 1; i > 0 && d[length2] == null; length2--) {
            i--;
        }
        return gVar.a().a(i2, i, gVar.k());
    }

    public static void b(e eVar, b[][] bVarArr) {
        int[] a2 = bVarArr[0][1].a();
        int j = (eVar.j() * eVar.l()) - r(eVar.k());
        if (a2.length != 0) {
            if (a2[0] != j) {
                bVarArr[0][1].b(j);
            }
        } else {
            if (j > 0 && j <= 928) {
                bVarArr[0][1].b(j);
                return;
            }
            throw NotFoundException.getNotFoundInstance();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0022, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int c(f.m.c.k.b r5, int r6, int r7, boolean r8, int r9, int r10) {
        /*
            if (r8 == 0) goto L4
            r0 = -1
            goto L5
        L4:
            r0 = 1
        L5:
            r1 = 0
            r2 = r9
        L7:
            r3 = 2
            if (r1 >= r3) goto L28
        La:
            if (r8 == 0) goto Lf
            if (r2 < r6) goto L22
            goto L11
        Lf:
            if (r2 >= r7) goto L22
        L11:
            boolean r4 = r5.e(r2, r10)
            if (r8 != r4) goto L22
            int r4 = r9 - r2
            int r4 = java.lang.Math.abs(r4)
            if (r4 <= r3) goto L20
            return r9
        L20:
            int r2 = r2 + r0
            goto La
        L22:
            int r0 = -r0
            r8 = r8 ^ 1
            int r1 = r1 + 1
            goto L7
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f.m.c.q.d.i.c(f.m.c.k.b, int, int, boolean, int, int):int");
    }

    public static boolean d(int i, int i2, int i3) {
        return i2 + (-2) <= i && i <= i3 + 2;
    }

    public static int e(int[] iArr, int[] iArr2, int i) {
        if ((iArr2 == null || iArr2.length <= (i / 2) + 3) && i >= 0 && i <= 512) {
            return a.a(iArr, i, iArr2);
        }
        throw ChecksumException.getChecksumInstance();
    }

    public static b[][] f(e eVar) {
        int c;
        b[][] bVarArr = (b[][]) Array.newInstance((Class<?>) b.class, eVar.l(), eVar.j() + 2);
        for (int i = 0; i < bVarArr.length; i++) {
            for (int i2 = 0; i2 < bVarArr[i].length; i2++) {
                bVarArr[i][i2] = new b();
            }
        }
        int i3 = 0;
        for (f fVar : eVar.o()) {
            if (fVar != null) {
                for (d dVar : fVar.d()) {
                    if (dVar != null && (c = dVar.c()) >= 0 && c < bVarArr.length) {
                        bVarArr[c][i3].b(dVar.e());
                    }
                }
            }
            i3++;
        }
        return bVarArr;
    }

    public static f.m.c.k.d g(e eVar) {
        b[][] f2 = f(eVar);
        b(eVar, f2);
        ArrayList arrayList = new ArrayList();
        int[] iArr = new int[eVar.l() * eVar.j()];
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i = 0; i < eVar.l(); i++) {
            int i2 = 0;
            while (i2 < eVar.j()) {
                int i3 = i2 + 1;
                int[] a2 = f2[i][i3].a();
                int j = (eVar.j() * i) + i2;
                if (a2.length == 0) {
                    arrayList.add(Integer.valueOf(j));
                } else if (a2.length == 1) {
                    iArr[j] = a2[0];
                } else {
                    arrayList3.add(Integer.valueOf(j));
                    arrayList2.add(a2);
                }
                i2 = i3;
            }
        }
        int size = arrayList2.size();
        int[][] iArr2 = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = (int[]) arrayList2.get(i4);
        }
        return h(eVar.k(), iArr, f.m.c.q.a.b(arrayList), f.m.c.q.a.b(arrayList3), iArr2);
    }

    public static f.m.c.k.d h(int i, int[] iArr, int[] iArr2, int[] iArr3, int[][] iArr4) {
        int length = iArr3.length;
        int[] iArr5 = new int[length];
        int i2 = 100;
        while (true) {
            int i3 = i2 - 1;
            if (i2 > 0) {
                for (int i4 = 0; i4 < length; i4++) {
                    iArr[iArr3[i4]] = iArr4[i4][iArr5[i4]];
                }
                try {
                    return j(iArr, i, iArr2);
                } catch (ChecksumException unused) {
                    if (length == 0) {
                        throw ChecksumException.getChecksumInstance();
                    }
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            break;
                        }
                        if (iArr5[i5] < iArr4[i5].length - 1) {
                            iArr5[i5] = iArr5[i5] + 1;
                            break;
                        }
                        iArr5[i5] = 0;
                        if (i5 == length - 1) {
                            throw ChecksumException.getChecksumInstance();
                        }
                        i5++;
                    }
                    i2 = i3;
                }
            } else {
                throw ChecksumException.getChecksumInstance();
            }
        }
    }

    public static f.m.c.k.d i(f.m.c.k.b bVar, f.m.c.g gVar, f.m.c.g gVar2, f.m.c.g gVar3, f.m.c.g gVar4, int i, int i2) {
        f gVar5;
        int i3;
        int i4;
        int i5;
        g gVar6 = null;
        g gVar7 = null;
        e eVar = null;
        c cVar = new c(bVar, gVar, gVar2, gVar3, gVar4);
        for (int i6 = 0; i6 < 2; i6++) {
            if (gVar != null) {
                gVar6 = s(bVar, cVar, gVar, true, i, i2);
            }
            if (gVar3 != null) {
                gVar7 = s(bVar, cVar, gVar3, false, i, i2);
            }
            eVar = v(gVar6, gVar7);
            if (eVar != null) {
                if (i6 == 0 && eVar.m() != null && (eVar.m().h() < cVar.h() || eVar.m().f() > cVar.f())) {
                    cVar = eVar.m();
                } else {
                    eVar.p(cVar);
                    break;
                }
            } else {
                throw NotFoundException.getNotFoundInstance();
            }
        }
        int j = eVar.j() + 1;
        eVar.q(0, gVar6);
        eVar.q(j, gVar7);
        boolean z = gVar6 != null;
        int i7 = i;
        int i8 = i2;
        for (int i9 = 1; i9 <= j; i9++) {
            int i10 = z ? i9 : j - i9;
            if (eVar.n(i10) == null) {
                if (i10 != 0 && i10 != j) {
                    gVar5 = new f(cVar);
                } else {
                    gVar5 = new g(cVar, i10 == 0);
                }
                eVar.q(i10, gVar5);
                int i11 = -1;
                int h = cVar.h();
                int i12 = -1;
                while (h <= cVar.f()) {
                    int t = t(eVar, i10, h, z);
                    if (t >= 0 && t <= cVar.e()) {
                        i5 = t;
                    } else if (i12 != i11) {
                        i5 = i12;
                    } else {
                        i3 = i12;
                        i4 = h;
                        i12 = i3;
                        h = i4 + 1;
                        i11 = -1;
                    }
                    i3 = i12;
                    int i13 = h;
                    d k = k(bVar, cVar.g(), cVar.e(), z, i5, i13, i7, i8);
                    i4 = i13;
                    if (k != null) {
                        gVar5.f(i4, k);
                        i7 = Math.min(i7, k.f());
                        i8 = Math.max(i8, k.f());
                        i12 = i5;
                        h = i4 + 1;
                        i11 = -1;
                    }
                    i12 = i3;
                    h = i4 + 1;
                    i11 = -1;
                }
            }
        }
        return g(eVar);
    }

    public static f.m.c.k.d j(int[] iArr, int i, int[] iArr2) {
        if (iArr.length != 0) {
            int i2 = 1 << (i + 1);
            int e = e(iArr, iArr2, i2);
            w(iArr, i2);
            f.m.c.k.d b = DecodedBitStreamParser.b(iArr, String.valueOf(i));
            b.k(Integer.valueOf(e));
            b.j(Integer.valueOf(iArr2.length));
            return b;
        }
        throw FormatException.getFormatInstance();
    }

    public static d k(f.m.c.k.b bVar, int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
        int i7;
        int d;
        int a2;
        int c = c(bVar, i, i2, z, i3, i4);
        int[] q = q(bVar, i, i2, z, c, i4);
        if (q == null) {
            return null;
        }
        int d2 = f.m.c.k.l.a.d(q);
        if (z) {
            i7 = c + d2;
        } else {
            for (int i8 = 0; i8 < q.length / 2; i8++) {
                int i9 = q[i8];
                q[i8] = q[(q.length - 1) - i8];
                q[(q.length - 1) - i8] = i9;
            }
            c -= d2;
            i7 = c;
        }
        if (d(d2, i5, i6) && (a2 = f.m.c.q.a.a((d = h.d(q)))) != -1) {
            return new d(c, i7, n(d), a2);
        }
        return null;
    }

    public static a l(g gVar, g gVar2) {
        a i;
        a i2;
        if (gVar == null || (i = gVar.i()) == null) {
            if (gVar2 == null) {
                return null;
            }
            return gVar2.i();
        }
        if (gVar2 == null || (i2 = gVar2.i()) == null || i.a() == i2.a() || i.b() == i2.b() || i.c() == i2.c()) {
            return i;
        }
        return null;
    }

    public static int[] m(int i) {
        int[] iArr = new int[8];
        int i2 = 0;
        int i3 = 7;
        while (true) {
            int i4 = i & 1;
            if (i4 != i2) {
                i3--;
                if (i3 < 0) {
                    return iArr;
                }
                i2 = i4;
            }
            iArr[i3] = iArr[i3] + 1;
            i >>= 1;
        }
    }

    public static int n(int i) {
        return o(m(i));
    }

    public static int o(int[] iArr) {
        return ((((iArr[0] - iArr[2]) + iArr[4]) - iArr[6]) + 9) % 9;
    }

    public static int p(int[] iArr) {
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0027 A[EDGE_INSN: B:17:0x0027->B:18:0x0027 BREAK  A[LOOP:0: B:5:0x000c->B:13:0x000c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int[] q(f.m.c.k.b r7, int r8, int r9, boolean r10, int r11, int r12) {
        /*
            r0 = 8
            int[] r1 = new int[r0]
            r2 = 1
            if (r10 == 0) goto L9
            r3 = 1
            goto La
        L9:
            r3 = -1
        La:
            r4 = 0
            r5 = r10
        Lc:
            if (r10 == 0) goto L11
            if (r11 >= r9) goto L27
            goto L13
        L11:
            if (r11 < r8) goto L27
        L13:
            if (r4 >= r0) goto L27
            boolean r6 = r7.e(r11, r12)
            if (r6 != r5) goto L22
            r6 = r1[r4]
            int r6 = r6 + r2
            r1[r4] = r6
            int r11 = r11 + r3
            goto Lc
        L22:
            int r4 = r4 + 1
            r5 = r5 ^ 1
            goto Lc
        L27:
            if (r4 == r0) goto L34
            if (r10 == 0) goto L2c
            r8 = r9
        L2c:
            if (r11 != r8) goto L32
            r7 = 7
            if (r4 != r7) goto L32
            goto L34
        L32:
            r7 = 0
            return r7
        L34:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f.m.c.q.d.i.q(f.m.c.k.b, int, int, boolean, int, int):int[]");
    }

    public static int r(int i) {
        return 2 << i;
    }

    public static g s(f.m.c.k.b bVar, c cVar, f.m.c.g gVar, boolean z, int i, int i2) {
        int b;
        g gVar2 = new g(cVar, z);
        int i3 = 0;
        while (i3 < 2) {
            int i4 = i3 == 0 ? 1 : -1;
            int c = (int) gVar.c();
            for (int d = (int) gVar.d(); d <= cVar.f() && d >= cVar.h(); d += i4) {
                d k = k(bVar, 0, bVar.k(), z, c, d, i, i2);
                if (k != null) {
                    gVar2.f(d, k);
                    if (z) {
                        b = k.d();
                    } else {
                        b = k.b();
                    }
                    c = b;
                }
            }
            i3++;
        }
        return gVar2;
    }

    public static int t(e eVar, int i, int i2, boolean z) {
        int i3 = z ? 1 : -1;
        int i4 = i - i3;
        d b = u(eVar, i4) ? eVar.n(i4).b(i2) : null;
        if (b != null) {
            return z ? b.b() : b.d();
        }
        d c = eVar.n(i).c(i2);
        if (c != null) {
            return z ? c.d() : c.b();
        }
        if (u(eVar, i4)) {
            c = eVar.n(i4).c(i2);
        }
        if (c != null) {
            return z ? c.b() : c.d();
        }
        int i5 = 0;
        while (true) {
            i -= i3;
            if (u(eVar, i)) {
                for (d dVar : eVar.n(i).d()) {
                    if (dVar != null) {
                        return (z ? dVar.b() : dVar.d()) + (i3 * i5 * (dVar.b() - dVar.d()));
                    }
                }
                i5++;
            } else {
                c m = eVar.m();
                return z ? m.g() : m.e();
            }
        }
    }

    public static boolean u(e eVar, int i) {
        return i >= 0 && i <= eVar.j() + 1;
    }

    public static e v(g gVar, g gVar2) {
        a l;
        if ((gVar == null && gVar2 == null) || (l = l(gVar, gVar2)) == null) {
            return null;
        }
        return new e(l, c.l(a(gVar), a(gVar2)));
    }

    public static void w(int[] iArr, int i) {
        if (iArr.length >= 4) {
            int i2 = iArr[0];
            if (i2 > iArr.length) {
                throw FormatException.getFormatInstance();
            }
            if (i2 == 0) {
                if (i < iArr.length) {
                    iArr[0] = iArr.length - i;
                    return;
                }
                throw FormatException.getFormatInstance();
            }
            return;
        }
        throw FormatException.getFormatInstance();
    }
}
