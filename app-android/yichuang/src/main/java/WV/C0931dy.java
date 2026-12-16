package WV;

import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.EventForwarder;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dy, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0931dy implements InterfaceC1764qv, InterfaceC1803rX {
    public final EventForwarder a;
    public boolean b = true;

    public C0931dy(WebContents webContents) {
        this.a = webContents.I();
        ImeAdapterImpl.a(webContents).i.add(this);
    }

    @Override // WV.InterfaceC1764qv
    public final void c(boolean z, boolean z2) {
        this.b = !z;
    }
}
