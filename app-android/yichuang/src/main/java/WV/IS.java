package WV;

import java.util.Arrays;
import java.util.List;
import org.chromium.android_webview.AwCookieManager;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class IS implements WebViewCookieManagerBoundaryInterface {
    public final AwCookieManager a;

    public IS(AwCookieManager awCookieManager) {
        this.a = awCookieManager;
    }

    @Override // org.chromium.support_lib_boundary.WebViewCookieManagerBoundaryInterface
    public final List getCookieInfo(String str) {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.COOKIE_MANAGER_GET_COOKIE_INFO", null);
        try {
            GS.a(63);
            AwCookieManager awCookieManager = this.a;
            List asList = Arrays.asList((String[]) J.N.OJOO(1, awCookieManager.a, awCookieManager, str));
            if (i != null) {
                i.close();
            }
            return asList;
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
