package com.yunke.helper.floating;
final class FloatingPanelManager$e implements com.petterp.floatingx.core.gesture.FxRegion {
    final synthetic com.yunke.helper.floating.PanelWindowHandle b;

    FloatingPanelManager$e(com.yunke.helper.floating.PanelWindowHandle p1)
    {
        this.b = p1;
        return;
    }

    public final boolean c(float p2, float p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 2>");
        return (this.b.n(p2, p3) ^ 1);
    }
}
