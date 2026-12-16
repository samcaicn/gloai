package WV;

import org.chromium.android_webview.AwContents;
import org.chromium.android_webview.AwSettings;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class O6 implements InterfaceC0982ek {
    public final /* synthetic */ AwContents a;

    public O6(AwContents awContents) {
        this.a = awContents;
    }

    @Override // WV.InterfaceC0982ek
    public final void f(float f) {
        J.N.VFJ(0, f, this.a.b);
        AwContents awContents = this.a;
        double d = f;
        awContents.v.h = d;
        AwSettings awSettings = awContents.A;
        synchronized (awSettings.j) {
            awSettings.i = d;
        }
    }

    @Override // WV.InterfaceC0982ek
    public final void o(int i) {
    }
}
