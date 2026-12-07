package com.yunke.helper.ui.newMain.viewModel;
final class NewTaskViewModel$timelineItems$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic java.time.LocalDate a;
    final synthetic com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel b;

    NewTaskViewModel$timelineItems$2$1(java.time.LocalDate p1, com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel p2)
    {
        this.a = p1;
        this.b = p2;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.newMain.repository.TaskTimelinePagingSource(this.a, com.yunke.helper.ui.newMain.viewModel.NewTaskViewModel.c(this.b));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
