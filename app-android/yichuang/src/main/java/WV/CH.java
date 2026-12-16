package WV;

import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CH implements AH {
    public final /* synthetic */ C2322ze a;
    public final /* synthetic */ C2183xT b;

    public CH(C2322ze c2322ze, C2183xT c2183xT, DH dh) {
        this.a = c2322ze;
        this.b = c2183xT;
    }

    @Override // WV.AH
    public final void a(Status status) {
        boolean S = status.S();
        C2183xT c2183xT = this.b;
        if (S) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            C2322ze c2322ze = this.a;
            try {
                if (!c2322ze.b.await(0L, timeUnit)) {
                    c2322ze.b(Status.g);
                }
            } catch (InterruptedException unused) {
                c2322ze.b(Status.f);
            }
            c2322ze.c();
            synchronized (c2322ze.a) {
                c2322ze.c();
            }
            if (c2322ze.d.getAndSet(null) == null) {
                c2183xT.b(null);
                return;
            }
            throw new ClassCastException();
        }
        c2183xT.a(M2.a(status));
    }
}
