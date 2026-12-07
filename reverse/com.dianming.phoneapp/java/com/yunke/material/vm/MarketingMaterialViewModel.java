package com.yunke.material.vm;
public final class MarketingMaterialViewModel extends com.yunke.material.base.base.BaseViewModel {
    private final com.yunke.material.MaterialMutableLiveDataStatus a;
    private final androidx.lifecycle.MutableLiveData b;
    private int c;
    private int d;
    private String e;
    private int f;
    private int g;

    public MarketingMaterialViewModel()
    {
        this.a = new com.yunke.material.MaterialMutableLiveDataStatus();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.d = 2;
        this.e = "";
        this.f = 1;
        this.g = 10;
        return;
    }

    public static synthetic void g(com.yunke.material.vm.MarketingMaterialViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.f(p1);
        return;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.b;
    }

    public final com.yunke.material.MaterialMutableLiveDataStatus c()
    {
        return this.a;
    }

    public final int d()
    {
        return this.d;
    }

    public final int e()
    {
        return this.c;
    }

    public void extras(android.os.Bundle p2)
    {
        super.extras(p2);
        if (p2 != null) {
            this.c = p2.getInt("type");
            this.d = p2.getInt("materialType");
            this.e = "";
        }
        return;
    }

    public final void f(boolean p3)
    {
        if (p3 == null) {
            this.f = (this.f + 1);
        } else {
            this.f = 1;
        }
        this.a.setStart();
        com.yunke.common.net.d.with().D(new com.yunke.common.net.request.material.RequestMaterialBody().pageNum(this.f).pageSize(this.g).type(this.c).materialType(Integer.valueOf(this.d)).labels(this.e)).enqueue(new com.yunke.material.vm.MarketingMaterialViewModel$loadMaterialData$1(this));
        return;
    }

    public final int getPageNum()
    {
        return this.f;
    }

    public final int getPageSize()
    {
        return this.g;
    }

    public final void h(int p3)
    {
        com.yunke.common.net.d.with().t0(new com.yunke.common.net.entity.PublishLabelGroupEntity().type(p3)).enqueue(new com.yunke.material.vm.MarketingMaterialViewModel$loadMaterialLabels$1(this));
        return;
    }

    public final void i(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.e = p3;
        com.yunke.material.vm.MarketingMaterialViewModel.g(this, 0, 1, 0);
        return;
    }

    public final void j(int p1)
    {
        this.d = p1;
        return;
    }

    public final void k(int p1)
    {
        this.c = p1;
        return;
    }

    public final void setPageNum(int p1)
    {
        this.f = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.g = p1;
        return;
    }
}
