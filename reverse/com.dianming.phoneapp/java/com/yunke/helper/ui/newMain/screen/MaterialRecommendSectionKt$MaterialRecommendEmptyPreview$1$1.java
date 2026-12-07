package com.yunke.helper.ui.newMain.screen;
final class MaterialRecommendSectionKt$MaterialRecommendEmptyPreview$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic androidx.paging.compose.LazyPagingItems a;

    MaterialRecommendSectionKt$MaterialRecommendEmptyPreview$1$1(androidx.paging.compose.LazyPagingItems p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.foundation.lazy.LazyListScope) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.foundation.lazy.LazyListScope p23)
    {
        int v1_5;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p23, "$this$LazyColumn");
        androidx.paging.compose.LazyPagingItems v3 = this.a;
        if ((v3.getItemCount() != 0) || ((this.a.getLoadState().getRefresh() instanceof androidx.paging.LoadState$Loading))) {
            v1_5 = 0;
        } else {
            v1_5 = 1;
        }
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.materialRecommendSection$default(p23, v3, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter.c, com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendEmptyPreview$1$1$1.a, 0, com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendEmptyPreview$1$1$2.a, 0, 0, 0, 0, 0, 0, 0, v1_5, 0, 0, 0, 0, 126944, 0);
        return;
    }
}
