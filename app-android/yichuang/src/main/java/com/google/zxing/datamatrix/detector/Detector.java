package com.google.zxing.datamatrix.detector;

import com.google.zxing.NotFoundException;
import f.m.c.g;
import f.m.c.k.f;
import f.m.c.k.h;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class Detector {
    public final f.m.c.k.b a;
    public final f.m.c.k.l.b b;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static final class ResultPointsAndTransitionsComparator implements Serializable, Comparator<b> {
        public ResultPointsAndTransitionsComparator() {
        }

        @Override // java.util.Comparator
        public int compare(b bVar, b bVar2) {
            return bVar.c() - bVar2.c();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static final class b {
        public final g a;
        public final g b;
        public final int c;

        public g a() {
            return this.a;
        }

        public g b() {
            return this.b;
        }

        public int c() {
            return this.c;
        }

        public String toString() {
            return this.a + "/" + this.b + '/' + this.c;
        }

        public b(g gVar, g gVar2, int i) {
            this.a = gVar;
            this.b = gVar2;
            this.c = i;
        }
    }

    public Detector(f.m.c.k.b bVar) {
        this.a = bVar;
        this.b = new f.m.c.k.l.b(bVar);
    }

    public static int d(g gVar, g gVar2) {
        return f.m.c.k.l.a.c(g.b(gVar, gVar2));
    }

    public static void e(Map<g, Integer> map, g gVar) {
        Integer num = map.get(gVar);
        map.put(gVar, Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public static f.m.c.k.b g(f.m.c.k.b bVar, g gVar, g gVar2, g gVar3, g gVar4, int i, int i2) {
        float f = i - 0.5f;
        float f2 = i2 - 0.5f;
        return h.b().c(bVar, i, i2, 0.5f, 0.5f, f, 0.5f, f, f2, 0.5f, f2, gVar.c(), gVar.d(), gVar4.c(), gVar4.d(), gVar3.c(), gVar3.d(), gVar2.c(), gVar2.d());
    }

    public final g a(g gVar, g gVar2, g gVar3, g gVar4, int i) {
        float f = i;
        float d = d(gVar, gVar2) / f;
        float d2 = d(gVar3, gVar4);
        g gVar5 = new g(gVar4.c() + (((gVar4.c() - gVar3.c()) / d2) * d), gVar4.d() + (d * ((gVar4.d() - gVar3.d()) / d2)));
        float d3 = d(gVar, gVar3) / f;
        float d4 = d(gVar2, gVar4);
        g gVar6 = new g(gVar4.c() + (((gVar4.c() - gVar2.c()) / d4) * d3), gVar4.d() + (d3 * ((gVar4.d() - gVar2.d()) / d4)));
        if (f(gVar5)) {
            return (f(gVar6) && Math.abs(h(gVar3, gVar5).c() - h(gVar2, gVar5).c()) > Math.abs(h(gVar3, gVar6).c() - h(gVar2, gVar6).c())) ? gVar6 : gVar5;
        }
        if (f(gVar6)) {
            return gVar6;
        }
        return null;
    }

    public final g b(g gVar, g gVar2, g gVar3, g gVar4, int i, int i2) {
        float d = d(gVar, gVar2) / i;
        float d2 = d(gVar3, gVar4);
        g gVar5 = new g(gVar4.c() + (((gVar4.c() - gVar3.c()) / d2) * d), gVar4.d() + (d * ((gVar4.d() - gVar3.d()) / d2)));
        float d3 = d(gVar, gVar3) / i2;
        float d4 = d(gVar2, gVar4);
        g gVar6 = new g(gVar4.c() + (((gVar4.c() - gVar2.c()) / d4) * d3), gVar4.d() + (d3 * ((gVar4.d() - gVar2.d()) / d4)));
        if (f(gVar5)) {
            return (f(gVar6) && Math.abs(i - h(gVar3, gVar5).c()) + Math.abs(i2 - h(gVar2, gVar5).c()) > Math.abs(i - h(gVar3, gVar6).c()) + Math.abs(i2 - h(gVar2, gVar6).c())) ? gVar6 : gVar5;
        }
        if (f(gVar6)) {
            return gVar6;
        }
        return null;
    }

    public f c() {
        g gVar;
        g gVar2;
        f.m.c.k.b g;
        g[] c = this.b.c();
        g gVar3 = c[0];
        g gVar4 = c[1];
        g gVar5 = c[2];
        g gVar6 = c[3];
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(h(gVar3, gVar4));
        arrayList.add(h(gVar3, gVar5));
        arrayList.add(h(gVar4, gVar6));
        arrayList.add(h(gVar5, gVar6));
        a aVar = null;
        Collections.sort(arrayList, new ResultPointsAndTransitionsComparator());
        b bVar = (b) arrayList.get(0);
        b bVar2 = (b) arrayList.get(1);
        HashMap hashMap = new HashMap();
        e(hashMap, bVar.a());
        e(hashMap, bVar.b());
        e(hashMap, bVar2.a());
        e(hashMap, bVar2.b());
        a aVar2 = null;
        a aVar3 = null;
        for (Map.Entry entry : hashMap.entrySet()) {
            a aVar4 = (g) entry.getKey();
            if (((Integer) entry.getValue()).intValue() == 2) {
                aVar2 = aVar4;
            } else if (aVar == null) {
                aVar = aVar4;
            } else {
                aVar3 = aVar4;
            }
        }
        if (aVar != null && aVar2 != null && aVar3 != null) {
            g[] gVarArr = {aVar, aVar2, aVar3};
            g.e(gVarArr);
            g gVar7 = gVarArr[0];
            g gVar8 = gVarArr[1];
            g gVar9 = gVarArr[2];
            if (!hashMap.containsKey(gVar3)) {
                gVar = gVar3;
            } else if (hashMap.containsKey(gVar4)) {
                gVar = !hashMap.containsKey(gVar5) ? gVar5 : gVar6;
            } else {
                gVar = gVar4;
            }
            int c2 = h(gVar9, gVar).c();
            int c3 = h(gVar7, gVar).c();
            if ((c2 & 1) == 1) {
                c2++;
            }
            int i = c2 + 2;
            if ((c3 & 1) == 1) {
                c3++;
            }
            int i2 = c3 + 2;
            if (i * 4 < i2 * 7 && i2 * 4 < i * 7) {
                g a2 = a(gVar8, gVar7, gVar9, gVar, Math.min(i2, i));
                if (a2 != null) {
                    gVar = a2;
                }
                int max = Math.max(h(gVar9, gVar).c(), h(gVar7, gVar).c()) + 1;
                if ((max & 1) == 1) {
                    max++;
                }
                int i3 = max;
                g = g(this.a, gVar9, gVar8, gVar7, gVar, i3, i3);
                gVar2 = gVar9;
            } else {
                gVar2 = gVar9;
                g b2 = b(gVar8, gVar7, gVar9, gVar, i, i2);
                if (b2 != null) {
                    gVar = b2;
                }
                int c4 = h(gVar2, gVar).c();
                int c5 = h(gVar7, gVar).c();
                if ((c4 & 1) == 1) {
                    c4++;
                }
                int i4 = c4;
                if ((c5 & 1) == 1) {
                    c5++;
                }
                g = g(this.a, gVar2, gVar8, gVar7, gVar, i4, c5);
            }
            return new f(g, new g[]{gVar2, gVar8, gVar7, gVar});
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final boolean f(g gVar) {
        return gVar.c() >= 0.0f && gVar.c() < ((float) this.a.k()) && gVar.d() > 0.0f && gVar.d() < ((float) this.a.h());
    }

    public final b h(g gVar, g gVar2) {
        int c = (int) gVar.c();
        int d = (int) gVar.d();
        int c2 = (int) gVar2.c();
        int d2 = (int) gVar2.d();
        int i = 0;
        boolean z = Math.abs(d2 - d) > Math.abs(c2 - c);
        if (z) {
            d = c;
            c = d;
            d2 = c2;
            c2 = d2;
        }
        int abs = Math.abs(c2 - c);
        int abs2 = Math.abs(d2 - d);
        int i2 = (-abs) / 2;
        int i3 = d < d2 ? 1 : -1;
        int i4 = c >= c2 ? -1 : 1;
        boolean e = this.a.e(z ? d : c, z ? c : d);
        while (c != c2) {
            boolean e2 = this.a.e(z ? d : c, z ? c : d);
            if (e2 != e) {
                i++;
                e = e2;
            }
            i2 += abs2;
            if (i2 > 0) {
                if (d == d2) {
                    break;
                }
                d += i3;
                i2 -= abs;
            }
            c += i4;
        }
        return new b(gVar, gVar2, i);
    }
}
