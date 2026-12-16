package WV;

import android.os.DeadObjectException;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class F2 extends I2 {
    public final C2322ze b;

    public F2(C2322ze c2322ze) {
        super(2);
        this.b = c2322ze;
    }

    @Override // WV.I2
    public final void b(Status status) {
        try {
            C2322ze c2322ze = this.b;
            status.getClass();
            c2322ze.d(status);
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // WV.I2
    public final void c(RuntimeException runtimeException) {
        try {
            this.b.d(new Status(10, AbstractC1960u.b(runtimeException.getClass().getSimpleName(), ": ", runtimeException.getLocalizedMessage()), null, null));
        } catch (IllegalStateException e) {
            Log.w("ApiCallRunner", "Exception reporting failure", e);
        }
    }

    @Override // WV.I2
    public final void d(C0797bs c0797bs) {
        try {
            C2322ze c2322ze = this.b;
            try {
                try {
                    c2322ze.e(c0797bs.b);
                } catch (DeadObjectException e) {
                    c2322ze.d(new Status(8, e.getLocalizedMessage(), null, null));
                    throw e;
                }
            } catch (RemoteException e2) {
                c2322ze.d(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            c(e3);
        }
    }

    @Override // WV.I2
    public final void e(C0006Ag c0006Ag, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = c0006Ag.a;
        C2322ze c2322ze = this.b;
        map.put(c2322ze, valueOf);
        c2322ze.a(new C2260yg(c0006Ag, c2322ze));
    }
}
