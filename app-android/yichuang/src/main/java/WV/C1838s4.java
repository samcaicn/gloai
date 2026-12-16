package WV;

import android.util.Log;
import org.chromium.content.browser.AttributionOsLevelManager;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.s4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1838s4 implements InterfaceC0509Tq {
    @Override // WV.InterfaceC0509Tq
    public final void b(Object obj) {
        AttributionOsLevelManager.e(((Integer) obj).intValue(), 0);
    }

    @Override // WV.InterfaceC0509Tq
    public final void c(Throwable th) {
        Log.w("cr_AttributionManager", "Failed to get measurement API status", th);
        AttributionOsLevelManager.e(0, AttributionOsLevelManager.a(th));
    }
}
