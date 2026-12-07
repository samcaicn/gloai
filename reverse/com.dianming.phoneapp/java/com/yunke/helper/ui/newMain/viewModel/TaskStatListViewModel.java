package com.yunke.helper.ui.newMain.viewModel;
public final class TaskStatListViewModel extends androidx.lifecycle.ViewModel {
    public static final int g = 8;
    private final com.yunke.helper.ui.newMain.model.TaskStatSection a;
    private final com.yunke.helper.ui.newMain.repository.TaskStatRepository b;
    private volatile boolean c;
    private final kotlinx.coroutines.flow.Flow d;
    private final kotlinx.coroutines.flow.MutableStateFlow e;
    private final kotlinx.coroutines.flow.StateFlow f;

    static TaskStatListViewModel()
    {
        return;
    }

    public TaskStatListViewModel(com.yunke.helper.ui.newMain.model.TaskStatSection p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "section");
        this.a = p11;
        this.b = new com.yunke.helper.ui.newMain.repository.TaskStatRepository();
        this.d = androidx.paging.CachedPagingDataKt.cachedIn(new androidx.paging.Pager(new androidx.paging.PagingConfig(10, 0, 0, 10, 0, 0, 50, 0), 0, new com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel$pagedList$1(this), 2, 0).getFlow(), androidx.lifecycle.ViewModelKt.getViewModelScope(this));
        kotlinx.coroutines.flow.StateFlow v11_5 = kotlinx.coroutines.flow.StateFlowKt.MutableStateFlow(Integer.valueOf(0));
        this.e = v11_5;
        this.f = kotlinx.coroutines.flow.FlowKt.asStateFlow(v11_5);
        return;
    }

    public static final synthetic com.yunke.helper.ui.newMain.repository.TaskStatRepository a(com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel p0)
    {
        return p0.b;
    }

    public static final synthetic void b(com.yunke.helper.ui.newMain.viewModel.TaskStatListViewModel p0, boolean p1)
    {
        p0.c = p1;
        return;
    }

    public final kotlinx.coroutines.flow.Flow c()
    {
        return this.d;
    }

    public final kotlinx.coroutines.flow.StateFlow d()
    {
        return this.f;
    }

    public final com.yunke.helper.ui.newMain.model.TaskStatSection e()
    {
        return this.a;
    }

    public final void f()
    {
        if (this.c) {
            kotlinx.coroutines.flow.MutableStateFlow v0_1 = this.e;
            v0_1.setValue(Integer.valueOf((((Number) v0_1.getValue()).intValue() + 1)));
            return;
        } else {
            return;
        }
    }
}
