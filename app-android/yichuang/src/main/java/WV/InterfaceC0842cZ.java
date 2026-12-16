package WV;

import org.chromium.content.browser.accessibility.WebContentsAccessibilityImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public interface InterfaceC0842cZ {
    static WebContentsAccessibilityImpl b(WebContents webContents) {
        C1550nZ a;
        C1867sX c1867sX;
        InterfaceC1025fO interfaceC1025fO = WebContentsAccessibilityImpl.L;
        WebContentsImpl webContentsImpl = (WebContentsImpl) webContents;
        InterfaceC1803rX interfaceC1803rX = null;
        if (webContentsImpl.k) {
            H6 h6 = webContentsImpl.i;
            if (h6 == null || (a = h6.a()) == null) {
                c1867sX = null;
            } else {
                c1867sX = a.a;
            }
            if (c1867sX != null) {
                InterfaceC1803rX b = c1867sX.b(WebContentsAccessibilityImpl.class);
                if (b == null) {
                    WebContentsAccessibilityImpl webContentsAccessibilityImpl = new WebContentsAccessibilityImpl(new C0971eZ(webContentsImpl));
                    c1867sX.a();
                    c1867sX.a.put(WebContentsAccessibilityImpl.class, webContentsAccessibilityImpl);
                    b = c1867sX.b(WebContentsAccessibilityImpl.class);
                }
                interfaceC1803rX = (InterfaceC1803rX) WebContentsAccessibilityImpl.class.cast(b);
            }
        }
        return (WebContentsAccessibilityImpl) interfaceC1803rX;
    }
}
