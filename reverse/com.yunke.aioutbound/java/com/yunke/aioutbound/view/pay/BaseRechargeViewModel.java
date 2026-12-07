package com.yunke.aioutbound.view.pay;
public class BaseRechargeViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public com.yunke.module_api.bean.CompanyBalanceBean f;
    public String g;
    public en3 h;

    public BaseRechargeViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.g = "";
        return;
    }

    public final void b(String p11)
    {
        String v2 = 0;
        androidx.lifecycle.MutableLiveData v11_7 = android.net.Uri.encode(p11);
        com.yunke.module_base.view.activity.bean.TipMsgBean v3_5 = new StringBuilder("alipays://platformapi/startapp?appId=20000067&url=");
        v3_5.append(v11_7);
        androidx.lifecycle.MutableLiveData v11_9 = v3_5.toString();
        StringBuilder v1_1 = android.net.Uri.parse(v11_9);
        com.yunke.module_base.view.activity.bean.TipMsgBean v3_0 = this.getTAG();
        v3_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v3_0, "aliPay=".concat(v11_9));
        androidx.lifecycle.MutableLiveData v11_3 = new android.content.Intent("android.intent.action.VIEW", v1_1);
        v11_3.addFlags(268435456);
        int v0_3 = this.getContext();
        if (v0_3 != 0) {
            v0_3.startActivity(v11_3);
        }
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new io(this, 0), 2, 0);
        return;
    }

    public final void c()
    {
        int v0_0 = this.h;
        if (v0_0 != 0) {
            v0_0.e();
        }
        this.h = 0;
        return;
    }

    public void loadData(android.content.Context p11)
    {
        p11.getClass();
        super.loadData(p11);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new go(2, 0), new j0(this, 7), 0, 0, 0, 0, 0, 124, 0);
        java.util.ArrayList v10_1 = new java.util.ArrayList;
        v10_1();
        v10_1.add(new lc(10));
        v10_1.add(new lc(20));
        v10_1.add(new lc(50));
        v10_1.add(new lc(100));
        v10_1.add(new lc(200));
        v10_1.add(new lc(500));
        this.a.postValue(v10_1);
        return;
    }

    public final void onCleared()
    {
        this.c();
        super.onCleared();
        return;
    }
}
