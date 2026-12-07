package com.yunke.helper.ui.mine.viewmodel;
public final class InviteFriendViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int f = 8;
    private androidx.lifecycle.MutableLiveData a;
    private androidx.lifecycle.MutableLiveData b;
    private androidx.lifecycle.MutableLiveData c;
    private int d;
    private int e;

    static InviteFriendViewModel()
    {
        return;
    }

    public InviteFriendViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.e = 5;
        this.f();
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.b(p1);
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.c;
    }

    public final void b(boolean p3)
    {
        if (p3 == null) {
            this.d = (this.d + 1);
        } else {
            this.d = 1;
        }
        com.yunke.common.net.d.witchNewWxz().M(new com.yunke.common.net.request.PagingBody().pageSize(this.e).pageNum(this.d)).enqueue(new com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel$getInviteList$1(this));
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

    public final void f()
    {
        com.yunke.common.net.d.witchNewWxz().t().enqueue(new com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel$getUrl$1(this));
        return;
    }

    public final void g(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final int getPageNum()
    {
        return this.d;
    }

    public final int getPageSize()
    {
        return this.e;
    }

    public final void h(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void i(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void setPageNum(int p1)
    {
        this.d = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.e = p1;
        return;
    }
}
