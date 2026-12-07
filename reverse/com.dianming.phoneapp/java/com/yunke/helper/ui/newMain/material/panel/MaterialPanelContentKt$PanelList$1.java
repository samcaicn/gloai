package com.yunke.helper.ui.newMain.material.panel;
final class MaterialPanelContentKt$PanelList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel a;
    final synthetic androidx.paging.compose.LazyPagingItems b;
    final synthetic Integer c;
    final synthetic int d;
    final synthetic boolean e;
    final synthetic boolean f;
    final synthetic kotlin.jvm.functions.Function0 g;

    MaterialPanelContentKt$PanelList$1(com.yunke.helper.ui.newMain.material.model.MaterialGroupUiModel p1, androidx.paging.compose.LazyPagingItems p2, Integer p3, int p4, boolean p5, boolean p6, kotlin.jvm.functions.Function0 p7)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        this.g = p7;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p10)
    {
        androidx.compose.foundation.lazy.LazyListScope v3_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "$this$LazyColumn");
        int v0_2 = this.a;
        if (v0_2 == 0) {
            v3_0 = p10;
        } else {
            v3_0 = p10;
            androidx.compose.foundation.lazy.LazyListScope.item$default(p10, "group_header", 0, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(-1959918634, 1, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelList$1$1(v0_2, this.c, this.d)), 2, 0);
        }
        androidx.paging.compose.LazyPagingItemsKt.items(v3_0, this.b, com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelList$1$2.a, androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(802858085, 1, new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelList$1$3(this.e, this.f, this.g, this.d)));
        com.yunke.helper.compose.components.PagingComponentsKt.pagingAppendFooter(v3_0, this.b.getLoadState().getAppend(), this.b.getItemCount(), new com.yunke.helper.ui.newMain.material.panel.MaterialPanelContentKt$PanelList$1$4(this.b));
        return;
    }
}
