package WV;

import android.webkit.ServiceWorkerClient;
import android.webkit.ServiceWorkerController;
import android.webkit.ServiceWorkerWebSettings;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class EO extends ServiceWorkerController {
    public final C0752b9 a;

    public EO(C0752b9 c0752b9) {
        this.a = c0752b9;
    }

    @Override // android.webkit.ServiceWorkerController
    public final ServiceWorkerWebSettings getServiceWorkerWebSettings() {
        return new FO(this.a.d);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, WV.DO] */
    @Override // android.webkit.ServiceWorkerController
    public final void setServiceWorkerClient(ServiceWorkerClient serviceWorkerClient) {
        Y8 y8;
        if (serviceWorkerClient != null) {
            ?? obj = new Object();
            obj.a = serviceWorkerClient;
            y8 = obj;
        } else {
            y8 = null;
        }
        C0752b9 c0752b9 = this.a;
        synchronized (c0752b9.f) {
            c0752b9.a = y8;
        }
    }
}
