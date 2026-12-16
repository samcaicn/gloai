package WV;

import android.graphics.Rect;
import android.view.View;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.i1, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewOnLayoutChangeListenerC1196i1 extends AbstractC1982uK implements View.OnLayoutChangeListener {
    public final View c;

    public ViewOnLayoutChangeListenerC1196i1(View view) {
        this.c = view;
        view.addOnLayoutChangeListener(this);
        Rect rect = this.a;
        view.getWindowVisibleDisplayFrame(rect);
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        rect.offset(-iArr[0], -iArr[1]);
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        View view2 = this.c;
        Rect rect = this.a;
        view2.getWindowVisibleDisplayFrame(rect);
        int[] iArr = new int[2];
        view2.getLocationOnScreen(iArr);
        rect.offset(-iArr[0], -iArr[1]);
    }
}
