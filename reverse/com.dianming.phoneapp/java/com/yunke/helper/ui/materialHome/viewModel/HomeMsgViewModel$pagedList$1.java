package com.yunke.helper.ui.materialHome.viewModel;
final class HomeMsgViewModel$pagedList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel a;

    HomeMsgViewModel$pagedList$1(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        com.yunke.helper.ui.materialHome.MsgPagingSource v0_1 = new com.yunke.helper.ui.materialHome.MsgPagingSource(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel.c(this.a));
        v0_1.c(new com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$pagedList$1$1$1(this.a));
        return v0_1;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
