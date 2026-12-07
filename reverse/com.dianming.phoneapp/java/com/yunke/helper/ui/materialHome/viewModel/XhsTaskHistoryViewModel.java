package com.yunke.helper.ui.materialHome.viewModel;
public final class XhsTaskHistoryViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private int b;
    private int c;

    static XhsTaskHistoryViewModel()
    {
        return;
    }

    public XhsTaskHistoryViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = 1;
        this.c = 5;
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.a(p1, p2);
        return;
    }

    public final void a(String p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "taskKey");
        if (p3 == null) {
            this.b = (this.b + 1);
        } else {
            this.b = 1;
        }
        com.yunke.common.net.d.with().B0(new com.yunke.common.net.request.AssociatedBody().setTaskKey(p2).setPageNum(this.b).setPageSize(this.c)).enqueue(new com.yunke.helper.ui.materialHome.viewModel.XhsTaskHistoryViewModel$getData$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.a;
    }

    public final int getPageNum()
    {
        return this.b;
    }

    public final int getPageSize()
    {
        return this.c;
    }

    public final void setPageNum(int p1)
    {
        this.b = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.c = p1;
        return;
    }
}
