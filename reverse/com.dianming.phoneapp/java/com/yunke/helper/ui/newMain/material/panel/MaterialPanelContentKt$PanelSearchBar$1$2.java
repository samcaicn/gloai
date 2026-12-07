package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelSearchBar$1$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.floating.PanelWindowHandle a;

    MaterialPanelContentKt$PanelSearchBar$1$2(com.yunke.helper.floating.PanelWindowHandle p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.focus.FocusState) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.focus.FocusState p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "state");
        com.yunke.helper.floating.PanelWindowHandle v0_1 = this.a;
        if (v0_1 != null) {
            v0_1.A(p2.getHasFocus());
        }
        return;
    }
}
