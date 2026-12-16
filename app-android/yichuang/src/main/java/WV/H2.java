package WV;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class H2 extends E2 {
    public final C1927tT b;
    public final C2183xT c;
    public final L2 d;

    public H2(int i, C1927tT c1927tT, C2183xT c2183xT, L2 l2) {
        super(i);
        this.c = c2183xT;
        this.b = c1927tT;
        this.d = l2;
        if (i == 2 && c1927tT.a) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // WV.I2
    public final void b(Status status) {
        this.d.getClass();
        this.c.c(M2.a(status));
    }

    @Override // WV.I2
    public final void c(RuntimeException runtimeException) {
        this.c.c(runtimeException);
    }

    @Override // WV.I2
    public final void d(C0797bs c0797bs) {
        try {
            C1927tT c1927tT = this.b;
            ((SK) ((C1927tT) c1927tT.d).d).accept(c0797bs.b, this.c);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            b(I2.a(e2));
        } catch (RuntimeException e3) {
            c(e3);
        }
    }

    @Override // WV.I2
    public final void e(C0006Ag c0006Ag, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = c0006Ag.b;
        C2183xT c2183xT = this.c;
        map.put(c2183xT, valueOf);
        C2324zg c2324zg = new C2324zg(c0006Ag, c2183xT);
        ET et = c2183xT.a;
        et.getClass();
        et.a(CT.a, c2324zg);
    }

    @Override // WV.E2
    public final Feature[] f(C0797bs c0797bs) {
        return this.b.b;
    }

    @Override // WV.E2
    public final boolean g(C0797bs c0797bs) {
        return this.b.a;
    }
}
