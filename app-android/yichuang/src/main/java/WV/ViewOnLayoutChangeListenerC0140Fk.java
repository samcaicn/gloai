package WV;

import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Fk, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewOnLayoutChangeListenerC0140Fk implements View.OnLayoutChangeListener {
    public final /* synthetic */ C0192Hk a;

    public ViewOnLayoutChangeListenerC0140Fk(C0192Hk c0192Hk) {
        this.a = c0192Hk;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C0192Hk c0192Hk = this.a;
        if (view == c0192Hk.b) {
            c0192Hk.a();
        }
    }
}
