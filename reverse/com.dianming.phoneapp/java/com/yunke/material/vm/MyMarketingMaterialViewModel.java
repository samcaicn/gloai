package com.yunke.material.vm;
public final class MyMarketingMaterialViewModel extends com.yunke.material.base.base.BaseViewModel {
    private final com.yunke.material.MaterialMutableLiveDataStatus a;
    private final androidx.lifecycle.MutableLiveData b;
    private int c;
    private int d;
    private int e;

    public MyMarketingMaterialViewModel()
    {
        this.a = new com.yunke.material.MaterialMutableLiveDataStatus();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.d = 1;
        this.e = 10;
        return;
    }

    public static synthetic void g(com.yunke.material.vm.MyMarketingMaterialViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.f(p1);
        return;
    }

    public final void b(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        com.yunke.common.net.d.with().f0(new com.yunke.common.net.request.material.TransmitMaterialBody().id(p3)).enqueue(new com.yunke.material.vm.MyMarketingMaterialViewModel$deleteMaterial$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.b;
    }

    public final com.yunke.material.MaterialMutableLiveDataStatus d()
    {
        return this.a;
    }

    public final int e()
    {
        return this.c;
    }

    public final void f(boolean p3)
    {
        if (p3 == null) {
            this.d = (this.d + 1);
        } else {
            this.d = 1;
        }
        this.a.setStart();
        com.yunke.common.net.d.with().i0(new com.yunke.common.net.request.material.RequestMaterialBody().pageNum(this.d).pageSize(this.e).createUserId(com.yunke.material.f0.b().c().f())).enqueue(new com.yunke.material.vm.MyMarketingMaterialViewModel$loadMaterialData$1(this));
        return;
    }

    public final int getPageNum()
    {
        return this.d;
    }

    public final int getPageSize()
    {
        return this.e;
    }

    public final void h(int p1)
    {
        this.c = p1;
        return;
    }

    public final void setPageNum(int p1)
    {
        this.d = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.e = p1;
        return;
    }
}
