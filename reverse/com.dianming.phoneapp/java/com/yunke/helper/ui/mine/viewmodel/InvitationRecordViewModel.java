package com.yunke.helper.ui.mine.viewmodel;
public final class InvitationRecordViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int e = 8;
    private androidx.lifecycle.MutableLiveData a;
    private androidx.lifecycle.MutableLiveData b;
    private int c;
    private int d;

    static InvitationRecordViewModel()
    {
        return;
    }

    public InvitationRecordViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.d = 5;
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel p0, boolean p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.d(p1, p2);
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.b;
    }

    public final void b()
    {
        com.yunke.common.net.d.witchNewWxz().t().enqueue(new com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel$getInviteInfo$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.a;
    }

    public final void d(boolean p2, boolean p3)
    {
        if (p3 == null) {
            this.c = (this.c + 1);
        } else {
            this.c = 1;
        }
        com.yunke.common.net.d.witchNewWxz().c0(new com.yunke.common.net.request.InvitationInfoBody().open(p2).pageNum(this.c).pageSize(this.d)).enqueue(new com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel$getInviteRecord$1(this));
        return;
    }

    public final void f(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void g(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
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
