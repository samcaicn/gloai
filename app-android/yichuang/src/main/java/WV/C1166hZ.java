package WV;

import android.view.accessibility.AccessibilityEvent;
import org.chromium.content.browser.accessibility.WebContentsAccessibilityImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.hZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1166hZ {
    public final /* synthetic */ WebContentsAccessibilityImpl a;

    public boolean a(int i, int i2) {
        InterfaceC1025fO interfaceC1025fO = WebContentsAccessibilityImpl.L;
        WebContentsAccessibilityImpl webContentsAccessibilityImpl = this.a;
        AccessibilityEvent i3 = webContentsAccessibilityImpl.i(i, i2);
        if (i3 == null) {
            return false;
        }
        webContentsAccessibilityImpl.x(i3);
        if (i2 == 128) {
            AccessibilityEvent i4 = webContentsAccessibilityImpl.i(webContentsAccessibilityImpl.i, 256);
            if (i4 != null) {
                webContentsAccessibilityImpl.x(i4);
                webContentsAccessibilityImpl.i = i;
                return true;
            }
            if (i != -1 && webContentsAccessibilityImpl.i != i) {
                webContentsAccessibilityImpl.i = i;
                return true;
            }
            return true;
        }
        return true;
    }
}
