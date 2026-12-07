package com.yunke.helper.ui.newMain.viewModel;
final class CusListViewModel$pagedList$4$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.viewModel.CusListViewModel a;
    final synthetic com.yunke.helper.ui.newMain.model.NoReplyType b;
    final synthetic String c;

    CusListViewModel$pagedList$4$1(com.yunke.helper.ui.newMain.viewModel.CusListViewModel p1, com.yunke.helper.ui.newMain.model.NoReplyType p2, String p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.newMain.repository.CusListPagingSource(com.yunke.helper.ui.newMain.viewModel.CusListViewModel.a(this.a), this.a.g(), this.b, this.c, new com.yunke.helper.ui.newMain.viewModel.CusListViewModel$pagedList$4$1$1(this.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
