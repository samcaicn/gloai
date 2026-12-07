package com.yunke.material.vm;
public final class IndividualMaterialViewModel extends com.yunke.material.base.base.BaseViewModel {
    private int a;
    private final com.yunke.material.MaterialMutableLiveDataStatus b;
    private int c;
    private int d;
    private final androidx.lifecycle.MutableLiveData e;
    private String f;

    public IndividualMaterialViewModel()
    {
        this.a = 1;
        this.b = new com.yunke.material.MaterialMutableLiveDataStatus();
        this.c = 1;
        this.d = 10;
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = "";
        return;
    }

    public static synthetic void f(com.yunke.material.vm.IndividualMaterialViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.e(p1);
        return;
    }

    public final com.yunke.material.MaterialMutableLiveDataStatus b()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.e;
    }

    public final int d()
    {
        return this.a;
    }

    public final void e(boolean p4)
    {
        if (p4 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        this.b.setStart();
        com.yunke.common.net.d.with().W(new com.yunke.common.net.request.material.RequestMaterialBody().type(this.a).materialType(Integer.valueOf(1)).pageNum(this.c).pageSize(this.d).groupId(this.f)).enqueue(new com.yunke.material.vm.IndividualMaterialViewModel$loadIndividualMaterialData$1(this));
        return;
    }

    public void extras(android.os.Bundle p2)
    {
        super.extras(p2);
        if (p2 != null) {
            this.a = p2.getInt("type");
            this.f = "";
        }
        return;
    }

    public final void g()
    {
        com.yunke.common.net.d.with().i(new com.yunke.common.net.request.EmptyBody()).enqueue(new com.yunke.material.vm.IndividualMaterialViewModel$loadLabelGroup$1(this));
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

    public final void h(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.f = p3;
        com.yunke.material.vm.IndividualMaterialViewModel.f(this, 0, 1, 0);
        return;
    }

    public final void i(int p1)
    {
        this.a = p1;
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
