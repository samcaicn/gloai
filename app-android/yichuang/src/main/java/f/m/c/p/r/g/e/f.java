package f.m.c.p.r.g.e;

import com.google.zxing.NotFoundException;

/* compiled from: AI013x0xDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class f extends i {
    public f(f.m.c.k.a aVar) {
        super(aVar);
    }

    @Override // f.m.c.p.r.g.e.j
    public String d() {
        if (c().l() == 60) {
            StringBuilder sb = new StringBuilder();
            f(sb, 5);
            j(sb, 45, 15);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }
}
