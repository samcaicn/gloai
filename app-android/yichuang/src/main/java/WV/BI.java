package WV;

import android.view.animation.AnimationUtils;
import org.chromium.android_webview.PopupTouchHandleDrawable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class BI implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ PopupTouchHandleDrawable b;

    public /* synthetic */ BI(PopupTouchHandleDrawable popupTouchHandleDrawable, int i) {
        this.a = i;
        this.b = popupTouchHandleDrawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PopupTouchHandleDrawable popupTouchHandleDrawable = this.b;
        switch (this.a) {
            case 0:
                popupTouchHandleDrawable.D = null;
                popupTouchHandleDrawable.b();
                return;
            case 1:
                int i = PopupTouchHandleDrawable.G;
                if (popupTouchHandleDrawable.getVisibility() != 0) {
                    popupTouchHandleDrawable.n = 0.0f;
                    popupTouchHandleDrawable.s = AnimationUtils.currentAnimationTimeMillis();
                    popupTouchHandleDrawable.b();
                    return;
                }
                return;
            default:
                int i2 = PopupTouchHandleDrawable.G;
                popupTouchHandleDrawable.i(false);
                return;
        }
    }
}
