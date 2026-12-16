package WV;

import com.google.android.gms.tasks.RuntimeExecutionException;
import java.util.concurrent.CancellationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class IG implements Runnable {
    public final /* synthetic */ ET a;
    public final /* synthetic */ JG b;

    public IG(JG jg, ET et) {
        this.a = et;
        this.b = jg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JG jg = this.b;
        try {
            ET a = jg.b.a(this.a.i());
            AT at = CT.b;
            a.e(at, jg);
            a.c(at, jg);
            a.b.a(new C2106wG(at, jg));
            a.g();
        } catch (RuntimeExecutionException e) {
            if (e.getCause() instanceof Exception) {
                jg.d((Exception) e.getCause());
            } else {
                jg.d(e);
            }
        } catch (CancellationException unused) {
            jg.c();
        } catch (Exception e2) {
            jg.d(e2);
        }
    }
}
