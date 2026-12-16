package WV;

import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.CompletionHandlerException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.i, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1193i extends C0672Zx implements InterfaceC0786bh, InterfaceC0111Eh {
    public final InterfaceC2005uh c;

    public AbstractC1193i(InterfaceC2005uh interfaceC2005uh, boolean z) {
        super(z);
        y((InterfaceC0438Qx) interfaceC2005uh.i(C0412Px.a));
        this.c = interfaceC2005uh.k(this);
    }

    @Override // WV.C0672Zx
    public final void D(Object obj) {
        if (obj instanceof C0239Jf) {
            C0239Jf c0239Jf = (C0239Jf) obj;
            Throwable th = c0239Jf.a;
            c0239Jf.getClass();
            C0239Jf.b.get(c0239Jf);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I(int i, AbstractC1193i abstractC1193i, InterfaceC0172Gq interfaceC0172Gq) {
        int c = AbstractC2244yQ.c(i);
        MW mw = MW.a;
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c == 3) {
                        try {
                            InterfaceC2005uh interfaceC2005uh = this.c;
                            Object b = CU.b(interfaceC2005uh, null);
                            try {
                                AbstractC2058vW.a(interfaceC0172Gq);
                                Object e = interfaceC0172Gq.e(abstractC1193i, this);
                                if (e != EnumC0163Gh.a) {
                                    f(e);
                                    return;
                                }
                                return;
                            } finally {
                                CU.a(interfaceC2005uh, b);
                            }
                        } catch (Throwable th) {
                            return;
                        }
                    }
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC1253ix.a(((US) interfaceC0172Gq).h(this, abstractC1193i)).f(mw);
                return;
            }
            return;
        }
        try {
            AbstractC0724ak.a(AbstractC1253ix.a(((US) interfaceC0172Gq).h(this, abstractC1193i)), mw);
        } finally {
            f(new C2303zL(th));
        }
    }

    @Override // WV.InterfaceC0786bh
    public final InterfaceC2005uh d() {
        return this.c;
    }

    @Override // WV.InterfaceC0111Eh
    public final InterfaceC2005uh e() {
        return this.c;
    }

    @Override // WV.InterfaceC0786bh
    public final void f(Object obj) {
        Throwable a = AL.a(obj);
        if (a != null) {
            obj = new C0239Jf(a);
        }
        Object A = A(obj);
        if (A == AbstractC0738ay.b) {
            return;
        }
        l(A);
    }

    @Override // WV.C0672Zx
    public final String o() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // WV.C0672Zx
    public final void x(CompletionHandlerException completionHandlerException) {
        AbstractC0033Bh.a(this.c, completionHandlerException);
    }
}
