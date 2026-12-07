package com.yunke.helper.ui.materialHome.viewModel;
public final class MaterialHomeSearchViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int f = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private final com.yunke.helper.utils.MutableLiveDataStatus b;
    private int c;
    private int d;
    private String e;

    static MaterialHomeSearchViewModel()
    {
        return;
    }

    public MaterialHomeSearchViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new com.yunke.helper.utils.MutableLiveDataStatus();
        this.c = 1;
        this.d = 10;
        this.e = "";
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel p0, boolean p1, String p2, int p3, Object p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 1;
        }
        p0.d(p1, p2);
        return;
    }

    public final void a()
    {
        com.yunke.common.net.d.witchNewWxz().a(new com.yunke.common.net.request.material.NameBody().setName("")).enqueue(new com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel$getGroupName$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.a;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus c()
    {
        return this.b;
    }

    public final void d(boolean p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        if (!android.text.TextUtils.isEmpty(this.e)) {
            if (p2 == null) {
                this.c = (this.c + 1);
            } else {
                this.c = 1;
            }
            this.b.setStart();
            com.yunke.common.net.d.witchNewWxz().N2(new com.yunke.common.net.request.MaterialListBody().setGroupId(p3).setName(this.e).setPageNum(this.c).setPageSize(this.d)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.MaterialHomeSearchViewModel$searchMaterial$1(this));
            return;
        } else {
            return;
        }
    }

    public final void f(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "id");
        this.e = p2;
        this.d(1, p3);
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
