package com.yunke.helper.ui.home.viewmodel;
public final class HomeAddressViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int k = 8;
    private final String b;
    private final boolean c;
    private long d;
    private boolean e;
    private androidx.lifecycle.LiveData f;
    private final androidx.lifecycle.LiveData g;
    private androidx.lifecycle.MutableLiveData h;
    private final androidx.lifecycle.MutableLiveData i;
    private final androidx.lifecycle.MutableLiveData j;

    static HomeAddressViewModel()
    {
        return;
    }

    public HomeAddressViewModel(android.app.Application p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "application");
        super(p3);
        androidx.lifecycle.MutableLiveData v3_9 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "getNotNullAPPUser().userId");
        super.b = v3_9;
        super.c = com.yunke.login.l0.A().x();
        com.yunke.repository.db.dao.WechatFriendInformationDao v0_3 = com.yunke.repository.db.AppDB.Companion;
        super.f = v0_3.get(super.getApplication()).getWechatFriendInformationDao().wechatFriendInformationQueryFriendsCount(v3_9);
        super.g = v0_3.get(super.getApplication()).getWechatFriendInformationDao().wechatFriendInformationStatistics(v3_9);
        super.h = new androidx.lifecycle.MutableLiveData();
        super.i = new androidx.lifecycle.MutableLiveData();
        super.j = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public final boolean a()
    {
        return this.c;
    }

    public final androidx.lifecycle.LiveData b()
    {
        return this.f;
    }

    public final androidx.lifecycle.LiveData c()
    {
        return this.g;
    }

    public final long d()
    {
        return this.d;
    }

    public final androidx.lifecycle.MutableLiveData e()
    {
        return this.h;
    }

    public final boolean f()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData g()
    {
        return this.j;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.i;
    }

    public final String i()
    {
        return this.b;
    }

    public final void j(boolean p7)
    {
        int v2_1;
        com.yunke.util.LogUtils.a.c("-----getWeChatFriendsgetWeChatFriendsgetWeChatFriends");
        retrofit2.Call v0_2 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel$getWeChatFriends$2 v1_4 = new com.yunke.repository.body.GetWeChatFriendsBody();
        int v2_3 = Integer.valueOf(1);
        v1_4.setPageNum(v2_3);
        v1_4.setPageSize(v2_3);
        int v2_0 = this.d;
        if (v2_0 <= 0) {
            v2_1 = 0;
        } else {
            v2_1 = Long.valueOf(v2_0);
        }
        v1_4.setStartTime(v2_1);
        v0_2.D0(v1_4).enqueue(new com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel$getWeChatFriends$2(this, p7));
        return;
    }

    public final void k()
    {
        androidx.lifecycle.MutableLiveData v0 = this.h;
        java.util.ArrayList v1_1 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelQueryStartLabelCount(this.b);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_1, "null cannot be cast to non-null type java.util.ArrayList<com.yunke.repository.db.table.WechatFriendLabelCountModel>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yunke.repository.db.table.WechatFriendLabelCountModel> }");
        v0.setValue(((java.util.ArrayList) v1_1));
        return;
    }

    public final void l()
    {
        com.yunke.util.LogUtils.a.c("------加载标签");
        com.yunke.common.net.d.witchNewWxz().E1().enqueue(new com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel$loadProgressAndResult$1());
        return;
    }

    public final void m(androidx.lifecycle.LiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final void n(long p1)
    {
        this.d = p1;
        return;
    }

    public final void o(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }

    public final void p(boolean p1)
    {
        this.e = p1;
        return;
    }

    public final void q(boolean p3)
    {
        if (com.yunke.common.net.PrivateDomainAddress.a.a()) {
            if (!this.c) {
                this.j(p3);
                return;
            } else {
                this.e = 0;
                com.yunke.common.net.d.witchNewWxz().y1(new java.util.ArrayList()).enqueue(new com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel$syncAllWeChatFriend$1(this, p3));
                return;
            }
        } else {
            return;
        }
    }

    public final void r()
    {
        if (!this.c) {
            this.j.setValue(Integer.valueOf(2));
            return;
        } else {
            com.yunke.util.j.c("wxz", "syncPhoneWeChatFriend");
            if (com.yunke.common.net.PrivateDomainAddress.a.a()) {
                com.yunke.common.net.d.witchNewWxz().y1(new java.util.ArrayList()).enqueue(new com.yunke.helper.ui.home.viewmodel.HomeAddressViewModel$syncPhoneWeChatFriend$1(com.yunke.common.utils.b0.f("key_phone_sync_time", 0), this));
                return;
            } else {
                return;
            }
        }
    }
}
