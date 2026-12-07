package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelSearchBar$1$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.compose.ui.focus.FocusManager a;

    MaterialPanelContentKt$PanelSearchBar$1$3(androidx.compose.ui.focus.FocusManager p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.text.KeyboardActionScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.text.KeyboardActionScope p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$this$$receiver");
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelController.a.w();
        androidx.compose.ui.focus.FocusManager.clearFocus$default(this.a, 0, 1, 0);
        return;
    }
}
