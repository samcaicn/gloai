package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CG implements Runnable {
    public final /* synthetic */ ET a;
    public final /* synthetic */ DG b;

    public CG(DG dg, ET et) {
        this.a = et;
        this.b = dg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            try {
                EG eg = this.b.c;
                if (eg != null) {
                    eg.d(this.a.h());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
