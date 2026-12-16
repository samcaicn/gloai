package WV;

import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.b2, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0745b2 extends AbstractC1925tR {
    public static final C0008Ai[] e;
    public static final C0008Ai f;
    public C0022Aw b;
    public U1 c;
    public X1 d;

    static {
        C0008Ai[] c0008AiArr = {new C0008Ai(32, 0)};
        e = c0008AiArr;
        f = c0008AiArr[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [WV.tR, WV.b2] */
    public static C0745b2 d(NC nc) {
        U1 u1;
        C0294Li b = AbstractC2283z1.b(nc);
        try {
            b.c(e);
            ?? abstractC1925tR = new AbstractC1925tR(32);
            abstractC1925tR.b = b.m(8);
            ZC l = b.r(12).l();
            if (!l.d()) {
                u1 = 0;
            } else {
                int l2 = b.l(12 + 4);
                KL kl = new KL(l);
                CoreImpl B = l.B();
                AbstractC1445lw abstractC1445lw = new AbstractC1445lw(B, new C1648p5(B, kl));
                C1304jj c1304jj = new C1304jj();
                c1304jj.a.add(abstractC1445lw);
                kl.a.e = c1304jj;
                kl.a();
                abstractC1445lw.b().c = l2;
                u1 = abstractC1445lw;
            }
            abstractC1925tR.c = u1;
            abstractC1925tR.d = X1.d(b.p(24, false));
            return abstractC1925tR;
        } finally {
            b.a();
        }
    }

    @Override // WV.AbstractC1925tR
    public final void a(C0167Gl c0167Gl) {
        C0167Gl r = c0167Gl.r(f);
        r.h(this.b, 8);
        r.g(this.c, 12, W1.a);
        r.i(this.d, 24, false);
    }
}
