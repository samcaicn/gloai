package com.yunke.aioutbound.view.skb;
public final class SkbCompanyDetailViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public String c;

    public SkbCompanyDetailViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = "";
        return;
    }

    public final void loadData(android.content.Context p11)
    {
        p11.getClass();
        super.loadData(p11);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new ta4(this, 0), new eb3(this, 16), 0, 0, 0, 0, 0, 124, 0);
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new ta4(this, 0), new eb3(this, 16), 0, 0, 0, 0, 0, 124, 0);
        return;
    }
}
