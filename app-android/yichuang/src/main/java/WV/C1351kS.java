package WV;

import android.webkit.WebResourceResponse;
import org.chromium.base.TraceEvent;
import org.chromium.components.embedder_support.util.WebResourceResponseInfo;
import org.chromium.support_lib_boundary.ServiceWorkerClientBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1351kS extends Y8 {
    public ServiceWorkerClientBoundaryInterface a;

    @Override // WV.Y8
    public final WebResourceResponseInfo a(C0943e7 c0943e7) {
        ServiceWorkerClientBoundaryInterface serviceWorkerClientBoundaryInterface = this.a;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.SERVICE_WORKER_CLIENT_SHOULD_INTERCEPT_REQUEST", null);
        try {
            GS.a(77);
            if (!AbstractC0183Hb.b("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", serviceWorkerClientBoundaryInterface.getSupportedFeatures())) {
                if (i != null) {
                    i.close();
                    return null;
                }
            } else {
                WebResourceResponse shouldInterceptRequest = serviceWorkerClientBoundaryInterface.shouldInterceptRequest(new C2125wZ(c0943e7));
                if (shouldInterceptRequest == null) {
                    if (i != null) {
                        i.close();
                    }
                } else {
                    WebResourceResponseInfo webResourceResponseInfo = new WebResourceResponseInfo(shouldInterceptRequest.getMimeType(), shouldInterceptRequest.getEncoding(), shouldInterceptRequest.getData(), shouldInterceptRequest.getStatusCode(), shouldInterceptRequest.getReasonPhrase(), shouldInterceptRequest.getResponseHeaders());
                    if (i != null) {
                        i.close();
                    }
                    return webResourceResponseInfo;
                }
            }
            return null;
        } finally {
        }
    }
}
