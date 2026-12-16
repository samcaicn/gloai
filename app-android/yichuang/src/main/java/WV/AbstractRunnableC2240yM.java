package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractRunnableC2240yM implements Runnable {
    public final C2183xT a;

    public AbstractRunnableC2240yM() {
        this.a = null;
    }

    public void a(Exception exc) {
        C2183xT c2183xT = this.a;
        if (c2183xT != null) {
            c2183xT.c(exc);
        }
    }

    public abstract void b();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            b();
        } catch (Exception e) {
            a(e);
        }
    }

    public AbstractRunnableC2240yM(C2183xT c2183xT) {
        this.a = c2183xT;
    }
}
