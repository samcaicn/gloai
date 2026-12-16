package WV;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Jc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewOnAttachStateChangeListenerC0236Jc implements View.OnAttachStateChangeListener {
    public final /* synthetic */ ViewOnKeyListenerC0339Nc a;

    public ViewOnAttachStateChangeListenerC0236Jc(ViewOnKeyListenerC0339Nc viewOnKeyListenerC0339Nc) {
        this.a = viewOnKeyListenerC0339Nc;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewOnKeyListenerC0339Nc viewOnKeyListenerC0339Nc = this.a;
        ViewTreeObserver viewTreeObserver = viewOnKeyListenerC0339Nc.x;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                viewOnKeyListenerC0339Nc.x = view.getViewTreeObserver();
            }
            viewOnKeyListenerC0339Nc.x.removeGlobalOnLayoutListener(viewOnKeyListenerC0339Nc.i);
        }
        view.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
