package WV;

import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class GF extends AbstractC1925tR {
    public static final C0008Ai[] c;
    public static final C0008Ai d;
    public C0951eF b;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(16, 0)};
        c = c0008AiArr;
        d = c0008AiArr[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.GF] */
    public static GF d(NC nc) {
        C0951eF c0951eF;
        C0294Li b = AbstractC2283z1.b(nc);
        try {
            b.c(c);
            ?? abstractC1925tR = new AbstractC1925tR(16);
            ZC l = b.r(8).l();
            if (!l.d()) {
                c0951eF = 0;
            } else {
                int l2 = b.l(8 + 4);
                KL kl = new KL(l);
                CoreImpl B = l.B();
                AbstractC1445lw abstractC1445lw = new AbstractC1445lw(B, new C1648p5(B, kl));
                C1304jj c1304jj = new C1304jj();
                c1304jj.a.add(abstractC1445lw);
                kl.a.e = c1304jj;
                kl.a();
                abstractC1445lw.b().c = l2;
                c0951eF = abstractC1445lw;
            }
            abstractC1925tR.b = c0951eF;
            return abstractC1925tR;
        } finally {
            b.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        c0167Gl.r(d).g(this.b, 8, AbstractC1081gF.a);
    }
}
