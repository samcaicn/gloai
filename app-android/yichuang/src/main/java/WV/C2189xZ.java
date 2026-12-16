package WV;

import org.chromium.android_webview.AwWebResourceInterceptResponse;
import org.chromium.components.embedder_support.util.WebResourceResponseInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xZ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2189xZ {
    public final int a;
    public AbstractC1073g7 b;

    public C2189xZ(int i) {
        this.a = i;
    }

    public final void a(C0943e7 c0943e7, WebResourceResponseInfo webResourceResponseInfo) {
        AbstractC1073g7 abstractC1073g7 = this.b;
        if (abstractC1073g7 != null) {
            if (webResourceResponseInfo == null) {
                String str = c0943e7.a;
                HandlerC1777r7 handlerC1777r7 = abstractC1073g7.a.d;
                handlerC1777r7.sendMessage(handlerC1777r7.obtainMessage(1, str));
            }
            if (webResourceResponseInfo != null && webResourceResponseInfo.c == null) {
                C2097w7 c2097w7 = this.b.a;
                C0879d7 c0879d7 = new C0879d7();
                c2097w7.getClass();
                C1905t7 c1905t7 = new C1905t7(c0943e7, c0879d7);
                HandlerC1777r7 handlerC1777r72 = c2097w7.d;
                handlerC1777r72.sendMessage(handlerC1777r72.obtainMessage(5, c1905t7));
            }
        }
        if (J.N.ZIO(0, this.a, new AwWebResourceInterceptResponse(webResourceResponseInfo, false))) {
        } else {
            throw new IllegalStateException("Request has already been responded to.");
        }
    }
}
