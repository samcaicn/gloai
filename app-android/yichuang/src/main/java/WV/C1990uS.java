package WV;

import org.chromium.content_public.browser.MessagePayload;
import org.chromium.content_public.browser.MessagePort;
import org.chromium.support_lib_boundary.WebMessageCallbackBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.uS, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1990uS implements InterfaceC0756bD {
    public final /* synthetic */ C1798rS a;
    public final /* synthetic */ C2054vS b;

    public C1990uS(C2054vS c2054vS, C1798rS c1798rS) {
        this.a = c1798rS;
        this.b = c2054vS;
    }

    @Override // WV.InterfaceC0756bD
    public final void a(MessagePayload messagePayload, MessagePort[] messagePortArr) {
        C1735qS c1735qS = new C1735qS(messagePayload, messagePortArr);
        WebMessageCallbackBoundaryInterface webMessageCallbackBoundaryInterface = this.a.a;
        if (AbstractC0183Hb.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", webMessageCallbackBoundaryInterface.getSupportedFeatures())) {
            webMessageCallbackBoundaryInterface.onMessage(AbstractC0183Hb.c(this.b), AbstractC0183Hb.c(c1735qS));
        }
    }
}
