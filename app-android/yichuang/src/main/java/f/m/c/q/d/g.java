package f.m.c.q.d;

/* compiled from: DetectionResultRowIndicatorColumn.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class g extends f {
    public final boolean c;

    public g(c cVar, boolean z) {
        super(cVar);
        this.c = z;
    }

    public void g(a aVar) {
        d[] d = d();
        m();
        l(d, aVar);
        c a = a();
        f.m.c.g i = this.c ? a.i() : a.j();
        f.m.c.g c = this.c ? a.c() : a.d();
        int e = e((int) i.d());
        int e2 = e((int) c.d());
        int i2 = -1;
        int i3 = 0;
        int i4 = 1;
        while (e < e2) {
            if (d[e] != null) {
                d dVar = d[e];
                int c2 = dVar.c() - i2;
                if (c2 == 0) {
                    i3++;
                } else {
                    if (c2 == 1) {
                        i4 = Math.max(i4, i3);
                        i2 = dVar.c();
                    } else if (c2 < 0 || dVar.c() >= aVar.c() || c2 > e) {
                        d[e] = null;
                    } else {
                        if (i4 > 2) {
                            c2 *= i4 - 2;
                        }
                        boolean z = c2 >= e;
                        for (int i5 = 1; i5 <= c2 && !z; i5++) {
                            z = d[e - i5] != null;
                        }
                        if (z) {
                            d[e] = null;
                        } else {
                            i2 = dVar.c();
                        }
                    }
                    i3 = 1;
                }
            }
            e++;
        }
    }

    public final void h(a aVar) {
        c a = a();
        f.m.c.g i = this.c ? a.i() : a.j();
        f.m.c.g c = this.c ? a.c() : a.d();
        int e = e((int) c.d());
        d[] d = d();
        int i2 = -1;
        int i3 = 0;
        int i4 = 1;
        for (int e2 = e((int) i.d()); e2 < e; e2++) {
            if (d[e2] != null) {
                d dVar = d[e2];
                dVar.j();
                int c2 = dVar.c() - i2;
                if (c2 == 0) {
                    i3++;
                } else {
                    if (c2 == 1) {
                        i4 = Math.max(i4, i3);
                        i2 = dVar.c();
                    } else if (dVar.c() >= aVar.c()) {
                        d[e2] = null;
                    } else {
                        i2 = dVar.c();
                    }
                    i3 = 1;
                }
            }
        }
    }

    public a i() {
        d[] d = d();
        b bVar = new b();
        b bVar2 = new b();
        b bVar3 = new b();
        b bVar4 = new b();
        for (d dVar : d) {
            if (dVar != null) {
                dVar.j();
                int e = dVar.e() % 30;
                int c = dVar.c();
                if (!this.c) {
                    c += 2;
                }
                int i = c % 3;
                if (i == 0) {
                    bVar2.b((e * 3) + 1);
                } else if (i == 1) {
                    bVar4.b(e / 3);
                    bVar3.b(e % 3);
                } else if (i == 2) {
                    bVar.b(e + 1);
                }
            }
        }
        if (bVar.a().length == 0 || bVar2.a().length == 0 || bVar3.a().length == 0 || bVar4.a().length == 0 || bVar.a()[0] <= 0 || bVar2.a()[0] + bVar3.a()[0] < 3 || bVar2.a()[0] + bVar3.a()[0] > 90) {
            return null;
        }
        a aVar = new a(bVar.a()[0], bVar2.a()[0], bVar3.a()[0], bVar4.a()[0]);
        l(d, aVar);
        return aVar;
    }

    public int[] j() {
        int c;
        a i = i();
        if (i == null) {
            return null;
        }
        h(i);
        int c2 = i.c();
        int[] iArr = new int[c2];
        for (d dVar : d()) {
            if (dVar != null && (c = dVar.c()) < c2) {
                iArr[c] = iArr[c] + 1;
            }
        }
        return iArr;
    }

    public boolean k() {
        return this.c;
    }

    public final void l(d[] dVarArr, a aVar) {
        for (int i = 0; i < dVarArr.length; i++) {
            d dVar = dVarArr[i];
            if (dVarArr[i] != null) {
                int e = dVar.e() % 30;
                int c = dVar.c();
                if (c > aVar.c()) {
                    dVarArr[i] = null;
                } else {
                    if (!this.c) {
                        c += 2;
                    }
                    int i2 = c % 3;
                    if (i2 != 0) {
                        if (i2 != 1) {
                            if (i2 == 2 && e + 1 != aVar.a()) {
                                dVarArr[i] = null;
                            }
                        } else if (e / 3 != aVar.b() || e % 3 != aVar.d()) {
                            dVarArr[i] = null;
                        }
                    } else if ((e * 3) + 1 != aVar.e()) {
                        dVarArr[i] = null;
                    }
                }
            }
        }
    }

    public final void m() {
        for (d dVar : d()) {
            if (dVar != null) {
                dVar.j();
            }
        }
    }

    @Override // f.m.c.q.d.f
    public String toString() {
        return "IsLeft: " + this.c + '\n' + super.toString();
    }
}
