package WV;

import android.os.Trace;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewDelegate;
import org.chromium.base.TraceEvent;
import org.chromium.components.embedder_support.util.WebResourceResponseInfo;
import org.chromium.support_lib_boundary.WebViewClientBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.jP, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1284jP extends AbstractC1073g7 {
    public final WebView e;
    public final WebViewDelegate f;
    public final C1299je g;
    public WebViewClient h = C1221iP.g;
    public final HS i;
    public AbstractC1348kP j;

    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object, WV.HS] */
    public AbstractC1284jP(WebView webView, WebViewDelegate webViewDelegate, C1299je c1299je) {
        if (webView != null) {
            if (webViewDelegate != null) {
                if (c1299je != null) {
                    this.e = webView;
                    this.f = webViewDelegate;
                    this.g = c1299je;
                    ?? obj = new Object();
                    obj.b = HS.c;
                    this.i = obj;
                    return;
                }
                throw new IllegalArgumentException("context can't be null.");
            }
            throw new IllegalArgumentException("delegate can't be null.");
        }
        throw new IllegalArgumentException("webView can't be null.");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031 A[Catch: all -> 0x0019, TRY_ENTER, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x000b, B:5:0x0012, B:8:0x0027, B:11:0x0031, B:17:0x0045, B:18:0x001b), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x000b, B:5:0x0012, B:8:0x0027, B:11:0x0031, B:17:0x0045, B:18:0x001b), top: B:2:0x000b }] */
    @Override // WV.AbstractC1073g7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(WV.C0943e7 r6, WV.C0879d7 r7) {
        /*
            r5 = this;
            WV.HS r0 = r5.i
            r1 = 0
            java.lang.String r2 = "WebViewContentsClientAdapter.onReceivedError"
            org.chromium.base.TraceEvent r1 = org.chromium.base.TraceEvent.i(r2, r1)
            r2 = 10
            WV.AbstractC1009f8.a(r2)     // Catch: java.lang.Throwable -> L19
            java.lang.String r2 = r7.b     // Catch: java.lang.Throwable -> L19
            if (r2 == 0) goto L1b
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L19
            if (r2 == 0) goto L27
            goto L1b
        L19:
            r5 = move-exception
            goto L5a
        L1b:
            android.webkit.WebViewDelegate r2 = r5.f     // Catch: java.lang.Throwable -> L19
            WV.je r3 = r5.g     // Catch: java.lang.Throwable -> L19
            int r4 = r7.a     // Catch: java.lang.Throwable -> L19
            java.lang.String r2 = r2.getErrorString(r3, r4)     // Catch: java.lang.Throwable -> L19
            r7.b = r2     // Catch: java.lang.Throwable -> L19
        L27:
            java.lang.String r2 = "RECEIVE_WEB_RESOURCE_ERROR"
            boolean r2 = r0.a(r2)     // Catch: java.lang.Throwable -> L19
            android.webkit.WebView r3 = r5.e
            if (r2 == 0) goto L45
            WV.wZ r5 = new WV.wZ     // Catch: java.lang.Throwable -> L19
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L19
            WV.wS r6 = new WV.wS     // Catch: java.lang.Throwable -> L19
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L19
            WV.Gb r6 = WV.AbstractC0183Hb.c(r6)     // Catch: java.lang.Throwable -> L19
            org.chromium.support_lib_boundary.WebViewClientBoundaryInterface r7 = r0.a     // Catch: java.lang.Throwable -> L19
            r7.onReceivedError(r3, r5, r6)     // Catch: java.lang.Throwable -> L19
            goto L54
        L45:
            android.webkit.WebViewClient r5 = r5.h     // Catch: java.lang.Throwable -> L19
            WV.wZ r0 = new WV.wZ     // Catch: java.lang.Throwable -> L19
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L19
            WV.vZ r6 = new WV.vZ     // Catch: java.lang.Throwable -> L19
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L19
            r5.onReceivedError(r3, r0, r6)     // Catch: java.lang.Throwable -> L19
        L54:
            if (r1 == 0) goto L59
            r1.close()
        L59:
            return
        L5a:
            if (r1 == 0) goto L5f
            r1.close()     // Catch: java.lang.Throwable -> L5f
        L5f:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC1284jP.e(WV.e7, WV.d7):void");
    }

    @Override // WV.AbstractC1073g7
    public final void f(C0943e7 c0943e7, WebResourceResponseInfo webResourceResponseInfo) {
        HS hs = this.i;
        TraceEvent i = TraceEvent.i("WebViewContentsClientAdapter.onReceivedHttpError", null);
        try {
            AbstractC1009f8.a(12);
            boolean a = hs.a("RECEIVE_HTTP_ERROR");
            WebView webView = this.e;
            if (a) {
                hs.a.onReceivedHttpError(webView, new C2125wZ(c0943e7), new WebResourceResponse(true, webResourceResponseInfo.a, webResourceResponseInfo.b, webResourceResponseInfo.d, webResourceResponseInfo.e, webResourceResponseInfo.f, webResourceResponseInfo.c));
            } else {
                this.h.onReceivedHttpError(webView, new C2125wZ(c0943e7), new WebResourceResponse(true, webResourceResponseInfo.a, webResourceResponseInfo.b, webResourceResponseInfo.d, webResourceResponseInfo.e, webResourceResponseInfo.f, webResourceResponseInfo.c));
            }
            if (i != null) {
                i.close();
            }
        } finally {
        }
    }

    public final void i(WebViewClient webViewClient) {
        boolean z;
        WebViewClientBoundaryInterface webViewClientBoundaryInterface;
        String[] supportedFeatures;
        this.h = webViewClient;
        HS hs = this.i;
        hs.getClass();
        AbstractC1410lN.a("SupportLibWebViewContentsClientAdapter.setWebViewClient");
        boolean z2 = false;
        try {
            try {
                z = Class.forName("androidx.webkit.WebViewClientCompat", false, webViewClient.getClass().getClassLoader()).isInstance(webViewClient);
            } catch (ClassNotFoundException unused) {
                z = false;
            }
            if (!z) {
                webViewClientBoundaryInterface = null;
            } else {
                webViewClientBoundaryInterface = (WebViewClientBoundaryInterface) AbstractC0183Hb.a(WebViewClientBoundaryInterface.class, AbstractC0183Hb.c(webViewClient));
            }
            hs.a = webViewClientBoundaryInterface;
            if (webViewClientBoundaryInterface == null) {
                supportedFeatures = HS.c;
            } else {
                supportedFeatures = webViewClientBoundaryInterface.getSupportedFeatures();
            }
            hs.b = supportedFeatures;
            if (webViewClient != null) {
                if (hs.a != null) {
                    z2 = true;
                }
                AbstractC1663pK.c("Android.WebView.SupportLibrary.ClientIsCompat", z2);
            }
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused2) {
            }
            throw th;
        }
    }
}
