package WV;

import org.chromium.android_webview.AwContentsBackgroundThreadClient;
import org.chromium.components.embedder_support.util.WebResourceResponseInfo;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class Z8 extends AwContentsBackgroundThreadClient {
    public final /* synthetic */ C0752b9 a;

    public Z8(C0752b9 c0752b9) {
        this.a = c0752b9;
    }

    @Override // org.chromium.android_webview.AwContentsBackgroundThreadClient
    public final void a(C0943e7 c0943e7, C2189xZ c2189xZ) {
        WebResourceResponseInfo webResourceResponseInfo;
        synchronized (this.a.f) {
            try {
                Y8 y8 = this.a.a;
                if (y8 != null) {
                    webResourceResponseInfo = y8.a(c0943e7);
                } else {
                    webResourceResponseInfo = null;
                }
                c2189xZ.a(c0943e7, webResourceResponseInfo);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
