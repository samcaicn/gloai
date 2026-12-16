package WV;

import android.widget.PopupWindow;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.g1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1066g1 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ ViewOnTouchListenerC1259j1 a;

    public C1066g1(ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1) {
        this.a = viewOnTouchListenerC1259j1;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1 = this.a;
        if (viewOnTouchListenerC1259j1.m) {
            return;
        }
        viewOnTouchListenerC1259j1.c.removeCallbacks(viewOnTouchListenerC1259j1.h);
        C1403lG c1403lG = viewOnTouchListenerC1259j1.i;
        C1339kG a = Q6.a(c1403lG, c1403lG);
        while (a.hasNext()) {
            ((PopupWindow.OnDismissListener) a.next()).onDismiss();
        }
        viewOnTouchListenerC1259j1.g.b();
        viewOnTouchListenerC1259j1.e.b();
    }
}
