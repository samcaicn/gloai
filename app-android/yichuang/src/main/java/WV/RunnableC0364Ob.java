package WV;

import org.chromium.base.task.PostTask;
import org.chromium.content.browser.BrowserStartupControllerImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ob, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC0364Ob implements Runnable {
    public final /* synthetic */ BrowserStartupControllerImpl a;

    public RunnableC0364Ob(BrowserStartupControllerImpl browserStartupControllerImpl) {
        this.a = browserStartupControllerImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0338Nb c0338Nb = new C0338Nb(this);
        BrowserStartupControllerImpl browserStartupControllerImpl = this.a;
        if (browserStartupControllerImpl.e) {
            PostTask.c(7, new RunnableC0390Pb(browserStartupControllerImpl, c0338Nb));
        } else {
            browserStartupControllerImpl.a.add(c0338Nb);
        }
    }
}
