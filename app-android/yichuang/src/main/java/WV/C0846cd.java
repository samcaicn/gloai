package WV;

import java.util.concurrent.CancellationException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0846cd extends AbstractC0464Rx implements InterfaceC0782bd {
    public final C0672Zx e;

    public C0846cd(C0672Zx c0672Zx) {
        this.e = c0672Zx;
    }

    @Override // WV.InterfaceC0782bd
    public final boolean c(Throwable th) {
        C0672Zx k = k();
        if (!(th instanceof CancellationException)) {
            if (k.m(th) && k.t()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // WV.InterfaceC0230Iw
    public final void d(Throwable th) {
        this.e.m(k());
    }
}
