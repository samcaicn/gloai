package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class FG implements Runnable {
    public final /* synthetic */ ET a;
    public final /* synthetic */ GG b;

    public FG(GG gg, ET et) {
        this.a = et;
        this.b = gg;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            try {
                HG hg = this.b.c;
                if (hg != null) {
                    hg.b(this.a.i());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
