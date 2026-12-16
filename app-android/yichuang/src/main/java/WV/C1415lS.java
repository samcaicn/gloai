package WV;

import java.lang.reflect.InvocationHandler;
import org.chromium.base.TraceEvent;
import org.chromium.support_lib_boundary.ServiceWorkerClientBoundaryInterface;
import org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.lS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1415lS implements ServiceWorkerControllerBoundaryInterface {
    public C0752b9 a;

    @Override // org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface
    public final InvocationHandler getServiceWorkerWebSettings() {
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.GET_SERVICE_WORKER_WEB_SETTINGS", null);
        try {
            GS.a(5);
            C0157Gb c = AbstractC0183Hb.c(new C1479mS(this.a.d));
            if (i != null) {
                i.close();
            }
            return c;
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

    /* JADX WARN: Type inference failed for: r1v1, types: [WV.kS, java.lang.Object] */
    @Override // org.chromium.support_lib_boundary.ServiceWorkerControllerBoundaryInterface
    public final void setServiceWorkerClient(InvocationHandler invocationHandler) {
        Y8 y8 = null;
        TraceEvent i = TraceEvent.i("WebView.APICall.AndroidX.SET_SERVICE_WORKER_CLIENT", null);
        try {
            GS.a(27);
            C0752b9 c0752b9 = this.a;
            if (invocationHandler != null) {
                ServiceWorkerClientBoundaryInterface serviceWorkerClientBoundaryInterface = (ServiceWorkerClientBoundaryInterface) AbstractC0183Hb.a(ServiceWorkerClientBoundaryInterface.class, invocationHandler);
                ?? obj = new Object();
                obj.a = serviceWorkerClientBoundaryInterface;
                y8 = obj;
            }
            synchronized (c0752b9.f) {
                c0752b9.a = y8;
            }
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
