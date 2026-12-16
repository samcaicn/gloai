package WV;

import org.chromium.content.browser.BrowserStartupControllerImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Pb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0390Pb implements Runnable {
    public final /* synthetic */ C0338Nb a;
    public final /* synthetic */ BrowserStartupControllerImpl b;

    public RunnableC0390Pb(BrowserStartupControllerImpl browserStartupControllerImpl, C0338Nb c0338Nb) {
        this.a = c0338Nb;
        this.b = browserStartupControllerImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z = this.b.f;
        C0338Nb c0338Nb = this.a;
        if (z) {
            c0338Nb.a();
        }
    }
}
