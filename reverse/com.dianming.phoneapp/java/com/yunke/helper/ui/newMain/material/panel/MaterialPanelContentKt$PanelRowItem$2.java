package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelRowItem$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel a;
    final synthetic boolean b;
    final synthetic boolean c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic int e;

    MaterialPanelContentKt$PanelRowItem$2(com.yunke.helper.ui.newMain.material.model.MaterialLibraryRowUiModel p1, boolean p2, boolean p3, kotlin.jvm.functions.Function0 p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelRowItem(this.a, this.b, this.c, this.d, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.e | 1)));
        return;
    }
}
