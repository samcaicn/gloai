package f.m.c.p.r.g.e;

/* compiled from: AbstractExpandedDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class j {
    public final f.m.c.k.a a;
    public final r b;

    public j(f.m.c.k.a aVar) {
        this.a = aVar;
        this.b = new r(aVar);
    }

    public static j a(f.m.c.k.a aVar) {
        if (aVar.h(1)) {
            return new g(aVar);
        }
        if (!aVar.h(2)) {
            return new k(aVar);
        }
        int g = r.g(aVar, 1, 4);
        if (g == 4) {
            return new a(aVar);
        }
        if (g != 5) {
            int g2 = r.g(aVar, 1, 5);
            if (g2 == 12) {
                return new c(aVar);
            }
            if (g2 != 13) {
                switch (r.g(aVar, 1, 7)) {
                    case 56:
                        return new e(aVar, "310", "11");
                    case 57:
                        return new e(aVar, "320", "11");
                    case 58:
                        return new e(aVar, "310", "13");
                    case 59:
                        return new e(aVar, "320", "13");
                    case 60:
                        return new e(aVar, "310", "15");
                    case 61:
                        return new e(aVar, "320", "15");
                    case 62:
                        return new e(aVar, "310", "17");
                    case 63:
                        return new e(aVar, "320", "17");
                    default:
                        throw new IllegalStateException("unknown decoder: " + aVar);
                }
            }
            return new d(aVar);
        }
        return new b(aVar);
    }

    public final r b() {
        return this.b;
    }

    public final f.m.c.k.a c() {
        return this.a;
    }

    public abstract String d();
}
