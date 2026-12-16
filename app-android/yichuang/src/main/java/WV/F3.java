package WV;

import android.os.Handler;
import org.chromium.content.browser.AppWebMessagePort;
import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class F3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ AppWebMessagePort b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ F3(AppWebMessagePort appWebMessagePort, Object obj, Object obj2, int i) {
        this.a = i;
        this.b = appWebMessagePort;
        this.c = obj;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                long j = this.b.a;
                if (j != 0) {
                    J.N.VJOO(18, j, (MessagePayload) this.c, (MessagePort[]) this.d);
                    return;
                }
                return;
            default:
                AppWebMessagePort appWebMessagePort = this.b;
                if (appWebMessagePort.a != 0) {
                    appWebMessagePort.b = new H3((InterfaceC0756bD) this.c, (Handler) this.d);
                    J.N.VJZ(11, appWebMessagePort.a, true);
                    return;
                }
                return;
        }
    }
}
