package WV;

import android.os.SystemClock;
import com.google.android.play.core.integrity.StandardIntegrityException;
import org.chromium.android_webview.AwBrowserContext;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.qC, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1719qC implements HG, EG {
    public final C1354kV a;
    public final C1354kV b;
    public final C1331k8 c;

    public C1719qC(C1354kV c1354kV, C1331k8 c1331k8) {
        this.a = c1354kV;
        C1354kV c1354kV2 = new C1354kV("Android.WebView.MediaIntegrity.TokenProviderCreationTime");
        c1354kV2.b = SystemClock.uptimeMillis();
        this.b = c1354kV2;
        this.c = c1331k8;
    }

    @Override // WV.HG
    public final void b(Object obj) {
        C0770bR c0770bR = (C0770bR) obj;
        AbstractC1663pK.h(0, 18, "Android.WebView.MediaIntegrity.GetTokenProviderStatus");
        this.a.close();
        this.b.close();
        C1331k8 c1331k8 = this.c;
        if (c0770bR == null) {
            c1331k8.getClass();
            c1331k8.d.a(Integer.valueOf(C1523n8.b(1)));
            return;
        }
        C1655pC c1655pC = new C1655pC(c0770bR);
        c1331k8.getClass();
        int i = C1523n8.f + 1;
        C1523n8.f = i;
        AbstractC1663pK.e(i, "Android.WebView.MediaIntegrity.TokenProviderCreatedCumulativeV2");
        C0942e6 c0942e6 = c1331k8.a;
        AwBrowserContext awBrowserContext = c1331k8.b;
        AbstractC1962u00.a.b(new C1459m8(c1655pC, c0942e6, awBrowserContext), c1331k8.c);
        c1331k8.d.a(null);
        awBrowserContext.a.put(c0942e6, c1655pC);
    }

    @Override // WV.EG
    public final void d(Exception exc) {
        boolean z = exc instanceof StandardIntegrityException;
        C1331k8 c1331k8 = this.c;
        if (z) {
            StandardIntegrityException standardIntegrityException = (StandardIntegrityException) exc;
            AbstractC1663pK.h(AbstractC1782rC.a(standardIntegrityException.a.a), 18, "Android.WebView.MediaIntegrity.GetTokenProviderStatus");
            int b = AbstractC1782rC.b(standardIntegrityException.a.a);
            c1331k8.getClass();
            c1331k8.d.a(Integer.valueOf(C1523n8.b(b)));
            return;
        }
        AbstractC1663pK.h(1, 18, "Android.WebView.MediaIntegrity.GetTokenProviderStatus");
        int b2 = AbstractC1782rC.b(1);
        c1331k8.getClass();
        c1331k8.d.a(Integer.valueOf(C1523n8.b(b2)));
    }
}
