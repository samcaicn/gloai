package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$pagingItems$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$pagingItems$1$1 a;

    static MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$pagingItems$1$1()
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$pagingItems$1$1.a = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$pagingItems$1$1();
        return;
    }

    MaterialLibraryScreenKt$MaterialLibraryScreenPersonalPreview$pagingItems$1$1()
    {
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.newMain.material.screen.StaticPagingSource(com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.access$previewLibraryRows());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
