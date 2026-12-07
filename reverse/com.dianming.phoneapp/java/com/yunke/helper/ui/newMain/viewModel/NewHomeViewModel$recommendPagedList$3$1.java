package com.yunke.helper.ui.newMain.viewModel;
final class NewHomeViewModel$recommendPagedList$3$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel a;
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter b;

    NewHomeViewModel$recommendPagedList$3$1(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel p1, com.yunke.helper.ui.newMain.material.model.MaterialRecommendFilter p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.newMain.repository.HomeRecommendPagingSource(com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel.c(this.a), this.b, new com.yunke.helper.ui.newMain.viewModel.NewHomeViewModel$recommendPagedList$3$1$1(this.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
