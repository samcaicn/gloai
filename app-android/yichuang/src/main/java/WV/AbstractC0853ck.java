package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ck, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0853ck {
    public static final void a(C2320zc c2320zc, InterfaceC0786bh interfaceC0786bh, boolean z) {
        Object g;
        Object obj = C2320zc.g.get(c2320zc);
        Throwable e = c2320zc.e(obj);
        if (e != null) {
            g = new C2303zL(e);
        } else {
            g = c2320zc.g(obj);
        }
        if (z) {
            C0658Zj c0658Zj = (C0658Zj) interfaceC0786bh;
            US us = c0658Zj.e;
            InterfaceC2005uh interfaceC2005uh = us.b;
            Object b = CU.b(interfaceC2005uh, c0658Zj.g);
            if (b != CU.a) {
                AbstractC2133wh.b(us, interfaceC2005uh);
            }
            try {
                us.f(g);
                return;
            } finally {
                CU.a(interfaceC2005uh, b);
            }
        }
        interfaceC0786bh.f(g);
    }
}
