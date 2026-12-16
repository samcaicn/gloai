package WV;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.rp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewOnAttachStateChangeListenerC1821rp implements View.OnAttachStateChangeListener {
    public final /* synthetic */ C0482Sp a;
    public final /* synthetic */ LayoutInflaterFactory2C1885sp b;

    public ViewOnAttachStateChangeListenerC1821rp(LayoutInflaterFactory2C1885sp layoutInflaterFactory2C1885sp, C0482Sp c0482Sp) {
        this.b = layoutInflaterFactory2C1885sp;
        this.a = c0482Sp;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        C0852cj c0852cj;
        C0482Sp c0482Sp = this.a;
        c0482Sp.k();
        ViewGroup viewGroup = (ViewGroup) c0482Sp.c.H.getParent();
        this.b.a.F();
        Object tag = viewGroup.getTag(WJ.j1);
        if (tag instanceof C0852cj) {
            c0852cj = (C0852cj) tag;
        } else {
            c0852cj = new C0852cj(viewGroup);
            viewGroup.setTag(WJ.j1, c0852cj);
        }
        c0852cj.h();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
