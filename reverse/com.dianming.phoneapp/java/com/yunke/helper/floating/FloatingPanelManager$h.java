package com.yunke.helper.floating;
final class FloatingPanelManager$h implements com.petterp.floatingx.system.SystemLayoutParamsCustomizer {
    final synthetic com.yunke.helper.floating.PanelConfig a;
    final synthetic float b;

    FloatingPanelManager$h(com.yunke.helper.floating.PanelConfig p1, float p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final void a(android.view.WindowManager$LayoutParams p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "lp");
        int v0_16 = this.a.z();
        if (v0_16 != 0) {
            p3.width = ((int) (v0_16.floatValue() * this.b));
        }
        int v0_3 = this.a.s();
        if (v0_3 != 0) {
            p3.height = ((int) (v0_3.floatValue() * this.b));
        }
        if (this.a.u()) {
            p3.width = -1;
            p3.height = -1;
            if (android.os.Build$VERSION.SDK_INT >= 28) {
                com.gyf.immersionbar.k.a(p3, 1);
            }
        }
        int v0_14 = this.a.y();
        if (v0_14 != 0) {
            p3.softInputMode = v0_14.intValue();
        }
        return;
    }
}
