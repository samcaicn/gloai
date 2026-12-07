package com.yunke.aioutbound.view.main.customer;
public final class CustomerViewModel extends com.yunke.aioutbound.view.main.MainViewModel {
    public final androidx.lifecycle.MutableLiveData f;
    public final androidx.lifecycle.MutableLiveData g;
    public final androidx.lifecycle.MutableLiveData h;
    public final androidx.lifecycle.MutableLiveData i;
    public final androidx.lifecycle.MutableLiveData j;
    public final androidx.lifecycle.MutableLiveData k;
    public final androidx.lifecycle.MutableLiveData l;
    public final androidx.lifecycle.MutableLiveData m;
    public final java.util.ArrayList n;
    public boolean o;
    public final java.util.ArrayList p;
    public boolean q;

    public CustomerViewModel()
    {
        this.f = new androidx.lifecycle.MutableLiveData();
        this.g = new androidx.lifecycle.MutableLiveData();
        this.h = new androidx.lifecycle.MutableLiveData();
        this.i = new androidx.lifecycle.MutableLiveData();
        this.j = new androidx.lifecycle.MutableLiveData();
        this.k = new androidx.lifecycle.MutableLiveData();
        this.l = new androidx.lifecycle.MutableLiveData();
        this.m = new androidx.lifecycle.MutableLiveData();
        this.n = new java.util.ArrayList();
        this.p = new java.util.ArrayList();
        return;
    }

    public final void e(android.content.Context p11, boolean p12)
    {
        String v11_2;
        p11.getClass();
        this.setContext(p11);
        qx0 v1_1 = new qx0(2, 0);
        mx0 v2_1 = new mx0(this, p12, 0);
        mx0 v3_0 = new mx0(this, p12, 1);
        if (!p12) {
            v11_2 = "";
        } else {
            v11_2 = "加载中...";
        }
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, v1_1, v2_1, v3_0, p12, v11_2, 0, 0, 32, 0);
        return;
    }

    public final void f()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new tx0(this, 0), 2, 0);
        return;
    }

    public final void g()
    {
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new yx0(this, 0), 2, 0);
        return;
    }

    public final void h(android.content.Context p7, String p8, String p9)
    {
        p7.getClass();
        p8.getClass();
        if (!kotlin.text.StringsKt.isBlank(p8)) {
            q40.x(p7, p8, p9, 0, new qh(this, 8), 24);
            return;
        } else {
            this.getToastLd().postValue("号码为空，无法拨号");
            return;
        }
    }

    public final void loadData(android.content.Context p1)
    {
        p1.getClass();
        super.loadData(p1);
        this.g();
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        this.f();
        return;
    }
}
