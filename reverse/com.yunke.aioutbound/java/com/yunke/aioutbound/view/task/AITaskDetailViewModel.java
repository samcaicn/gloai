package com.yunke.aioutbound.view.task;
public final class AITaskDetailViewModel extends com.yunke.module_base.vm.BaseViewModel {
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
    public final androidx.lifecycle.MutableLiveData k;
    public final androidx.lifecycle.MutableLiveData l;
    public final androidx.lifecycle.MutableLiveData m;
    public final androidx.lifecycle.MutableLiveData n;
    public final androidx.lifecycle.MutableLiveData o;
    public String p;
    public String q;
    public java.util.List r;
    public java.util.List s;
    public java.util.List t;
    public int u;
    public final androidx.lifecycle.MutableLiveData v;
    public final androidx.lifecycle.MutableLiveData w;

    public AITaskDetailViewModel()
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
        this.k = new androidx.lifecycle.MutableLiveData();
        this.l = new androidx.lifecycle.MutableLiveData();
        new androidx.lifecycle.MutableLiveData();
        this.m = new androidx.lifecycle.MutableLiveData();
        this.n = new androidx.lifecycle.MutableLiveData();
        this.o = new androidx.lifecycle.MutableLiveData();
        this.p = "";
        this.v = new androidx.lifecycle.MutableLiveData();
        this.w = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final String b(com.yunke.aioutbound.view.task.AITaskDetailViewModel p1, String p2)
    {
        p1.getClass();
        if ((p2 != null) && (!kotlin.text.StringsKt.isBlank(p2))) {
            String v1_5 = kotlin.text.StringsKt.toDoubleOrNull(p2);
            if (v1_5 != null) {
                return com.yunke.lib_common.util.DateUtil.INSTANCE.timeStampToDate(Long.valueOf(((long) v1_5.doubleValue())), new String[] {"yyyy-MM-dd HH:mm:ss"}));
            }
        }
        return p2;
    }

    public final void c(android.content.Context p13, String p14)
    {
        p13.getClass();
        p14.getClass();
        super.loadData(p13);
        this.p = p14;
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new r0(0, this, p14, 0), 2, 0);
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new q0(this, 0), 2, 0);
        return;
    }

    public final void d(String p11, java.util.List p12, java.util.List p13, java.util.List p14, int p15, boolean p16)
    {
        this.q = p11;
        this.s = p12;
        this.r = p13;
        this.t = p14;
        this.u = p15;
        if (p16) {
            this.getShowLoading().postValue(0);
            this.setPageNum(1);
        }
        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(this), kotlinx.coroutines.Dispatchers.getIO(), 0, new t0(this, p11, p12, p13, p14, p16, 0), 2, 0);
        return;
    }

    public final void e(String p14, kotlin.jvm.functions.Function1 p15)
    {
        p14.getClass();
        int v0_1 = com.yunke.module_api.bean.TaskStatusEnum.START.getType();
        i0 v1_1 = new i0(0, p15);
        com.yunke.module_base.vm.BaseViewModel.httpRequest$default(this, new w0(v0_1, p14, 0), new k0(this, v1_1, 0), new k0(this, v1_1, 1), 0, 0, 0, 0, 48, 0);
        return;
    }

    public final void loadMoreData()
    {
        super.loadMoreData();
        this.d(this.q, this.s, this.r, this.t, this.u, 0);
        return;
    }
}
