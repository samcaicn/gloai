package f.m.c.p.r.g.e;

/* compiled from: AI01320xDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class b extends f {
    public b(f.m.c.k.a aVar) {
        super(aVar);
    }

    @Override // f.m.c.p.r.g.e.i
    public void h(StringBuilder sb, int i) {
        if (i < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }

    @Override // f.m.c.p.r.g.e.i
    public int i(int i) {
        return i < 10000 ? i : i - 10000;
    }
}
