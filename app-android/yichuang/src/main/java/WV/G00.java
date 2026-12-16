package WV;

import android.webkit.WebView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class G00 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ H00 b;
    public final /* synthetic */ WebView c;
    public final /* synthetic */ F00 d;

    public /* synthetic */ G00(H00 h00, WebView webView, F00 f00, int i) {
        this.a = i;
        this.b = h00;
        this.c = webView;
        this.d = f00;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.b.onRenderProcessResponsive(this.c, this.d);
                return;
            default:
                this.b.b.onRenderProcessUnresponsive(this.c, this.d);
                return;
        }
    }
}
