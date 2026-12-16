package WV;

import com.android.webview.chromium.C2345b;
import com.android.webview.chromium.C2350g;
import com.android.webview.chromium.WebViewChromiumFactoryProvider;
import org.chromium.android_webview.AwBrowserContext;
import org.chromium.android_webview.AwProxyController;
import org.chromium.android_webview.AwTracingController;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PZ {
    public final AwBrowserContext a;
    public final C2345b b;
    public final C2350g c;
    public final C0752b9 d;
    public final AwTracingController e;
    public final AwProxyController f;
    public final SO g = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, WV.SO] */
    /* JADX WARN: Type inference failed for: r2v3, types: [org.chromium.android_webview.AwQuotaManagerBridge, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, org.chromium.android_webview.AwTracingController] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, org.chromium.android_webview.AwProxyController] */
    public PZ(WebViewChromiumFactoryProvider webViewChromiumFactoryProvider) {
        if (AwBrowserContext.k == null) {
            AwBrowserContext.k = (AwBrowserContext) J.N.O(4);
        }
        AwBrowserContext awBrowserContext = AwBrowserContext.k;
        this.a = awBrowserContext;
        this.b = new C2345b(webViewChromiumFactoryProvider, awBrowserContext.b());
        if (awBrowserContext.d == null) {
            long JJ = J.N.JJ(0, awBrowserContext.e);
            ?? obj = new Object();
            obj.a = JJ;
            J.N.VJO(15, JJ, obj);
            awBrowserContext.d = obj;
        }
        this.c = new C2350g(webViewChromiumFactoryProvider, awBrowserContext.d);
        ?? obj2 = new Object();
        obj2.b = J.N.JO(1, obj2);
        this.e = obj2;
        if (awBrowserContext.c == null) {
            awBrowserContext.c = new C0752b9(AbstractC0721ah.a, awBrowserContext);
        }
        this.d = awBrowserContext.c;
        this.f = new Object();
    }
}
