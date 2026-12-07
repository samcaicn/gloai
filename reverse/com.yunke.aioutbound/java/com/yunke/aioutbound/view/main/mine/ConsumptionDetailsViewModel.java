package com.yunke.aioutbound.view.main.mine;
public final class ConsumptionDetailsViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public com.yunke.aioutbound.bean.MinutesTypeEnum b;

    public ConsumptionDetailsViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void loadData(android.content.Context p12)
    {
        p12.getClass();
        super.loadData(p12);
        int v12_2 = this.b;
        this.setPageNum(1);
        this.b = v12_2;
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new xl0(this, 0), new j0(this, 26), 0, 0, 0, 0, 0, 124, 0);
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new xl0(this, 0), new j0(this, 26), 0, 0, 0, 0, 0, 124, 0);
        return;
    }
}
