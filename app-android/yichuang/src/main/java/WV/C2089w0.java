package WV;

import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.w0, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2089w0 extends AbstractViewOnTouchListenerC0637Yo {
    public final /* synthetic */ ActionMenuItemView j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2089w0(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.j = actionMenuItemView;
    }

    @Override // WV.AbstractViewOnTouchListenerC0637Yo
    public final FC b() {
        C2153x0 c2153x0;
        C2217y0 c2217y0 = this.j.n;
        if (c2217y0 != null && (c2153x0 = c2217y0.a.q) != null) {
            return c2153x0.a();
        }
        return null;
    }

    @Override // WV.AbstractViewOnTouchListenerC0637Yo
    public final boolean c() {
        FC b;
        ActionMenuItemView actionMenuItemView = this.j;
        ActionMenuView actionMenuView = actionMenuItemView.l;
        if (actionMenuView != null && actionMenuView.k(actionMenuItemView.i) && (b = b()) != null && b.f()) {
            return true;
        }
        return false;
    }
}
