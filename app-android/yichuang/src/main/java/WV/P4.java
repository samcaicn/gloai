package WV;

import java.util.function.Consumer;
import org.chromium.components.webauthn.WebauthnBrowserBridge;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class P4 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        C0013An c0013An = (C0013An) obj;
        WebauthnBrowserBridge webauthnBrowserBridge = c0013An.k;
        if (webauthnBrowserBridge == null) {
            return;
        }
        long j = webauthnBrowserBridge.a;
        if (j != 0) {
            J.N.VJ(42, j);
            webauthnBrowserBridge.a = 0L;
        }
        c0013An.k = null;
    }
}
