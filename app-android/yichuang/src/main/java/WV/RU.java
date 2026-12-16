package WV;

import android.os.SystemClock;
import org.chromium.content.browser.input.ImeAdapterImpl;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RU implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ WU d;

    public /* synthetic */ RU(WU wu, int i, int i2, int i3) {
        this.a = i3;
        this.b = i;
        this.c = i2;
        this.d = wu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                WU wu = this.d;
                int i = wu.h;
                ImeAdapterImpl imeAdapterImpl = wu.d;
                if (i != 0 && imeAdapterImpl.c()) {
                    J.N.VJO(105, imeAdapterImpl.a, imeAdapterImpl);
                }
                imeAdapterImpl.e();
                if (imeAdapterImpl.c()) {
                    J.N.ZIIIIIJJOOZ(0, 7, 0, 229, 0, 0, imeAdapterImpl.a, SystemClock.uptimeMillis(), imeAdapterImpl, null, false);
                    J.N.VIIJO(1, this.b, this.c, imeAdapterImpl.a, imeAdapterImpl);
                    J.N.ZIIIIIJJOOZ(0, 9, 0, 229, 0, 0, imeAdapterImpl.a, SystemClock.uptimeMillis(), imeAdapterImpl, null, false);
                    return;
                }
                return;
            case 1:
                WU wu2 = this.d;
                int i2 = wu2.h;
                ImeAdapterImpl imeAdapterImpl2 = wu2.d;
                if (i2 != 0 && imeAdapterImpl2.c()) {
                    J.N.VJO(105, imeAdapterImpl2.a, imeAdapterImpl2);
                }
                imeAdapterImpl2.e();
                if (imeAdapterImpl2.c()) {
                    J.N.ZIIIIIJJOOZ(0, 7, 0, 229, 0, 0, imeAdapterImpl2.a, SystemClock.uptimeMillis(), imeAdapterImpl2, null, false);
                    J.N.VIIJO(2, this.b, this.c, imeAdapterImpl2.a, imeAdapterImpl2);
                    J.N.ZIIIIIJJOOZ(0, 9, 0, 229, 0, 0, imeAdapterImpl2.a, SystemClock.uptimeMillis(), imeAdapterImpl2, null, false);
                    return;
                }
                return;
            case 2:
                ImeAdapterImpl imeAdapterImpl3 = this.d.d;
                if (imeAdapterImpl3.c()) {
                    J.N.VIIJO(4, this.b, this.c, imeAdapterImpl3.a, imeAdapterImpl3);
                    return;
                }
                return;
            default:
                ImeAdapterImpl imeAdapterImpl4 = this.d.d;
                if (imeAdapterImpl4.c()) {
                    int i3 = this.b;
                    int i4 = this.c;
                    if (i3 <= i4) {
                        J.N.VIIJO(3, i3, i4, imeAdapterImpl4.a, imeAdapterImpl4);
                        return;
                    } else {
                        J.N.VIIJO(3, i4, i3, imeAdapterImpl4.a, imeAdapterImpl4);
                        return;
                    }
                }
                return;
        }
    }
}
