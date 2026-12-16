package WV;

import android.util.Log;
import org.chromium.content.browser.AttributionOsLevelManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.r4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1774r4 implements InterfaceC0509Tq {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ AttributionOsLevelManager d;

    public /* synthetic */ C1774r4(AttributionOsLevelManager attributionOsLevelManager, int i, int i2, int i3) {
        this.a = i3;
        this.b = i;
        this.c = i2;
        this.d = attributionOsLevelManager;
    }

    @Override // WV.InterfaceC0509Tq
    public final void b(Object obj) {
        switch (this.a) {
            case 0:
                this.d.f(this.b, this.c, 0);
                return;
            default:
                AttributionOsLevelManager.g(5, 0);
                int i = this.b - 1;
                this.b = i;
                if (i == 0) {
                    this.d.d(this.c);
                    return;
                }
                return;
        }
    }

    @Override // WV.InterfaceC0509Tq
    public final void c(Throwable th) {
        switch (this.a) {
            case 0:
                Log.w("cr_AttributionManager", "Failed to register", th);
                this.d.f(this.b, this.c, AttributionOsLevelManager.a(th));
                return;
            default:
                Log.w("cr_AttributionManager", "Failed to delete measurement API data", th);
                AttributionOsLevelManager.g(5, AttributionOsLevelManager.a(th));
                int i = this.b - 1;
                this.b = i;
                if (i == 0) {
                    this.d.d(this.c);
                    return;
                }
                return;
        }
    }
}
