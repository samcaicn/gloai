package WV;

import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwContentsBackgroundThreadClient;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class S6 extends AwContentsBackgroundThreadClient {
    public final /* synthetic */ AwContents a;

    public S6(AwContents awContents) {
        this.a = awContents;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0040  */
    @Override // org.chromium.android_webview.AwContentsBackgroundThreadClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(WV.C0943e7 r11, WV.C2189xZ r12) {
        /*
            r10 = this;
            java.lang.String r0 = r11.a
            org.chromium.android_webview.AwContents r10 = r10.a
            WV.g7 r1 = r10.n
            r12.b = r1
            WV.gj r1 = r10.Y
            java.lang.String r2 = r1.a
            boolean r0 = r2.equals(r0)
            r2 = 0
            if (r0 != 0) goto L15
        L13:
            r0 = r2
            goto L3a
        L15:
            org.chromium.components.embedder_support.util.WebResourceResponseInfo r0 = new org.chromium.components.embedder_support.util.WebResourceResponseInfo     // Catch: java.io.IOException -> L33
            java.lang.String r3 = "image/png"
            WV.g7 r1 = r1.b     // Catch: java.io.IOException -> L33
            java.io.PipedInputStream r4 = new java.io.PipedInputStream     // Catch: java.io.IOException -> L33
            r4.<init>()     // Catch: java.io.IOException -> L33
            java.io.PipedOutputStream r5 = new java.io.PipedOutputStream     // Catch: java.io.IOException -> L33
            r5.<init>(r4)     // Catch: java.io.IOException -> L33
            WV.fj r6 = new WV.fj     // Catch: java.io.IOException -> L33
            r7 = 0
            r6.<init>(r1, r5, r7)     // Catch: java.io.IOException -> L33
            r1 = 7
            org.chromium.base.task.PostTask.d(r1, r6)     // Catch: java.io.IOException -> L33
            r0.<init>(r3, r2, r4)     // Catch: java.io.IOException -> L33
            goto L3a
        L33:
            r0 = move-exception
            java.lang.String r1 = "DefaultVideoPosterRequestHandler"
            android.util.Log.e(r1, r2, r0)
            goto L13
        L3a:
            if (r0 == 0) goto L40
            r12.a(r11, r0)
            return
        L40:
            WV.g7 r10 = r10.n
            WV.k00 r10 = (WV.C1323k00) r10
            r10.getClass()
            java.lang.String r0 = "WebView.APICallback.WebViewClient.shouldInterceptRequest"
            org.chromium.base.TraceEvent r1 = org.chromium.base.TraceEvent.i(r0, r2)
            r0 = 9
            WV.AbstractC1009f8.a(r0)     // Catch: java.lang.Throwable -> L8e
            android.webkit.WebViewClient r0 = r10.h     // Catch: java.lang.Throwable -> L8e
            android.webkit.WebView r10 = r10.e     // Catch: java.lang.Throwable -> L8e
            WV.wZ r3 = new WV.wZ     // Catch: java.lang.Throwable -> L8e
            r3.<init>(r11)     // Catch: java.lang.Throwable -> L8e
            android.webkit.WebResourceResponse r10 = r0.shouldInterceptRequest(r10, r3)     // Catch: java.lang.Throwable -> L8e
            if (r10 != 0) goto L67
            if (r1 == 0) goto L8a
            r1.close()
            goto L8a
        L67:
            org.chromium.components.embedder_support.util.WebResourceResponseInfo r3 = new org.chromium.components.embedder_support.util.WebResourceResponseInfo     // Catch: java.lang.Throwable -> L8e
            java.lang.String r4 = r10.getMimeType()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r5 = r10.getEncoding()     // Catch: java.lang.Throwable -> L8e
            java.io.InputStream r6 = r10.getData()     // Catch: java.lang.Throwable -> L8e
            int r7 = r10.getStatusCode()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r8 = r10.getReasonPhrase()     // Catch: java.lang.Throwable -> L8e
            java.util.Map r9 = r10.getResponseHeaders()     // Catch: java.lang.Throwable -> L8e
            r3.<init>(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L8e
            if (r1 == 0) goto L89
            r1.close()
        L89:
            r2 = r3
        L8a:
            r12.a(r11, r2)
            return
        L8e:
            r0 = move-exception
            r10 = r0
            if (r1 == 0) goto L95
            r1.close()     // Catch: java.lang.Throwable -> L95
        L95:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.S6.a(WV.e7, WV.xZ):void");
    }
}
