package WV;

import org.chromium.android_webview.AwRenderProcess;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JS extends AbstractC2021ux implements WebViewRendererBoundaryInterface {
    public final AwRenderProcess a;

    public JS(AwRenderProcess awRenderProcess) {
        this.a = awRenderProcess;
    }

    @Override // WV.AbstractC2021ux
    public final AbstractC2099w9 a() {
        return this.a;
    }

    @Override // org.chromium.support_lib_boundary.WebViewRendererBoundaryInterface
    public final boolean terminate() {
        boolean ZJO;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.WEBVIEW_RENDERER_TERMINATE", null);
        try {
            GS.a(51);
            AwRenderProcess awRenderProcess = this.a;
            long j = awRenderProcess.b;
            if (j == 0) {
                ZJO = false;
            } else {
                ZJO = J.N.ZJO(5, j, awRenderProcess);
            }
            if (i != null) {
                i.close();
            }
            return ZJO;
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
