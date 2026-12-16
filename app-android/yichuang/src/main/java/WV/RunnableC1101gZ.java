package WV;

import org.chromium.content.browser.accessibility.WebContentsAccessibilityImpl;
import org.chromium.ui.accessibility.AccessibilityState;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC1101gZ implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebContentsAccessibilityImpl b;

    public /* synthetic */ RunnableC1101gZ(WebContentsAccessibilityImpl webContentsAccessibilityImpl, int i) {
        this.a = i;
        this.b = webContentsAccessibilityImpl;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebContentsAccessibilityImpl webContentsAccessibilityImpl = this.b;
        switch (this.a) {
            case 0:
                InterfaceC1025fO interfaceC1025fO = WebContentsAccessibilityImpl.L;
                webContentsAccessibilityImpl.w();
                return;
            case 1:
                InterfaceC1025fO interfaceC1025fO2 = WebContentsAccessibilityImpl.L;
                webContentsAccessibilityImpl.getClass();
                webContentsAccessibilityImpl.D.c = AccessibilityState.d();
                return;
            default:
                AbstractC0721ah.a.unregisterReceiver(webContentsAccessibilityImpl.F);
                return;
        }
    }
}
