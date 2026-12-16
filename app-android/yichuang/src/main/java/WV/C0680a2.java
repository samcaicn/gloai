package WV;

import org.chromium.content.browser.androidoverlay.AndroidOverlayProviderImpl;
import org.chromium.mojo.system.impl.CoreImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.a2, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0680a2 extends AbstractC1509mw {
    @Override // WV.AbstractC1509mw
    public final AbstractC1573nw c(CoreImpl coreImpl, InterfaceC1637ow interfaceC1637ow) {
        return new AbstractC1573nw(coreImpl, (AndroidOverlayProviderImpl) interfaceC1637ow);
    }

    @Override // WV.AbstractC1509mw
    public final String d() {
        return "media.mojom.AndroidOverlayProvider";
    }
}
