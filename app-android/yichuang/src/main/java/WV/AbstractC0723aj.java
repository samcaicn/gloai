package WV;

import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.aj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0723aj {
    public final C2180xQ a;

    public AbstractC0723aj(C2180xQ c2180xQ) {
        this.a = c2180xQ;
    }

    public final boolean a() {
        int i;
        C2180xQ c2180xQ = this.a;
        View view = c2180xQ.c.H;
        if (view != null) {
            i = 4;
            if (view.getAlpha() != 0.0f || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility != 0) {
                    if (visibility != 4) {
                        if (visibility == 8) {
                            i = 3;
                        } else {
                            throw new IllegalArgumentException(AbstractC0657Zi.a(visibility, "Unknown visibility "));
                        }
                    }
                } else {
                    i = 2;
                }
            }
        } else {
            i = 0;
        }
        int i2 = c2180xQ.a;
        if (i != i2) {
            if (i == 2 || i2 == 2) {
                return false;
            }
            return true;
        }
        return true;
    }
}
