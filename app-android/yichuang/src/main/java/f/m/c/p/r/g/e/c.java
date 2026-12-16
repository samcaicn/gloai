package f.m.c.p.r.g.e;

import com.google.zxing.NotFoundException;

/* compiled from: AI01392xDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class c extends h {
    public c(f.m.c.k.a aVar) {
        super(aVar);
    }

    @Override // f.m.c.p.r.g.e.j
    public String d() {
        if (c().l() >= 48) {
            StringBuilder sb = new StringBuilder();
            f(sb, 8);
            int f2 = b().f(48, 2);
            sb.append("(392");
            sb.append(f2);
            sb.append(')');
            sb.append(b().c(50, null).b());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
