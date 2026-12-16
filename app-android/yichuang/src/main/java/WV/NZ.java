package WV;

import android.R;
import android.os.Trace;
import org.chromium.android_webview.common.AwResource;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class NZ implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1299je b;
    public final /* synthetic */ com.android.webview.chromium.N c;

    public NZ(com.android.webview.chromium.N n, int i, C1299je c1299je) {
        this.a = i;
        this.b = c1299je;
        this.c = n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        C1299je c1299je = this.b;
        this.c.getClass();
        AbstractC1410lN.a("WebViewChromiumAwInit.setUpResources");
        try {
            AbstractC0956eK.a(i);
            AwResource.b = c1299je.getResources();
            AwResource.a = R.array.config_keySystemUuidMapping;
            Trace.endSection();
        } catch (Throwable th) {
            try {
                Trace.endSection();
            } catch (Throwable unused) {
            }
            throw th;
        }
    }
}
