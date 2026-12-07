package com.yunke.aioutbound.view.task.create.preciseclue;
public final class PreciseClueViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;

    public PreciseClueViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void loadData(android.content.Context p11)
    {
        p11.getClass();
        super.loadData(p11);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new xd3(2, 0), new eb3(this, 1), 0, 1, 0, 1, 0, 84, 0);
        return;
    }
}
