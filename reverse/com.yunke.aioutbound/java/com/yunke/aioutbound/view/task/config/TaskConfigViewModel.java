package com.yunke.aioutbound.view.task.config;
public final class TaskConfigViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;

    public TaskConfigViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b(android.content.Context p7, String p8)
    {
        p7.getClass();
        p8.getClass();
        super.loadData(p7);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new ki4(p8, this, p7, 0), 2, 0);
        return;
    }
}
