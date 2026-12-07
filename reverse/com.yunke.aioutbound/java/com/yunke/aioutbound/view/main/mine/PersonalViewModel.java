package com.yunke.aioutbound.view.main.mine;
public final class PersonalViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;

    public PersonalViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void b()
    {
        int v0_2 = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
        int v1_1 = this.getTAG();
        v1_1.getClass();
        String v2_2 = new StringBuilder("getPersonalList userId=");
        v2_2.append(v0_2);
        com.yunke.lib_common.util.LogUtil.w(v1_1, v2_2.toString());
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new ab3(v0_2, 0), new za3(this, 0), new za3(this, 1), 0, 0, 0, 0, 120, 0);
        return;
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        this.b();
        return;
    }
}
