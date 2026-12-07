package com.yunke.aioutbound.view.pay;
public final class PersonalRechargeViewModel extends com.yunke.aioutbound.view.pay.BaseRechargeViewModel {
    public final androidx.lifecycle.MutableLiveData i;
    public final androidx.lifecycle.MutableLiveData j;
    public final androidx.lifecycle.MutableLiveData k;
    public final androidx.lifecycle.MutableLiveData l;

    public PersonalRechargeViewModel()
    {
        this.i = new androidx.lifecycle.MutableLiveData();
        this.j = new androidx.lifecycle.MutableLiveData();
        this.k = new androidx.lifecycle.MutableLiveData();
        this.l = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void loadData(android.content.Context p11)
    {
        p11.getClass();
        super.loadData(p11);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new oa3(2, 0), new co(3, this), 0, 1, 0, 0, 1, 52, 0);
        return;
    }
}
