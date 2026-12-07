package com.yunke.aioutbound.view.main.customer.sea;
public final class SeaViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;

    public SeaViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void loadData(android.content.Context p11)
    {
        p11.getClass();
        super.loadData(p11);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new n14(2, 0), new eb3(this, 9), 0, 0, 0, 0, 0, 124, 0);
        return;
    }
}
