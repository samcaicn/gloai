package com.yunke.helper.ui.newMain.screen;
final class MaterialRecommendSectionKt$MaterialRecommendSectionPreview$pagingItems$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendSectionPreview$pagingItems$1$1 a;

    static MaterialRecommendSectionKt$MaterialRecommendSectionPreview$pagingItems$1$1()
    {
        com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendSectionPreview$pagingItems$1$1.a = new com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt$MaterialRecommendSectionPreview$pagingItems$1$1();
        return;
    }

    MaterialRecommendSectionKt$MaterialRecommendSectionPreview$pagingItems$1$1()
    {
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.newMain.screen.StaticPagingSource(com.yunke.helper.ui.newMain.screen.MaterialRecommendSectionKt.access$previewRows());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
