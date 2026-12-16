package WV;

import org.chromium.content.browser.androidoverlay.AndroidOverlayProviderImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Y1 implements Runnable {
    public final /* synthetic */ AndroidOverlayProviderImpl a;

    public Y1(AndroidOverlayProviderImpl androidOverlayProviderImpl) {
        this.a = androidOverlayProviderImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AndroidOverlayProviderImpl androidOverlayProviderImpl = this.a;
        androidOverlayProviderImpl.a--;
    }
}
