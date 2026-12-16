package WV;

import org.chromium.content.browser.ContentUiEventHandler;
import org.chromium.content.browser.GestureListenerManagerImpl;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EY implements InterfaceC1803rX {
    public final WebContentsImpl a;
    public Boolean b;
    public Boolean c;

    public EY(WebContents webContents) {
        this.a = (WebContentsImpl) webContents;
    }

    public static EY a(WebContents webContents) {
        C1550nZ a;
        C1867sX c1867sX;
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
                InterfaceC1803rX b = c1867sX.b(EY.class);
                if (b == null) {
                    EY ey = new EY(webContentsImpl);
                    c1867sX.a();
                    c1867sX.a.put(EY.class, ey);
                    b = c1867sX.b(EY.class);
                }
                interfaceC1803rX = (InterfaceC1803rX) EY.class.cast(b);
            }
        }
        return (EY) interfaceC1803rX;
    }

    public final void b(DY dy) {
        C1550nZ a;
        C1867sX c1867sX;
        WebContentsImpl webContentsImpl = this.a;
        GestureListenerManagerImpl.c(webContentsImpl).g = dy;
        InterfaceC1803rX interfaceC1803rX = null;
        if (webContentsImpl.k) {
            H6 h6 = webContentsImpl.i;
            if (h6 == null || (a = h6.a()) == null) {
                c1867sX = null;
            } else {
                c1867sX = a.a;
            }
            if (c1867sX != null) {
                InterfaceC1803rX b = c1867sX.b(ContentUiEventHandler.class);
                if (b == null) {
                    ContentUiEventHandler contentUiEventHandler = new ContentUiEventHandler(webContentsImpl);
                    c1867sX.a();
                    c1867sX.a.put(ContentUiEventHandler.class, contentUiEventHandler);
                    b = c1867sX.b(ContentUiEventHandler.class);
                }
                interfaceC1803rX = (InterfaceC1803rX) ContentUiEventHandler.class.cast(b);
            }
        }
        ((ContentUiEventHandler) interfaceC1803rX).b = dy;
    }
}
