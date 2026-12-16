package WV;

import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwRenderProcess;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class E6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AwContents b;
    public final /* synthetic */ AwRenderProcess c;

    public /* synthetic */ E6(AwContents awContents, AwRenderProcess awRenderProcess, int i) {
        this.a = i;
        this.b = awContents;
        this.c = awRenderProcess;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AbstractC1284jP abstractC1284jP = (AbstractC1284jP) this.b.n;
                AbstractC1348kP abstractC1348kP = abstractC1284jP.j;
                if (abstractC1348kP != null) {
                    abstractC1348kP.b(abstractC1284jP.e, this.c);
                    return;
                }
                return;
            default:
                AbstractC1284jP abstractC1284jP2 = (AbstractC1284jP) this.b.n;
                AbstractC1348kP abstractC1348kP2 = abstractC1284jP2.j;
                if (abstractC1348kP2 != null) {
                    abstractC1348kP2.c(abstractC1284jP2.e, this.c);
                    return;
                }
                return;
        }
    }
}
