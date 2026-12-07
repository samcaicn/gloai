package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$getOrPutPager$1$rawFlow$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel a;
    final synthetic Integer b;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialViewType c;

    MaterialLibraryViewModel$getOrPutPager$1$rawFlow$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1, Integer p2, com.yunke.helper.ui.newMain.material.model.MaterialViewType p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        com.yunke.helper.ui.newMain.material.repository.MaterialRepository v1_1 = com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.d(this.a);
        Integer v2_0 = this.b;
        if (v2_0 == null) {
            v2_0 = this.c.d();
        }
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource(v1_1, v2_0, this.c.e(), 0, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$getOrPutPager$1$rawFlow$1$1(this.a), 24, 0);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
