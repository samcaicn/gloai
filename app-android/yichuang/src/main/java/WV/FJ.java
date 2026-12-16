package WV;

import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class FJ extends AbstractC0577Wg {
    public static final FJ b = new FJ(MF.a);
    public final AtomicReference a;

    public FJ(MF mf) {
        this.a = new AtomicReference(mf);
    }

    @Override // WV.AbstractC0577Wg
    public final AbstractC1144hD a() {
        return ((AbstractC0577Wg) this.a.get()).a();
    }

    @Override // WV.AbstractC0577Wg
    public final C1799rT b() {
        return ((AbstractC0577Wg) this.a.get()).b();
    }

    @Override // WV.AbstractC0577Wg
    public final boolean c(String str, Level level, boolean z) {
        return ((AbstractC0577Wg) this.a.get()).c(str, level, z);
    }
}
