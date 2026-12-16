package WV;

import com.google.android.gms.tasks.RuntimeExecutionException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gh, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1109gh implements Runnable {
    public final /* synthetic */ ET a;
    public final /* synthetic */ C1174hh b;

    public RunnableC1109gh(C1174hh c1174hh, ET et) {
        this.a = et;
        this.b = c1174hh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1174hh c1174hh = this.b;
        try {
            ET et = (ET) c1174hh.a.a(this.a);
            if (et == null) {
                c1174hh.d(new NullPointerException("Continuation returned null"));
                return;
            }
            AT at = CT.b;
            et.e(at, c1174hh);
            et.c(at, c1174hh);
            et.b.a(new C2106wG(at, c1174hh));
            et.g();
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                c1174hh.b.k((Exception) e.getCause());
            } else {
                c1174hh.b.k(e);
            }
        } catch (Exception e2) {
            c1174hh.b.k(e2);
        }
    }
}
