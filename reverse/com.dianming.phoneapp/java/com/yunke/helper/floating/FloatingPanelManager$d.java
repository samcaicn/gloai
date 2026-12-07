package com.yunke.helper.floating;
final class FloatingPanelManager$d implements com.petterp.floatingx.core.gesture.FxRegion {
    final synthetic com.yunke.helper.floating.PanelWindowHandle b;
    final synthetic float c;

    FloatingPanelManager$d(com.yunke.helper.floating.PanelWindowHandle p1, float p2)
    {
        this.b = p1;
        this.c = p2;
        return;
    }

    public final boolean c(float p2, float p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 2>");
        if (0 <= p3) {
            com.yunke.helper.floating.PanelWindowHandle v4_1;
            com.yunke.helper.floating.PanelWindowHandle v4_7 = this.b.k();
            if (v4_7 == null) {
                v4_1 = this.c;
            } else {
                v4_1 = v4_7.floatValue();
            }
            if ((p3 <= v4_1) && (!this.b.n(p2, p3))) {
                return 1;
            }
        }
        return 0;
    }
}
