package WV;

import android.content.Intent;
import android.util.Log;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.android_webview.AwBrowserProcess;
import org.chromium.base.task.PostTask;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.q8, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1715q8 implements J1 {
    public final AtomicReference a = new AtomicReference();
    public final boolean b;

    public C1715q8(boolean z) {
        this.b = z;
    }

    @Override // WV.J1
    public final int a(final byte[] bArr) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(1);
        final ServiceConnectionC1651p8 serviceConnectionC1651p8 = (ServiceConnectionC1651p8) this.a.getAndSet(null);
        if (serviceConnectionC1651p8 == null) {
            serviceConnectionC1651p8 = new ServiceConnectionC1651p8(linkedBlockingQueue);
            Intent intent = new Intent();
            intent.setClassName(AwBrowserProcess.b(), "org.chromium.android_webview.services.MetricsUploadService");
            if (!BO.a(AbstractC0721ah.a, intent, serviceConnectionC1651p8)) {
                Log.w("cr_AwMetricsLogUploader", "Failed to bind to MetricsUploadService");
                return 503;
            }
        }
        if (!this.b) {
            PostTask.c(1, new Runnable() { // from class: WV.o8
                @Override // java.lang.Runnable
                public final void run() {
                    ServiceConnectionC1651p8.this.a(bArr);
                }
            });
            return 200;
        }
        return serviceConnectionC1651p8.a(bArr);
    }
}
