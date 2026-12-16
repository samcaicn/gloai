package WV;

import org.chromium.content.browser.accessibility.WebContentsAccessibilityImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class J5 implements Runnable {
    public final /* synthetic */ L5 a;

    public J5(L5 l5) {
        this.a = l5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int IJ;
        WebContentsAccessibilityImpl webContentsAccessibilityImpl = this.a.c.a.k;
        if (webContentsAccessibilityImpl.m() && (IJ = J.N.IJ(6, webContentsAccessibilityImpl.f)) != 0) {
            webContentsAccessibilityImpl.t(IJ);
            webContentsAccessibilityImpl.y(webContentsAccessibilityImpl.p);
        }
    }
}
