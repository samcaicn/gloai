package WV;

import android.view.ViewTreeObserver;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PY implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ QY a;

    public PY(QY qy) {
        this.a = qy;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        this.a.b();
        return true;
    }
}
