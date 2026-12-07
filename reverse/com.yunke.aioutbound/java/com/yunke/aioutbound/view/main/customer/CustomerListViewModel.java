package com.yunke.aioutbound.view.main.customer;
public final class CustomerListViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public String b;
    public long c;
    public String d;

    public CustomerListViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.d = "";
        return;
    }

    public static final void b(com.yunke.aioutbound.view.main.customer.CustomerListViewModel p5, java.util.ArrayList p6, java.util.List p7)
    {
        p5.getClass();
        if ((p7 != null) && ((((java.util.Collection) p7).isEmpty() ^ 1) == 1)) {
            java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p7)));
            java.util.Iterator v7_1 = ((Iterable) p7).iterator();
            while (v7_1.hasNext()) {
                int v2 = 0;
                int v1_8;
                int v1_4 = com.yunke.lib_common.util.GSonUtil.toJson(((com.yunke.module_db.bean.CustomerDbBean) v7_1.next()));
                if ((v1_4 == 0) || (v1_4.length() <= 0)) {
                    int v1_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                    int v1_11 = kotlin.Result.exceptionOrNull-impl(v1_6);
                    if (v1_11 != 0) {
                        String v3_2 = p5.getTAG();
                        v3_2.getClass();
                        ec4.n("dbToBean: ", v1_11.getMessage(), v3_2);
                    }
                    v1_8 = 0;
                    if (v1_8 != 0) {
                        p6.add(v1_8);
                        v2 = v1_8;
                    }
                    v0_1.add(v2);
                } else {
                    v1_8 = ((com.yunke.module_api.bean.CustomerListBean) com.yunke.lib_common.util.GSonUtil.fromJson(v1_4, com.yunke.module_api.bean.CustomerListBean));
                }
            }
        }
        return;
    }

    public final void c()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new mw0(this, 0), 2, 0);
        return;
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        this.c();
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        this.c();
        return;
    }
}
