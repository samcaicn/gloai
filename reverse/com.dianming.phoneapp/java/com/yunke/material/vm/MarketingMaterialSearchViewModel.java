package com.yunke.material.vm;
public final class MarketingMaterialSearchViewModel extends com.yunke.material.base.base.BaseViewModel {
    private final com.yunke.material.MaterialMutableLiveDataStatus a;
    private int b;
    private int c;
    private int d;
    private String e;

    public MarketingMaterialSearchViewModel()
    {
        this.a = new com.yunke.material.MaterialMutableLiveDataStatus();
        this.b = 2;
        this.c = 1;
        this.d = 10;
        this.e = "";
        return;
    }

    public static synthetic void e(com.yunke.material.vm.MarketingMaterialSearchViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.d(p1);
        return;
    }

    public final com.yunke.material.MaterialMutableLiveDataStatus b()
    {
        return this.a;
    }

    public final int c()
    {
        return this.b;
    }

    public final void d(boolean p3)
    {
        if (p3 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        this.a.setStart();
        com.yunke.common.net.d.with().D(new com.yunke.common.net.request.material.RequestMaterialBody().pageNum(this.c).pageSize(this.d).materialType(Integer.valueOf(this.b)).content(this.e)).enqueue(new com.yunke.material.vm.MarketingMaterialSearchViewModel$loadArticleData$1(this));
        return;
    }

    public void extras(android.os.Bundle p2)
    {
        super.extras(p2);
        if (p2 != null) {
            this.b = p2.getInt("materialType");
            this.e = "";
        }
        return;
    }

    public final void f(int p1)
    {
        this.b = p1;
        return;
    }

    public final void g(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        this.e = p3;
        com.yunke.material.vm.MarketingMaterialSearchViewModel.e(this, 0, 1, 0);
        return;
    }

    public final int getPageNum()
    {
        return this.c;
    }

    public final int getPageSize()
    {
        return this.d;
    }

    public final void setPageNum(int p1)
    {
        this.c = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.d = p1;
        return;
    }
}
