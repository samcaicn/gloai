package com.yunke.aioutbound.view.main.customer.sea;
public final class SeaCustomerViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final java.util.ArrayList c;
    public Long d;
    public final java.util.HashMap e;

    public SeaCustomerViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new java.util.ArrayList();
        this.e = new java.util.HashMap();
        return;
    }

    public final void b(long p11)
    {
        h14 v3_0 = this.c;
        boolean v4_0 = v3_0.size();
        int v5_0 = 0;
        while (v5_0 < v4_0) {
            int v7_2 = v3_0.get(v5_0);
            v5_0++;
            int v8_2 = ((com.yunke.module_api.bean.SeaAuthBean) v7_2).getId();
            if ((v8_2 != 0) && (v8_2.longValue() == p11)) {
            }
            int v7_0 = ((com.yunke.module_api.bean.SeaAuthBean) v7_2);
            if (v7_0 != 0) {
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new j14(p11, this, 0), new l70(this, v7_0, p11), new h14(this, 2), this.isRefresh(), 0, 0, 0, 112, 0);
                return;
            } else {
                return;
            }
        }
        v7_2 = 0;
    }

    public final void c()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.ArrayList v1 = this.c;
        int v2 = v1.size();
        int v4 = 0;
        while (v4 < v2) {
            java.util.Iterator v5_0 = v1.get(v4);
            v4++;
            java.util.Iterator v5_1 = ((com.yunke.module_api.bean.SeaAuthBean) v5_0);
            com.yunke.module_api.bean.CustomersBean v6_0 = v5_1.getId();
            if (v6_0 != null) {
                com.yunke.module_api.bean.CustomersBean v6_4;
                long v7 = v6_0.longValue();
                k14 v9_0 = v5_1.getCustomerList();
                com.yunke.module_api.bean.CustomersBean v6_2 = ((Integer) this.e.get(v6_0));
                if (v6_2 == null) {
                    if (v9_0 == null) {
                        v6_2 = 0;
                    } else {
                        v6_2 = Integer.valueOf(v9_0.size());
                    }
                    if (v6_2 == null) {
                        v6_4 = 0;
                    } else {
                        v6_4 = v6_2.intValue();
                    }
                }
                v0_1.add(new l14(v5_1, v6_4));
                if ((v5_1.isUnfold()) && (v9_0 != null)) {
                    java.util.Iterator v5_3 = ((Iterable) v9_0).iterator();
                    while (v5_3.hasNext()) {
                        v0_1.add(new k14(((com.yunke.module_api.bean.CustomersBean) v5_3.next()), v7));
                    }
                }
            }
        }
        this.a.postValue(v0_1);
        return;
    }

    public final void loadData(android.content.Context p13)
    {
        p13.getClass();
        super.loadData(p13);
        this.d = 0;
        this.b.postValue(Boolean.FALSE);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new i14(2, 0), new h14(this, 0), new h14(this, 1), 1, 0, 0, 0, 112, 0);
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        long v0_0 = this.d;
        if (v0_0 != 0) {
            this.b(v0_0.longValue());
            return;
        } else {
            this.getLoadMoreLiveData().postValue(Boolean.FALSE);
            return;
        }
    }
}
