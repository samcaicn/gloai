package WV;

import java.util.concurrent.CountDownLatch;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class LT implements HG, EG, InterfaceC2170xG {
    public final CountDownLatch a = new CountDownLatch(1);

    @Override // WV.HG
    public final void b(Object obj) {
        this.a.countDown();
    }

    @Override // WV.InterfaceC2170xG
    public final void c() {
        this.a.countDown();
    }

    @Override // WV.EG
    public final void d(Exception exc) {
        this.a.countDown();
    }
}
