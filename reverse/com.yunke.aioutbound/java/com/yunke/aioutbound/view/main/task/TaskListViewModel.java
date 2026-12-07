package com.yunke.aioutbound.view.main.task;
public final class TaskListViewModel extends com.yunke.module_base.vm.BaseViewModel {
    public final androidx.lifecycle.MutableLiveData a;
    public final androidx.lifecycle.MutableLiveData b;
    public final androidx.lifecycle.MutableLiveData c;
    public final androidx.lifecycle.MutableLiveData d;
    public final androidx.lifecycle.MutableLiveData e;
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public String h;
    public String i;
    public int j;
    public Integer k;
    public String l;

    public TaskListViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = new androidx.lifecycle.MutableLiveData();
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = "";
        this.i = "";
        this.l = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
        return;
    }

    public static String b(String p3)
    {
        return kotlin.text.StringsKt.trim(new kotlin.text.Regex("\\(.*?\\)").replace(kotlin.text.StringsKt.P(p3, "智能助手", ""), "")).toString();
    }

    public static void d(java.util.List p4)
    {
        if (p4 != null) {
            java.util.ArrayList v0_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(((Iterable) p4)));
            java.util.Iterator v4_2 = ((Iterable) p4).iterator();
            while (v4_2.hasNext()) {
                kotlin.Unit v1_1 = ((com.yunke.module_api.bean.TaskBean) v4_2.next());
                v1_1.setCreateDate(kotlin.text.StringsKt.i0(v1_1.getCreateTime(), " "));
                v0_1.add(kotlin.Unit.INSTANCE);
            }
        }
        return;
    }

    public final void c()
    {
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new xj4(this, 0), new sj4(this, 0), new sj4(this, 1), 0, 0, 0, 0, 120, 0);
        return;
    }

    public final void loadData(android.content.Context p2)
    {
        p2.getClass();
        super.loadData(p2);
        this.c.postValue(Boolean.TRUE);
        this.h = "";
        this.i = "";
        this.j = 0;
        this.l = com.yunke.lib_http.account.AccountManage.INSTANCE.getUserId();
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
