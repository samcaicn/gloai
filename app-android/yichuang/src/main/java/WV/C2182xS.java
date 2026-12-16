package WV;

import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.WebResourceRequestBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2182xS implements WebResourceRequestBoundaryInterface {
    public final C0943e7 a;

    public C2182xS(C0943e7 c0943e7) {
        this.a = c0943e7;
    }

    @Override // org.chromium.support_lib_boundary.WebResourceRequestBoundaryInterface
    public final boolean isRedirect() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEB_RESOURCE_REQUEST_IS_REDIRECT", null);
        try {
            GS.a(38);
            boolean z = this.a.d;
            if (i != null) {
                i.close();
            }
            return z;
        } catch (Throwable th) {
            if (i != null) {
                try {
                    i.close();
                } catch (Throwable unused) {
                }
            }
            throw th;
        }
    }
}
