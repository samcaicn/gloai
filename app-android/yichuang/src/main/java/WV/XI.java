package WV;

import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.ServiceWorkerController;
import android.webkit.WebStorage;
import com.android.webview.chromium.C2344a;
import com.android.webview.chromium.C2345b;
import com.android.webview.chromium.C2350g;
import com.android.webview.chromium.WebViewChromiumFactoryProvider;
import java.util.concurrent.Executor;
import org.chromium.android_webview.AwBrowserContext;
import org.chromium.android_webview.AwPrefetchParameters;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class XI {
    public final AwBrowserContext a;
    public final String b;
    public final CookieManager c;
    public final WebStorage d;
    public final GeolocationPermissions e;
    public final ServiceWorkerController f;

    /* JADX WARN: Type inference failed for: r2v5, types: [org.chromium.android_webview.AwQuotaManagerBridge, java.lang.Object] */
    public XI(AwBrowserContext awBrowserContext) {
        WebViewChromiumFactoryProvider e = WebViewChromiumFactoryProvider.e();
        this.a = awBrowserContext;
        this.b = awBrowserContext.f;
        if (awBrowserContext.h) {
            this.c = e.getCookieManager();
            this.d = e.getWebStorage();
            this.e = e.getGeolocationPermissions();
            this.f = e.getServiceWorkerController();
            return;
        }
        this.c = new C2344a(awBrowserContext.g);
        if (awBrowserContext.d == null) {
            long JJ = J.N.JJ(0, awBrowserContext.e);
            ?? obj = new Object();
            obj.a = JJ;
            J.N.VJO(15, JJ, obj);
            awBrowserContext.d = obj;
        }
        this.d = new C2350g(e, awBrowserContext.d);
        this.e = new C2345b(e, awBrowserContext.b());
        if (awBrowserContext.c == null) {
            awBrowserContext.c = new C0752b9(AbstractC0721ah.a, awBrowserContext);
        }
        this.f = new EO(awBrowserContext.c);
    }

    public final void a(String str, JI ji, Executor executor, C0835cS c0835cS) {
        AwPrefetchParameters awPrefetchParameters = null;
        TraceEvent i = TraceEvent.i("WebView.Profile.Prefetch.PRE_START", null);
        try {
            if (str != null) {
                if (ji != null) {
                    awPrefetchParameters = ji.a();
                }
                this.a.e(str, awPrefetchParameters, new WI(c0835cS), executor);
                if (i != null) {
                    i.close();
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("URL cannot be null for prefetch.");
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
