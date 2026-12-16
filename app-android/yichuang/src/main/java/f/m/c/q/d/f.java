package f.m.c.q.d;

import java.util.Formatter;

/* compiled from: DetectionResultColumn.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class f {
    public final c a;
    public final d[] b;

    public f(c cVar) {
        this.a = new c(cVar);
        this.b = new d[(cVar.f() - cVar.h()) + 1];
    }

    public final c a() {
        return this.a;
    }

    public final d b(int i) {
        return this.b[e(i)];
    }

    public final d c(int i) {
        d dVar;
        d dVar2;
        d b = b(i);
        if (b != null) {
            return b;
        }
        for (int i2 = 1; i2 < 5; i2++) {
            int e = e(i) - i2;
            if (e >= 0 && (dVar2 = this.b[e]) != null) {
                return dVar2;
            }
            int e2 = e(i) + i2;
            d[] dVarArr = this.b;
            if (e2 < dVarArr.length && (dVar = dVarArr[e2]) != null) {
                return dVar;
            }
        }
        return null;
    }

    public final d[] d() {
        return this.b;
    }

    public final int e(int i) {
        return i - this.a.h();
    }

    public final void f(int i, d dVar) {
        this.b[e(i)] = dVar;
    }

    public String toString() {
        Formatter formatter = new Formatter();
        int i = 0;
        for (d dVar : this.b) {
            if (dVar == null) {
                formatter.format("%3d:    |   %n", Integer.valueOf(i));
                i++;
            } else {
                formatter.format("%3d: %3d|%3d%n", Integer.valueOf(i), Integer.valueOf(dVar.c()), Integer.valueOf(dVar.e()));
                i++;
            }
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }
}
