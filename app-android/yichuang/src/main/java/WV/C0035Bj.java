package WV;

import android.app.Dialog;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Bj, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0035Bj extends AbstractC1630op {
    public final /* synthetic */ C0922dp a;
    public final /* synthetic */ DialogInterfaceOnCancelListenerC0061Cj b;

    public C0035Bj(DialogInterfaceOnCancelListenerC0061Cj dialogInterfaceOnCancelListenerC0061Cj, C0922dp c0922dp) {
        this.b = dialogInterfaceOnCancelListenerC0061Cj;
        this.a = c0922dp;
    }

    @Override // WV.AbstractC1630op
    public final View e(int i) {
        C0922dp c0922dp = this.a;
        if (c0922dp.f()) {
            return c0922dp.e(i);
        }
        Dialog dialog = this.b.g0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // WV.AbstractC1630op
    public final boolean f() {
        if (!this.a.f() && !this.b.k0) {
            return false;
        }
        return true;
    }
}
