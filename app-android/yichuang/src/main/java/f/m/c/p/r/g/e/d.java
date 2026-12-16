package f.m.c.p.r.g.e;

import com.google.zxing.NotFoundException;

/* compiled from: AI01393xDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d extends h {
    public d(f.m.c.k.a aVar) {
        super(aVar);
    }

    @Override // f.m.c.p.r.g.e.j
    public String d() {
        if (c().l() >= 48) {
            StringBuilder sb = new StringBuilder();
            f(sb, 8);
            int f2 = b().f(48, 2);
            sb.append("(393");
            sb.append(f2);
            sb.append(')');
            int f3 = b().f(50, 10);
            if (f3 / 100 == 0) {
                sb.append('0');
            }
            if (f3 / 10 == 0) {
                sb.append('0');
            }
            sb.append(f3);
            sb.append(b().c(60, null).b());
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
