package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelRowItem$isExpanded$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel a;
    final synthetic androidx.compose.runtime.State b;

    MaterialPanelContentKt$PanelRowItem$isExpanded$2$1(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p1, androidx.compose.runtime.State p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(this.a.m(), ((com.yunke.helper.ui.newMain.material.panel.MaterialPanelController$UiState) this.b.getValue()).p()));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
