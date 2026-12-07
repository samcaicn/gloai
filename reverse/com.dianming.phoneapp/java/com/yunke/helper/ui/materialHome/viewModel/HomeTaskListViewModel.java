package com.yunke.helper.ui.materialHome.viewModel;
public final class HomeTaskListViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int e = 8;
    private int a;
    private int b;
    private int c;
    private final androidx.lifecycle.MutableLiveData d;

    static HomeTaskListViewModel()
    {
        return;
    }

    public HomeTaskListViewModel()
    {
        this.a = 1;
        this.b = 10;
        this.c = -1;
        this.d = new androidx.lifecycle.MutableLiveData();
        this.c = -1;
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.d(p1);
        return;
    }

    public final com.yunke.common.net.request.TaskNewBody a()
    {
        com.yunke.common.net.request.TaskNewBody v0_3 = new com.yunke.common.net.request.TaskNewBody().pageNum(Integer.valueOf(this.a)).pageSize(Integer.valueOf(this.b)).isPageAble(Integer.valueOf(1));
        String v2_1 = this.c;
        if (v2_1 == null) {
            v0_3.queryStatus(0).doStatus(0);
        } else {
            if (v2_1 == 1) {
                v0_3.queryStatus(0).doStatus("1").taskStatus("2");
            } else {
                if (v2_1 == 2) {
                    v0_3.queryStatus(0).taskStatus("1");
                } else {
                    if (v2_1 == 3) {
                        v0_3.queryStatus(0).doStatus("3");
                    } else {
                        if (v2_1 == 4) {
                            v0_3.queryStatus(0).doStatus("-1").taskStatus("2");
                        }
                    }
                }
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "body");
        return v0_3;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.d;
    }

    public final int c()
    {
        return this.c;
    }

    public final void d(boolean p2)
    {
        if (p2 == null) {
            this.a = (this.a + 1);
        } else {
            this.a = 1;
        }
        com.yunke.common.net.d.with().b0(this.a()).enqueue(new com.yunke.helper.ui.materialHome.viewModel.HomeTaskListViewModel$loadTask$1(this));
        return;
    }

    public final void f(int p1)
    {
        this.c = p1;
        return;
    }

    public final void g(int p1)
    {
        this.c = p1;
        return;
    }

    public final int getPageNum()
    {
        return this.a;
    }

    public final int getPageSize()
    {
        return this.b;
    }

    public final void setPageNum(int p1)
    {
        this.a = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.b = p1;
        return;
    }
}
