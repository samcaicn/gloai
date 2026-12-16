package WV;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Zj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0658Zj extends AbstractC0789bk implements InterfaceC0189Hh, InterfaceC0786bh {
    public static final /* synthetic */ AtomicReferenceFieldUpdater h = AtomicReferenceFieldUpdater.newUpdater(C0658Zj.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final AbstractC2197xh d;
    public final US e;
    public Object f;
    public final Object g;

    public C0658Zj(AbstractC2197xh abstractC2197xh, US us) {
        super(-1);
        this.d = abstractC2197xh;
        this.e = us;
        this.f = AbstractC0724ak.a;
        this.g = us.b.b(0, BU.c);
    }

    @Override // WV.AbstractC0789bk
    public final void a(Object obj, CancellationException cancellationException) {
        if (!(obj instanceof AbstractC0265Kf)) {
            return;
        }
        ((AbstractC0265Kf) obj).getClass();
        throw null;
    }

    @Override // WV.InterfaceC0189Hh
    public final InterfaceC0189Hh c() {
        US us = this.e;
        if (us != null) {
            return us;
        }
        return null;
    }

    @Override // WV.InterfaceC0786bh
    public final InterfaceC2005uh d() {
        return this.e.b;
    }

    @Override // WV.InterfaceC0786bh
    public final void f(Object obj) {
        Object c0239Jf;
        US us = this.e;
        InterfaceC2005uh interfaceC2005uh = us.b;
        Throwable a = AL.a(obj);
        if (a == null) {
            c0239Jf = obj;
        } else {
            c0239Jf = new C0239Jf(a);
        }
        AbstractC2197xh abstractC2197xh = this.d;
        if (abstractC2197xh.e()) {
            this.f = c0239Jf;
            this.c = 0;
            abstractC2197xh.c(interfaceC2005uh, this);
            return;
        }
        AbstractC0297Ll a2 = DU.a();
        if (a2.b >= 4294967296L) {
            this.f = c0239Jf;
            this.c = 0;
            R3 r3 = a2.d;
            if (r3 == null) {
                r3 = new R3();
                a2.d = r3;
            }
            r3.addLast(this);
            return;
        }
        a2.s(true);
        try {
            InterfaceC2005uh interfaceC2005uh2 = us.b;
            Object b = CU.b(interfaceC2005uh2, this.g);
            try {
                us.f(obj);
                do {
                } while (a2.t());
            } finally {
                CU.a(interfaceC2005uh2, b);
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    @Override // WV.AbstractC0789bk
    public final Object i() {
        Object obj = this.f;
        this.f = AbstractC0724ak.a;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + AbstractC0242Ji.b(this.e) + ']';
    }

    @Override // WV.AbstractC0789bk
    public final InterfaceC0786bh b() {
        return this;
    }
}
