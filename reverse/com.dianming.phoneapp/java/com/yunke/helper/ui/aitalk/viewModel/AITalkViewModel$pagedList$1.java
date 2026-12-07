package com.yunke.helper.ui.aitalk.viewModel;
final class AITalkViewModel$pagedList$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    final synthetic com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel a;

    AITalkViewModel$pagedList$1(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel p1)
    {
        this.a = p1;
        super(0);
        return;
    }

    public final androidx.paging.PagingSource invoke()
    {
        return new com.yunke.helper.ui.aitalk.repository.AITalkPagingSource(com.yunke.helper.ui.aitalk.viewModel.AITalkViewModel.a(this.a));
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
