package WV;

import android.os.Bundle;
import android.util.Log;
import org.chromium.content.browser.input.ImeAdapterImpl;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TU implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WU b;

    public /* synthetic */ TU(WU wu, int i) {
        this.a = i;
        this.b = wu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.d.g.getClass();
                return;
            case 1:
                WU wu = this.b;
                wu.a();
                while (true) {
                    C1800rU c1800rU = (C1800rU) wu.g.poll();
                    if (c1800rU == null) {
                        return;
                    }
                    if (!(c1800rU instanceof UU)) {
                        wu.e(c1800rU);
                    }
                }
            case 2:
                WU wu2 = this.b;
                ImeAdapterImpl imeAdapterImpl = wu2.d;
                boolean z = false;
                if (imeAdapterImpl.c() && imeAdapterImpl.c != null) {
                    z = J.N.ZJO(30, imeAdapterImpl.a, imeAdapterImpl);
                }
                if (!z) {
                    AbstractC2083vv.a();
                    UU uu = WU.l;
                    AbstractC2083vv.a();
                    try {
                        wu2.g.put(uu);
                    } catch (InterruptedException e) {
                        Log.e("cr_Ime", "addToQueueOnUiThread interrupted", e);
                    }
                    wu2.e.post(wu2.a);
                    return;
                }
                return;
            case WebSettingsBoundaryInterface.AttributionBehavior.APP_SOURCE_AND_APP_TRIGGER /* 3 */:
                ImeAdapterImpl imeAdapterImpl2 = this.b.d;
                if (imeAdapterImpl2.c()) {
                    J.N.VJO(105, imeAdapterImpl2.a, imeAdapterImpl2);
                    return;
                }
                return;
            case 4:
                WU wu3 = this.b;
                wu3.f = 0;
                wu3.h = 0;
                wu3.j = 0;
                wu3.k = false;
                return;
            default:
                this.b.d.n(6);
                return;
        }
    }

    public TU(WU wu, String str, Bundle bundle) {
        this.a = 0;
        this.b = wu;
    }
}
