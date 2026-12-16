package WV;

import android.widget.ZoomButtonsController;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class S9 implements ZoomButtonsController.OnZoomListener {
    public final /* synthetic */ T9 a;

    public S9(T9 t9) {
        this.a = t9;
    }

    @Override // android.widget.ZoomButtonsController.OnZoomListener
    public final void onVisibilityChanged(boolean z) {
        if (z) {
            T9 t9 = this.a;
            t9.b.getZoomControls().setVisibility(0);
            t9.b();
        }
    }

    @Override // android.widget.ZoomButtonsController.OnZoomListener
    public final void onZoom(boolean z) {
        T9 t9 = this.a;
        if (z) {
            t9.a.P();
        } else {
            t9.a.Q();
        }
    }
}
