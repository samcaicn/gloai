package WV;

import android.webkit.WebView;
import org.chromium.android_webview.AwContents;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class O9 extends AwContents.VisualStateCallback {
    public final /* synthetic */ String a;
    public final /* synthetic */ P9 b;

    public O9(P9 p9, String str) {
        this.a = str;
        this.b = p9;
    }

    @Override // org.chromium.android_webview.AwContents.VisualStateCallback
    public final void a(long j) {
        AbstractC1073g7 abstractC1073g7 = (AbstractC1073g7) this.b.c.get();
        if (abstractC1073g7 != null) {
            AbstractC1284jP abstractC1284jP = (AbstractC1284jP) abstractC1073g7;
            HS hs = abstractC1284jP.i;
            TraceEvent i = TraceEvent.i("WebView.APICallback.WebViewClient.onPageCommitVisible", null);
            try {
                boolean a = hs.a("VISUAL_STATE_CALLBACK");
                String str = this.a;
                WebView webView = abstractC1284jP.e;
                if (a) {
                    hs.a.onPageCommitVisible(webView, str);
                } else {
                    abstractC1284jP.h.onPageCommitVisible(webView, str);
                }
                AbstractC1009f8.a(7);
                if (i != null) {
                    i.close();
                }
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
}
