package WV;

import android.widget.NumberPicker;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.sW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1866sW implements NumberPicker.OnValueChangeListener {
    public final /* synthetic */ AbstractC1930tW a;

    public C1866sW(AbstractC1930tW abstractC1930tW) {
        this.a = abstractC1930tW;
    }

    @Override // android.widget.NumberPicker.OnValueChangeListener
    public final void onValueChange(NumberPicker numberPicker, int i, int i2) {
        int i3;
        AbstractC1930tW abstractC1930tW = this.a;
        int g = abstractC1930tW.g();
        int f = abstractC1930tW.f();
        if (numberPicker == abstractC1930tW.a) {
            if (i == numberPicker.getMaxValue() && i2 == numberPicker.getMinValue()) {
                i2 = g + 1;
                i3 = abstractC1930tW.d(i2);
            } else if (i == numberPicker.getMinValue() && i2 == numberPicker.getMaxValue()) {
                i2 = g - 1;
                i3 = abstractC1930tW.b(i2);
            } else {
                i3 = i2;
                i2 = g;
            }
        } else if (numberPicker == abstractC1930tW.b) {
            i3 = f;
        } else {
            throw new IllegalArgumentException();
        }
        abstractC1930tW.h(i2, i3);
        abstractC1930tW.i();
        abstractC1930tW.sendAccessibilityEvent(4);
        AbstractAlertDialogC1994uW abstractAlertDialogC1994uW = abstractC1930tW.c;
        if (abstractAlertDialogC1994uW != null) {
            int g2 = abstractC1930tW.g();
            int f2 = abstractC1930tW.f();
            AbstractC1930tW abstractC1930tW2 = abstractAlertDialogC1994uW.a;
            abstractC1930tW2.h(g2, f2);
            abstractC1930tW2.i();
            abstractC1930tW2.c = null;
        }
    }
}
