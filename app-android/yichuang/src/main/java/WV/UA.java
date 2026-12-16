package WV;

import android.view.ViewGroup;
import android.widget.Magnifier;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class UA {
    public Magnifier a;
    public WN b;

    public final void a(float f, float f2) {
        ViewGroup viewGroup = this.b.a.l;
        if (viewGroup == null) {
            return;
        }
        if (this.a == null) {
            this.a = new Magnifier(viewGroup);
        }
        this.a.show(f, f2);
    }
}
