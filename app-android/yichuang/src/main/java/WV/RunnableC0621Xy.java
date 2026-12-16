package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Xy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0621Xy implements Runnable {
    public Runnable a;
    public final /* synthetic */ C0647Yy b;

    public RunnableC0621Xy(C0647Yy c0647Yy, Runnable runnable) {
        this.b = c0647Yy;
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0647Yy c0647Yy;
        int i = 0;
        do {
            try {
                this.a.run();
            } catch (Throwable th) {
                AbstractC0033Bh.a(C2265yl.a, th);
            }
            c0647Yy = this.b;
            Runnable m = c0647Yy.m();
            if (m == null) {
                return;
            }
            this.a = m;
            i++;
        } while (i < 16);
        PW.b.c(c0647Yy, this);
    }
}
