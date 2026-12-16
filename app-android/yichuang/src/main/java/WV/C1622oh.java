package WV;

import java.util.concurrent.CancellationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1622oh extends AbstractC2214xy implements InterfaceC1886sq {
    public final /* synthetic */ C1553nc b;
    public final /* synthetic */ C1176hj c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1622oh(C1553nc c1553nc, C1176hj c1176hj) {
        super(1);
        this.b = c1553nc;
        this.c = c1176hj;
    }

    @Override // WV.InterfaceC1886sq
    public final Object g(Object obj) {
        C0358Nv c0358Nv;
        InterfaceC0332Mv interfaceC0332Mv;
        Throwable th = (Throwable) obj;
        C1553nc c1553nc = this.b;
        if (th != null) {
            if (th instanceof CancellationException) {
                c1553nc.d = true;
                C1681pc c1681pc = c1553nc.b;
                if (c1681pc != null && c1681pc.b.cancel(true)) {
                    c1553nc.a = null;
                    c1553nc.b = null;
                    c1553nc.c = null;
                }
            } else {
                c1553nc.d = true;
                C1681pc c1681pc2 = c1553nc.b;
                if (c1681pc2 != null && c1681pc2.b.h(th)) {
                    c1553nc.a = null;
                    c1553nc.b = null;
                    c1553nc.c = null;
                }
            }
        } else {
            Object v = this.c.v();
            if (!(v instanceof InterfaceC0332Mv)) {
                if (!(v instanceof C0239Jf)) {
                    if (v instanceof C0358Nv) {
                        c0358Nv = (C0358Nv) v;
                    } else {
                        c0358Nv = null;
                    }
                    if (c0358Nv != null && (interfaceC0332Mv = c0358Nv.a) != null) {
                        v = interfaceC0332Mv;
                    }
                    c1553nc.d = true;
                    C1681pc c1681pc3 = c1553nc.b;
                    if (c1681pc3 != null) {
                        C1617oc c1617oc = c1681pc3.b;
                        c1617oc.getClass();
                        if (v == null) {
                            v = C.f;
                        }
                        if (C.e.b(c1617oc, null, v)) {
                            C.c(c1617oc);
                            c1553nc.a = null;
                            c1553nc.b = null;
                            c1553nc.c = null;
                        }
                    }
                } else {
                    throw ((C0239Jf) v).a;
                }
            } else {
                throw new IllegalStateException("This job has not completed yet");
            }
        }
        return MW.a;
    }
}
