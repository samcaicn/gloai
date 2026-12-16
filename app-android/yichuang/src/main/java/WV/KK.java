package WV;

import org.chromium.base.ApplicationStatus;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class KK extends VE implements K3 {
    public boolean b;

    @Override // WV.VE
    public final void c() {
        if (this.b) {
            return;
        }
        C1403lG c1403lG = ApplicationStatus.c;
        if (c1403lG != null) {
            c1403lG.c(this);
        }
        this.b = true;
    }

    @Override // WV.VE
    public final void d(WE we) {
        this.a = we;
        ApplicationStatus.a(this);
        ApplicationStatus.getStateForApplication();
        this.a.h();
    }
}
