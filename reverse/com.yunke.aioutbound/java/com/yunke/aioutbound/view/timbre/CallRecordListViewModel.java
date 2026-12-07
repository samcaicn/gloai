package com.yunke.aioutbound.view.timbre;
public final class CallRecordListViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public String b;

    public CallRecordListViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b()
    {
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new i50(this, 0), new h50(this, 0), new h50(this, 1), this.isRefresh(), 0, 0, 0, 112, 0);
        return;
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        this.b();
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        this.b();
        return;
    }
}
