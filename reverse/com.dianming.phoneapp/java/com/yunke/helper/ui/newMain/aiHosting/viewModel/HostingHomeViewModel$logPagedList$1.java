package com.yunke.helper.ui.newMain.aiHosting.viewModel;
final class HostingHomeViewModel$logPagedList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel a;

    HostingHomeViewModel$logPagedList$1(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.newMain.aiHosting.repository.HostingLogPagingSource(com.yunke.helper.ui.newMain.aiHosting.viewModel.HostingHomeViewModel.d(this.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
