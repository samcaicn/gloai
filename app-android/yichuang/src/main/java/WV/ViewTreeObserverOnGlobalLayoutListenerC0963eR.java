package WV;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.eR, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC0963eR implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ ViewOnKeyListenerC1093gR a;

    public ViewTreeObserverOnGlobalLayoutListenerC0963eR(ViewOnKeyListenerC1093gR viewOnKeyListenerC1093gR) {
        this.a = viewOnKeyListenerC1093gR;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewOnKeyListenerC1093gR viewOnKeyListenerC1093gR = this.a;
        if (viewOnKeyListenerC1093gR.f()) {
            JC jc = viewOnKeyListenerC1093gR.h;
            if (!jc.u) {
                View view = viewOnKeyListenerC1093gR.m;
                if (view != null && view.isShown()) {
                    jc.a();
                } else {
                    viewOnKeyListenerC1093gR.dismiss();
                }
            }
        }
    }
}
