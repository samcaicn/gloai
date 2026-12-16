package WV;

import android.content.Context;
import org.chromium.content_public.browser.RenderFrameHost;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class O4 implements InterfaceC1765qw {
    public final RenderFrameHost a;

    public O4(RenderFrameHost renderFrameHost) {
        this.a = renderFrameHost;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // WV.InterfaceC1765qw
    public final InterfaceC1637ow a() {
        WebContents a;
        Context context = null;
        RenderFrameHost renderFrameHost = this.a;
        if (renderFrameHost != null && (a = AbstractC1742qZ.a(renderFrameHost)) != null) {
            int i = I00.b().a;
            if (i == 0) {
                i = J.N.IO(0, a);
            }
            if (i != 0) {
                WindowAndroid O = a.O();
                if (O != null) {
                    context = (Context) O.a().get();
                }
                if (context == null) {
                    context = AbstractC0721ah.a;
                }
                return new V4(context, a, new U4(O), this.a, a.b().h());
            }
        }
        return null;
    }
}
