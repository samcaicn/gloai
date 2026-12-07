package com.yunke.material.vm;
public final class IndividualMaterialSearchViewModel extends com.yunke.material.base.base.BaseViewModel {
    private androidx.lifecycle.MutableLiveData a;
    private final com.yunke.material.MaterialMutableLiveDataStatus b;
    private int c;
    private int d;
    private String e;

    public IndividualMaterialSearchViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new com.yunke.material.MaterialMutableLiveDataStatus();
        this.c = 1;
        this.d = 10;
        this.e = "";
        this.a.setValue(Integer.valueOf(0));
        this.e = "";
        return;
    }

    public static synthetic void e(com.yunke.material.vm.IndividualMaterialSearchViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.d(p1);
        return;
    }

    public final com.yunke.material.MaterialMutableLiveDataStatus b()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.a;
    }

    public final void d(boolean p4)
    {
        if (p4 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        this.b.setStart();
        retrofit2.Call v4_5 = com.yunke.common.net.d.with();
        String v1_1 = new com.yunke.common.net.request.material.RequestMaterialBody();
        int v2_2 = ((Integer) this.a.getValue());
        if (v2_2 == 0) {
            v2_2 = Integer.valueOf(0);
        }
        v4_5.W(v1_1.type(v2_2.intValue()).materialType(Integer.valueOf(1)).pageNum(this.c).pageSize(this.d).content(this.e)).enqueue(new com.yunke.material.vm.IndividualMaterialSearchViewModel$loadIndividualMaterialData$1(this));
        return;
    }

    public final void f(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void g(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "text");
        this.e = p3;
        com.yunke.material.vm.IndividualMaterialSearchViewModel.e(this, 0, 1, 0);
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

    public final void h(int p2)
    {
        this.a.setValue(Integer.valueOf(p2));
        return;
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
