package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AiCustomerProfileInfoViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int b = 8;
    private final androidx.lifecycle.MutableLiveData a;

    static AiCustomerProfileInfoViewModel()
    {
        return;
    }

    public AiCustomerProfileInfoViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final void a(int p3)
    {
        if (p3 > null) {
            com.yunke.common.net.d.witchNewWxz().y2(new com.yunke.common.net.request.ProfileIdBody().profileId(p3)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileInfoViewModel$getInfo$1(this));
            return;
        } else {
            return;
        }
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.a;
    }
}
