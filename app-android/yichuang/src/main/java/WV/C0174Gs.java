package WV;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Gs, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0174Gs extends AbstractC2197xh implements InterfaceC1240ij {
    public final Handler b;
    public final boolean c;
    public final C0174Gs d;

    public C0174Gs(Handler handler, boolean z) {
        C0174Gs c0174Gs;
        this.b = handler;
        this.c = z;
        if (z) {
            c0174Gs = this;
        } else {
            c0174Gs = new C0174Gs(handler, true);
        }
        this.d = c0174Gs;
    }

    @Override // WV.AbstractC2197xh
    public final void c(InterfaceC2005uh interfaceC2005uh, Runnable runnable) {
        if (!this.b.post(runnable)) {
            CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
            InterfaceC0438Qx interfaceC0438Qx = (InterfaceC0438Qx) interfaceC2005uh.i(C0412Px.a);
            if (interfaceC0438Qx != null) {
                ((C0672Zx) interfaceC0438Qx).m(cancellationException);
            }
            AbstractC0918dk.b.c(interfaceC2005uh, runnable);
        }
    }

    @Override // WV.AbstractC2197xh
    public final boolean e() {
        if (this.c && AbstractC1190hx.a(Looper.myLooper(), this.b.getLooper())) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0174Gs) {
            C0174Gs c0174Gs = (C0174Gs) obj;
            if (c0174Gs.b == this.b && c0174Gs.c == this.c) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int identityHashCode = System.identityHashCode(this.b);
        if (this.c) {
            i = 1231;
        } else {
            i = 1237;
        }
        return i ^ identityHashCode;
    }

    @Override // WV.AbstractC2197xh
    public final String toString() {
        C0174Gs c0174Gs;
        String str;
        C0449Ri c0449Ri = AbstractC0918dk.a;
        C0174Gs c0174Gs2 = AbstractC0689aB.a;
        if (this == c0174Gs2) {
            str = "Dispatchers.Main";
        } else {
            try {
                c0174Gs = c0174Gs2.d;
            } catch (UnsupportedOperationException unused) {
                c0174Gs = null;
            }
            if (this == c0174Gs) {
                str = "Dispatchers.Main.immediate";
            } else {
                str = null;
            }
        }
        if (str == null) {
            String handler = this.b.toString();
            if (this.c) {
                return AbstractC1960u.a(handler, ".immediate");
            }
            return handler;
        }
        return str;
    }
}
