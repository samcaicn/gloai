package com.yunke.helper.ui.materialHome.aiWork.viewModel;
public final class AiCustomerProfileHistoryViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private final androidx.lifecycle.MutableLiveData a;
    private int b;
    private int c;

    static AiCustomerProfileHistoryViewModel()
    {
        return;
    }

    public AiCustomerProfileHistoryViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = 1;
        this.c = 5;
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileHistoryViewModel p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.a(p1, p2);
        return;
    }

    public final void a(String p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "wxid");
        if (p4 == null) {
            this.b = (this.b + 1);
        } else {
            this.b = 1;
        }
        com.yunke.common.net.d.witchNewWxz().y(new com.yunke.common.net.request.AiAnalysisBody().pageSize(this.c).pageNum(this.b).cusWxId(p3)).enqueue(new com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileHistoryViewModel$getHistoryList$1(this));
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
