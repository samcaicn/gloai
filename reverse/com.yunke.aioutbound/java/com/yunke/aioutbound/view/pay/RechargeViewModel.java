package com.yunke.aioutbound.view.pay;
public final class RechargeViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public final androidx.lifecycle.MutableLiveData i;
    public final androidx.lifecycle.MutableLiveData j;
    public String k;
    public en3 l;

    public RechargeViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        this.i = new androidx.lifecycle.MutableLiveData();
        this.j = new androidx.lifecycle.MutableLiveData();
        this.k = "";
        return;
    }

    public final void b(String p8)
    {
        androidx.lifecycle.MutableLiveData v8_5 = android.net.Uri.encode(p8);
        int v2_3 = new StringBuilder("alipays://platformapi/startapp?appId=20000067&url=");
        v2_3.append(v8_5);
        androidx.lifecycle.MutableLiveData v8_10 = v2_3.toString();
        int v1_1 = android.net.Uri.parse(v8_10);
        int v2_0 = this.getTAG();
        v2_0.getClass();
        com.yunke.lib_common.util.LogUtil.w(v2_0, "aliPay=".concat(v8_10));
        androidx.lifecycle.MutableLiveData v8_3 = new android.content.Intent("android.intent.action.VIEW", v1_1);
        v8_3.addFlags(268435456);
        com.yunke.module_base.view.activity.bean.TipMsgBean v0_3 = this.getContext();
        if (v0_3 != null) {
            v0_3.startActivity(v8_3);
        }
        this.h.postValue(Boolean.TRUE);
        return;
    }

    public final void c()
    {
        int v0_0 = this.l;
        if (v0_0 != 0) {
            v0_0.e();
        }
        this.l = 0;
        return;
    }

    public final void loadData(android.content.Context p13)
    {
        p13.getClass();
        this = super.loadData(p13);
        String v11 = 0;
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new or3(2, 0), new mr3(this, 0), 0, 0, 0, 0, 0, 124, 0);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new sr3(2, 0), new mr3(this, 1), 0, 0, 0, 0, 0, 124, 0);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new pr3(2, 0), new mr3(this, 2), 0, 0, 0, 0, 1, 60, 0);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new qr3(2, 0), new mr3(this, 3), 0, 0, 0, 0, 1, 60, 0);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new rr3(2, 0), new mr3(this, 4), 0, 0, 0, 0, 1, 60, 0);
        Object[] v1_13 = new java.util.ArrayList();
        v1_13.add(new lc(10));
        v1_13.add(new lc(20));
        v1_13.add(new lc(50));
        v1_13.add(new lc(100));
        v1_13.add(new lc(200));
        v1_13.add(new lc(500));
        this.d.postValue(v1_13);
        Object[] v1_15 = com.yunke.lib_http.account.AccountManage.INSTANCE;
        if (!v1_15.isPersonal()) {
            Object[] v1_16 = this.getTAG();
            v1_16.getClass();
            com.yunke.lib_common.util.LogUtil.w(v1_16, "loadRechargeAccountTip: 请求公司配置 personal_recharge_switch");
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new tr3(2, 0), new mr3(this, 8), new mr3(this, 9), 0, 0, 0, 0, 56, 0);
            return;
        } else {
            Object[] v1_0 = v1_15.getUserName();
            String v2_0 = "";
            if (v1_0 == null) {
                v1_0 = "";
            }
            if (v1_0.length() <= 0) {
                Object[] v1_1 = this.getContext();
                if (v1_1 != null) {
                    v11 = v1_1.getString(com.yunke.lib_common.R$string.recharge_to_personal_account_default);
                }
            } else {
                int v3_3 = this.getContext();
                if (v3_3 != 0) {
                    v11 = v3_3.getString(com.yunke.lib_common.R$string.recharge_to_personal_account, new Object[] {v1_0}));
                }
            }
            if (v11 != null) {
                v2_0 = v11;
            }
            this.g.postValue(v2_0);
            return;
        }
    }

    public final void onCleared()
    {
        this.c();
        super.onCleared();
        return;
    }
}
