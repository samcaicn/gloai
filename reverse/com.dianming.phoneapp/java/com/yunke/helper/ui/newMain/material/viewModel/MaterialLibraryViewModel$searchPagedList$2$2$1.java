package com.yunke.helper.ui.newMain.material.viewModel;
final class MaterialLibraryViewModel$searchPagedList$2$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel a;
    final synthetic String b;

    MaterialLibraryViewModel$searchPagedList$2$2$1(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.newMain.material.repository.MaterialLibraryPagingSource(com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel.d(this.a), 0, 0, this.b, 0, new com.yunke.helper.ui.newMain.material.viewModel.MaterialLibraryViewModel$searchPagedList$2$2$1$1(this.a), 20, 0);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
