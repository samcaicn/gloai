package com.yunke.home.ui.task.detail;
public final class TaskDetailViewModel extends androidx.lifecycle.ViewModel {
    public final kotlin.c a;
    public final androidx.lifecycle.MutableLiveData b;

    public TaskDetailViewModel()
    {
        this.a = kotlin.d.a(com.yunke.home.ui.task.detail.TaskDetailViewModel$homeRepository$2.INSTANCE);
        this.b = new com.android.lib.base.utils.common.SingleLiveData();
        return;
    }

    public static final synthetic com.yunke.home.data.HomeRepository a(com.yunke.home.ui.task.detail.TaskDetailViewModel p0)
    {
        return p0.c();
    }

    public static final synthetic androidx.lifecycle.MutableLiveData b(com.yunke.home.ui.task.detail.TaskDetailViewModel p0)
    {
        return p0.b;
    }

    private final com.yunke.home.data.HomeRepository c()
    {
        return ((com.yunke.home.data.HomeRepository) this.a.getValue());
    }

    public final androidx.lifecycle.LiveData d()
    {
        return this.b;
    }

    public final void e(String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        this.b.setValue(com.android.lib.base.data.Resource.Companion.loading());
        kotlinx.coroutines.g.b(androidx.lifecycle.ViewModelKt.getViewModelScope(this), 0, 0, new com.yunke.home.ui.task.detail.TaskDetailViewModel$getTaskDetail$1(this, p9, 0), 3, 0);
        return;
    }
}
