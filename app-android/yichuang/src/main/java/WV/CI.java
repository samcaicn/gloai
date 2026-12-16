package WV;

import android.os.SystemClock;
import org.chromium.android_webview.PopupTouchHandleDrawable;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class CI extends AbstractC2335zr {
    public final /* synthetic */ PopupTouchHandleDrawable a;

    public CI(PopupTouchHandleDrawable popupTouchHandleDrawable) {
        this.a = popupTouchHandleDrawable;
    }

    @Override // WV.AbstractC2335zr
    public final void a() {
        this.a.destroy();
    }

    @Override // WV.AbstractC2335zr
    public final void b() {
        PopupTouchHandleDrawable popupTouchHandleDrawable = this.a;
        if (!popupTouchHandleDrawable.w) {
            return;
        }
        popupTouchHandleDrawable.w = false;
        popupTouchHandleDrawable.g();
    }

    @Override // WV.AbstractC2335zr
    public final void f() {
        PopupTouchHandleDrawable popupTouchHandleDrawable = this.a;
        if (!popupTouchHandleDrawable.w) {
            return;
        }
        popupTouchHandleDrawable.w = false;
        popupTouchHandleDrawable.g();
    }

    @Override // WV.AbstractC2335zr
    public final void g() {
        int i = PopupTouchHandleDrawable.G;
        PopupTouchHandleDrawable popupTouchHandleDrawable = this.a;
        if (!popupTouchHandleDrawable.a.isShowing()) {
            return;
        }
        popupTouchHandleDrawable.u = SystemClock.uptimeMillis() + 300;
        popupTouchHandleDrawable.i(true);
    }

    @Override // WV.AbstractC2335zr
    public final void h() {
        PopupTouchHandleDrawable popupTouchHandleDrawable = this.a;
        if (popupTouchHandleDrawable.w) {
            return;
        }
        popupTouchHandleDrawable.w = true;
        popupTouchHandleDrawable.g();
    }

    @Override // WV.AbstractC2335zr
    public final void j(boolean z) {
        PopupTouchHandleDrawable popupTouchHandleDrawable = this.a;
        if (popupTouchHandleDrawable.x == z) {
            return;
        }
        popupTouchHandleDrawable.x = z;
        popupTouchHandleDrawable.g();
    }
}
