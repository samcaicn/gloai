package com.yunke.helper.ui.newMain.viewModel;
final class TaskStatListViewModel$pagedList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel a;

    TaskStatListViewModel$pagedList$1(com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.newMain.repository.TaskStatPagingSource(com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel.a(this.a), this.a.e(), new com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel$pagedList$1$1(this.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
