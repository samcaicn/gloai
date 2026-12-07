package com.yunke.helper.ui.mine.viewmodel;
public final class InvitingFriendsMoneyRecordsViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int d = 8;
    private int a;
    private int b;
    private androidx.lifecycle.MutableLiveData c;

    static InvitingFriendsMoneyRecordsViewModel()
    {
        return;
    }

    public InvitingFriendsMoneyRecordsViewModel()
    {
        this.b = 10;
        this.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void b(com.yunke.helper.ui.mine.viewmodel.InvitingFriendsMoneyRecordsViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.a(p1);
        return;
    }

    public final void a(boolean p3)
    {
        if (p3 == null) {
            this.a = (this.a + 1);
        } else {
            this.a = 1;
        }
        com.yunke.common.net.d.witchNewWxz().Z(new com.yunke.common.net.request.PagingBody().pageNum(this.a).pageSize(this.b)).enqueue(new com.yunke.helper.ui.mine.viewmodel.InvitingFriendsMoneyRecordsViewModel$getMoneyRecords$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.c;
    }

    public final void d(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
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
