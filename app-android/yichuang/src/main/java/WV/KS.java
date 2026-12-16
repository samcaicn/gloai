package WV;

import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.android_webview.AwRenderProcess;
import org.chromium.support_lib_boundary.WebViewRendererClientBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class KS extends AbstractC1348kP {
    public WebViewRendererClientBoundaryInterface a;
    public String[] b;

    @Override // WV.AbstractC1348kP
    public final InvocationHandler a() {
        return Proxy.getInvocationHandler(this.a);
    }

    @Override // WV.AbstractC1348kP
    public final void b(WebView webView, AwRenderProcess awRenderProcess) {
        if (!AbstractC0183Hb.b("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", this.b)) {
            return;
        }
        this.a.onRendererResponsive(webView, AbstractC0183Hb.c(new JS(awRenderProcess)));
    }

    @Override // WV.AbstractC1348kP
    public final void c(WebView webView, AwRenderProcess awRenderProcess) {
        if (!AbstractC0183Hb.b("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", this.b)) {
            return;
        }
        this.a.onRendererUnresponsive(webView, AbstractC0183Hb.c(new JS(awRenderProcess)));
    }
}
