package WV;

import org.chromium.android_webview.AwBrowserContext;
import org.chromium.base.TraceEvent;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.f6, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC1007f6 {
    public static AwBrowserContext a(String str, boolean z) {
        TraceEvent i = TraceEvent.i("WebView.ProfileStore.GET_NAMED_CONTEXT", null);
        try {
            AwBrowserContext awBrowserContext = (AwBrowserContext) J.N.OOZ(0, str, z);
            if (i != null) {
                i.close();
            }
            return awBrowserContext;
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
