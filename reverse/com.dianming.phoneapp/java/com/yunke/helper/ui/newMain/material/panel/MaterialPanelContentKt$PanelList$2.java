package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelList$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic androidx.paging.compose.LazyPagingItems a;
    final synthetic boolean b;
    final synthetic boolean c;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel d;
    final synthetic Integer e;
    final synthetic kotlin.jvm.functions.Function0 f;
    final synthetic int g;

    MaterialPanelContentKt$PanelList$2(androidx.paging.compose.LazyPagingItems p1, boolean p2, boolean p3, com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p4, Integer p5, kotlin.jvm.functions.Function0 p6, int p7)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p9, int p10)
    {
        com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt.access$PanelList(this.a, this.b, this.c, this.d, this.e, this.f, p9, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.g | 1)));
        return;
    }
}
