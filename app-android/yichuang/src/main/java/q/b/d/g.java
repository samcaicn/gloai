package q.b.d;

import javax.annotation.Nullable;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

/* compiled from: Comment.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class g extends l {
    public g(String str) {
        this.d = str;
    }

    public static boolean t0(String str) {
        return str.length() > 1 && (str.startsWith("!") || str.startsWith("?"));
    }

    @Override // q.b.d.m
    public String H() {
        return "#comment";
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r5.k() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001c, code lost:
    
        if (r0.v1().c() != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
    
        C(r3, r4, r5);
     */
    @Override // q.b.d.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void M(java.lang.Appendable r3, int r4, org.jsoup.nodes.Document.OutputSettings r5) {
        /*
            r2 = this;
            boolean r0 = r5.n()
            if (r0 == 0) goto L27
            boolean r0 = r2.D()
            if (r0 == 0) goto L1e
            q.b.d.m r0 = r2.a
            boolean r1 = r0 instanceof org.jsoup.nodes.Element
            if (r1 == 0) goto L1e
            org.jsoup.nodes.Element r0 = (org.jsoup.nodes.Element) r0
            q.b.e.f r0 = r0.v1()
            boolean r0 = r0.c()
            if (r0 != 0) goto L24
        L1e:
            boolean r0 = r5.k()
            if (r0 == 0) goto L27
        L24:
            r2.C(r3, r4, r5)
        L27:
            java.lang.String r4 = "<!--"
            java.lang.Appendable r3 = r3.append(r4)
            java.lang.String r4 = r2.r0()
            java.lang.Appendable r3 = r3.append(r4)
            java.lang.String r4 = "-->"
            r3.append(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: q.b.d.g.M(java.lang.Appendable, int, org.jsoup.nodes.Document$OutputSettings):void");
    }

    @Override // q.b.d.m
    public void N(Appendable appendable, int i2, Document.OutputSettings outputSettings) {
    }

    @Nullable
    public r p0() {
        String r0 = r0();
        String substring = r0.substring(1, r0.length() - 1);
        if (t0(substring)) {
            return null;
        }
        q.b.e.e c = q.b.e.e.c();
        c.k(q.b.e.d.d);
        Document i2 = c.i("<" + substring + ">", k());
        if (i2.I1().C0().size() <= 0) {
            return null;
        }
        Element A0 = i2.I1().A0(0);
        r rVar = new r(n.b(i2).j().d(A0.w1()), r0.startsWith("!"));
        rVar.j().f(A0.j());
        return rVar;
    }

    @Override // q.b.d.m
    /* renamed from: q0, reason: merged with bridge method [inline-methods] */
    public g clone() {
        return (g) super.clone();
    }

    public String r0() {
        return m0();
    }

    public boolean s0() {
        return t0(r0());
    }

    @Override // q.b.d.m
    public String toString() {
        return K();
    }
}
