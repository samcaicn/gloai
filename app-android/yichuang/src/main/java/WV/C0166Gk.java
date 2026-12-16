package WV;

import android.view.View;
import android.widget.PopupWindow;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Gk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0166Gk implements PopupWindow.OnDismissListener {
    public final /* synthetic */ C0192Hk a;

    public C0166Gk(C0192Hk c0192Hk) {
        this.a = c0192Hk;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C0192Hk c0192Hk = this.a;
        c0192Hk.g.f.dismiss();
        ViewOnLayoutChangeListenerC0140Fk viewOnLayoutChangeListenerC0140Fk = c0192Hk.e;
        View view = c0192Hk.b;
        view.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC0140Fk);
        view.setTag(null);
    }
}
