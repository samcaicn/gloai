package WV;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class G2 extends E2 {
    public final C2183xT b;
    public final /* synthetic */ int c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public G2(EK ek, C2183xT c2183xT) {
        this(3, c2183xT);
        this.c = 0;
        this.d = ek;
    }

    @Override // WV.I2
    public final void b(Status status) {
        this.b.c(new ApiException(status));
    }

    @Override // WV.I2
    public final void c(RuntimeException runtimeException) {
        this.b.c(runtimeException);
    }

    @Override // WV.I2
    public final void d(C0797bs c0797bs) {
        try {
            h(c0797bs);
        } catch (DeadObjectException e) {
            b(I2.a(e));
            throw e;
        } catch (RemoteException e2) {
            b(I2.a(e2));
        } catch (RuntimeException e3) {
            c(e3);
        }
    }

    @Override // WV.E2
    public final Feature[] f(C0797bs c0797bs) {
        switch (this.c) {
            case 0:
                ((EK) this.d).a.getClass();
                return null;
            default:
                return null;
        }
    }

    @Override // WV.E2
    public final boolean g(C0797bs c0797bs) {
        switch (this.c) {
            case 0:
                return true;
            default:
                if (((EK) c0797bs.f.get((C1895sz) this.d)) != null) {
                    return true;
                }
                return false;
        }
    }

    public final void h(C0797bs c0797bs) {
        switch (this.c) {
            case 0:
                GK gk = ((EK) this.d).a;
                gk.b.a.accept(c0797bs.b, this.b);
                C1895sz c1895sz = ((EK) this.d).a.a.c;
                if (c1895sz != null) {
                    c0797bs.f.put(c1895sz, (EK) this.d);
                    return;
                }
                return;
            default:
                EK ek = (EK) c0797bs.f.remove((C1895sz) this.d);
                C2183xT c2183xT = this.b;
                if (ek != null) {
                    ek.b.a.b.accept(c0797bs.b, c2183xT);
                    C2023uz c2023uz = ek.a.a;
                    c2023uz.b = null;
                    c2023uz.c = null;
                    return;
                }
                c2183xT.a.n(Boolean.FALSE);
                return;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public G2(C1895sz c1895sz, C2183xT c2183xT) {
        this(4, c2183xT);
        this.c = 1;
        this.d = c1895sz;
    }

    public G2(int i, C2183xT c2183xT) {
        super(i);
        this.b = c2183xT;
    }

    @Override // WV.I2
    public final void e(C0006Ag c0006Ag, boolean z) {
    }
}
