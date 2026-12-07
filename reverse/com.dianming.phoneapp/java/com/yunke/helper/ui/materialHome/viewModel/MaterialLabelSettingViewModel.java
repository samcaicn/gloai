package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialLabelSettingViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int g = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final androidx.lifecycle.MutableLiveData b;
    private int c;
    private int d;
    private final androidx.lifecycle.MutableLiveData e;
    private final androidx.lifecycle.MutableLiveData f;

    static MaterialLabelSettingViewModel()
    {
        return;
    }

    public MaterialLabelSettingViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = 1;
        this.d = 10;
        this.e = new androidx.lifecycle.MutableLiveData();
        this.f = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.b(p1);
        return;
    }

    public static synthetic void g(com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.f(p1);
        return;
    }

    public final void a(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "name");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "label");
        com.yunke.common.net.d.witchNewWxz().p1(new com.yunke.common.net.request.MaterialLabelUpdateBody().name(p3).departments(p4)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel$addLabel$1(this));
        return;
    }

    public final void b(boolean p3)
    {
        if (p3 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        com.yunke.common.net.d.witchNewWxz().k(new com.yunke.common.net.request.MaterialLabelPagingBody().pageNum(this.c).pageSize(this.d)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel$getCompanyMaterialList$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.a;
    }

    public final void f(boolean p3)
    {
        if (p3 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        com.yunke.common.net.d.witchNewWxz().i1(new com.yunke.common.net.request.MaterialLabelPagingBody().pageNum(this.c).pageSize(this.d)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel$getPersonalMaterialList$1(this));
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

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.f;
    }

    public final void j(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        com.yunke.common.net.d.witchNewWxz().N0(new com.yunke.common.net.request.IdBody().id(p3)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel$labelDelete$1(this, p3));
        return;
    }

    public final void k(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "name");
        com.yunke.common.net.d.witchNewWxz().p1(new com.yunke.common.net.request.MaterialLabelUpdateBody().name(p4).id(p3)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.MaterialLabelSettingViewModel$updateLabel$1(p3, p4, this));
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
