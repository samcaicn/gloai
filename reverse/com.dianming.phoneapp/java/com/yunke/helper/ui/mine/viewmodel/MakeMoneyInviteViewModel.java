package com.yunke.helper.ui.mine.viewmodel;
public final class MakeMoneyInviteViewModel extends com.yunke.helper.ui.base.BaseViewModel {
    public static final int f = 8;
    private androidx.lifecycle.MutableLiveData a;
    private androidx.lifecycle.MutableLiveData b;
    private androidx.lifecycle.MutableLiveData c;
    private String d;
    private androidx.lifecycle.MutableLiveData e;

    static MakeMoneyInviteViewModel()
    {
        return;
    }

    public MakeMoneyInviteViewModel()
    {
        this.a = new androidx.lifecycle.MutableLiveData();
        this.b = new androidx.lifecycle.MutableLiveData();
        this.c = new androidx.lifecycle.MutableLiveData();
        this.d = "";
        this.e = new androidx.lifecycle.MutableLiveData();
        this.g();
        this.i();
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData b()
    {
        return this.b;
    }

    public final void c()
    {
        com.yunke.common.net.d.witchNewWxz().F().enqueue(new com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel$getInviteRank$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.a;
    }

    public final void e(boolean p3)
    {
        com.yunke.common.net.d.witchNewWxz().c0(new com.yunke.common.net.request.InvitationInfoBody().open(p3).pageNum(1).pageSize(5)).enqueue(new com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel$getInviteRecord$1(this));
        return;
    }

    public final String f()
    {
        return this.d;
    }

    public final void g()
    {
        com.yunke.common.net.d.witchNewWxz().t().enqueue(new com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel$getShareUrl$1(this));
        return;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.c;
    }

    public final void i()
    {
        com.yunke.common.net.d.witchNewWxz().Z1().enqueue(new com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel$getWallet$1(this));
        return;
    }

    public final void j(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.e = p2;
        return;
    }

    public final void k(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.b = p2;
        return;
    }

    public final void l(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.a = p2;
        return;
    }

    public final void m(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    public final void n(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }
}
