package WV;

import java.util.concurrent.CancellationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ak, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0724ak {
    public static final VS a = new VS("UNDEFINED");
    public static final VS b = new VS("REUSABLE_CLAIMED");

    public static final void a(InterfaceC0786bh interfaceC0786bh, Object obj) {
        Object c0239Jf;
        if (interfaceC0786bh instanceof C0658Zj) {
            C0658Zj c0658Zj = (C0658Zj) interfaceC0786bh;
            Throwable a2 = AL.a(obj);
            if (a2 == null) {
                c0239Jf = obj;
            } else {
                c0239Jf = new C0239Jf(a2);
            }
            AbstractC2197xh abstractC2197xh = c0658Zj.d;
            US us = c0658Zj.e;
            us.getClass();
            boolean e = abstractC2197xh.e();
            InterfaceC2005uh interfaceC2005uh = us.b;
            if (e) {
                c0658Zj.f = c0239Jf;
                c0658Zj.c = 1;
                c0658Zj.d.c(interfaceC2005uh, c0658Zj);
                return;
            }
            AbstractC0297Ll a3 = DU.a();
            if (a3.b >= 4294967296L) {
                c0658Zj.f = c0239Jf;
                c0658Zj.c = 1;
                R3 r3 = a3.d;
                if (r3 == null) {
                    r3 = new R3();
                    a3.d = r3;
                }
                r3.addLast(c0658Zj);
                return;
            }
            a3.s(true);
            try {
                InterfaceC0438Qx interfaceC0438Qx = (InterfaceC0438Qx) interfaceC2005uh.i(C0412Px.a);
                if (interfaceC0438Qx != null && !interfaceC0438Qx.a()) {
                    CancellationException s = ((C0672Zx) interfaceC0438Qx).s();
                    c0658Zj.a(c0239Jf, s);
                    c0658Zj.f(new C2303zL(s));
                } else {
                    Object b2 = CU.b(interfaceC2005uh, c0658Zj.g);
                    if (b2 != CU.a) {
                        AbstractC2133wh.b(us, interfaceC2005uh);
                    }
                    try {
                        us.f(obj);
                    } finally {
                        CU.a(interfaceC2005uh, b2);
                    }
                }
                do {
                } while (a3.t());
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        interfaceC0786bh.f(obj);
    }
}
