package q.b.d;

import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Entities;

/* compiled from: TextNode.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class q extends l {
    public q(String str) {
        this.d = str;
    }

    public static boolean s0(StringBuilder sb) {
        return sb.length() != 0 && sb.charAt(sb.length() - 1) == ' ';
    }

    @Override // q.b.d.m
    public String H() {
        return "#text";
    }

    @Override // q.b.d.m
    public void M(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
        boolean z;
        boolean z2;
        boolean n2 = outputSettings.n();
        Element element = this.a;
        Element element2 = element instanceof Element ? element : null;
        boolean z3 = true;
        boolean z4 = n2 && !Element.l1(element);
        boolean z5 = element2 != null && (element2.v1().e() || element2.v1().c());
        if (z4) {
            boolean z6 = (z5 && this.b == 0) || (this.a instanceof Document);
            boolean z7 = z5 && G() == null;
            Element G = G();
            Element R = R();
            boolean r0 = r0();
            if ((!(G instanceof Element) || !G.t1(outputSettings)) && ((!(G instanceof q) || !((q) G).r0()) && (!(R instanceof Element) || (!R.X0() && !R.E("br"))))) {
                z3 = false;
            }
            if (z3 && r0) {
                return;
            }
            if ((this.b == 0 && element2 != null && element2.v1().c() && !r0) || ((outputSettings.k() && i0().size() > 0 && !r0) || (this.b > 0 && m.F(R, "br")))) {
                C(appendable, i2, outputSettings);
            }
            z2 = z7;
            z = z6;
        } else {
            z = false;
            z2 = false;
        }
        Entities.e(appendable, m0(), outputSettings, false, z4, z, z2);
    }

    @Override // q.b.d.m
    public void N(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
    }

    @Override // q.b.d.m
    /* renamed from: p0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public q r() {
        return (q) super.r();
    }

    public String q0() {
        return m0();
    }

    public boolean r0() {
        return q.b.c.c.f(m0());
    }

    @Override // q.b.d.m
    public String toString() {
        return K();
    }
}
