package WV;

import org.chromium.content.browser.AppWebMessagePort;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class G3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AppWebMessagePort b;

    public /* synthetic */ G3(AppWebMessagePort appWebMessagePort, int i) {
        this.a = i;
        this.b = appWebMessagePort;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                AppWebMessagePort appWebMessagePort = this.b;
                if (appWebMessagePort.a != 0) {
                    appWebMessagePort.c = true;
                    J.N.VJ(43, appWebMessagePort.a);
                    return;
                }
                return;
            default:
                long j = this.b.a;
                if (j != 0) {
                    J.N.VJ(43, j);
                    return;
                }
                return;
        }
    }
}
