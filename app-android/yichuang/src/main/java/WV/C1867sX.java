package WV;

import java.util.HashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sX, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1867sX {
    public HashMap a;

    public final void a() {
        if (this.a != null) {
        } else {
            throw new IllegalStateException("Operation is not allowed after destroy().");
        }
    }

    public final InterfaceC1803rX b(Class cls) {
        a();
        return (InterfaceC1803rX) cls.cast(this.a.get(cls));
    }
}
