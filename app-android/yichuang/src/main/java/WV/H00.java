package WV;

import android.webkit.WebView;
import android.webkit.WebViewRenderProcessClient;
import java.util.concurrent.Executor;
import org.chromium.android_webview.AwRenderProcess;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class H00 extends AbstractC1348kP {
    public Executor a;
    public WebViewRenderProcessClient b;

    @Override // WV.AbstractC1348kP
    public final void b(WebView webView, AwRenderProcess awRenderProcess) {
        this.a.execute(new G00(this, webView, F00.a(awRenderProcess), 0));
    }

    @Override // WV.AbstractC1348kP
    public final void c(WebView webView, AwRenderProcess awRenderProcess) {
        this.a.execute(new G00(this, webView, F00.a(awRenderProcess), 1));
    }
}
