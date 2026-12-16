package WV;

import java.util.ArrayList;
import org.chromium.content.browser.webcontents.WebContentsImpl;
import org.chromium.content_public.browser.WebContents;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.zI, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2300zI implements InterfaceC1803rX {
    public final ArrayList a = new ArrayList();

    public static C2300zI a(WebContents webContents) {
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
                InterfaceC1803rX b = c1867sX.b(C2300zI.class);
                if (b == null) {
                    C2300zI c2300zI = new C2300zI();
                    c1867sX.a();
                    c1867sX.a.put(C2300zI.class, c2300zI);
                    b = c1867sX.b(C2300zI.class);
                }
                interfaceC1803rX = (InterfaceC1803rX) C2300zI.class.cast(b);
            }
        }
        return (C2300zI) interfaceC1803rX;
    }

    public final void b() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((InterfaceC2108wI) obj).e();
        }
    }
}
