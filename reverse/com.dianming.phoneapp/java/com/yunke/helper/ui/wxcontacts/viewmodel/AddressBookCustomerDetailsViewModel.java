package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookCustomerDetailsViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int l = 8;
    private final androidx.lifecycle.MutableLiveData b;
    private final androidx.lifecycle.LiveData c;
    private final String d;
    private final String e;
    private final androidx.lifecycle.MutableLiveData f;
    private final androidx.lifecycle.MutableLiveData g;
    private final String h;
    private final int i;
    private final String j;
    private final androidx.lifecycle.MutableLiveData k;

    static AddressBookCustomerDetailsViewModel()
    {
        return;
    }

    public AddressBookCustomerDetailsViewModel(String p3, String p4, String p5, android.app.Application p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "friendWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "application");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "labelName");
        super(p6);
        android.app.Application v0_2 = new StringBuilder();
        v0_2.append("---------我我哦我我");
        v0_2.append(p3);
        v0_2.append(" ");
        v0_2.append(p3);
        v0_2.append(" ");
        v0_2.append(p5);
        com.yunke.util.LogUtils.a.c(v0_2.toString());
        super.b = new androidx.lifecycle.MutableLiveData();
        super.c = com.yunke.repository.db.AppDB.Companion.get(super.getApplication()).getWechatFriendInformationDao().wechatFriendInformationQueryCount(p3, p5);
        super.d = p3;
        super.e = p4;
        super.f = new androidx.lifecycle.MutableLiveData();
        super.g = new androidx.lifecycle.MutableLiveData();
        super.h = p7;
        super.i = com.yunke.common.utils.b0.e("key_hide_phone_setting", 0);
        super.j = p5;
        super.k = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static final synthetic void a(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel p0, String p1, com.yunke.common.net.request.WxCustomerBody p2)
    {
        p0.b(p1, p2);
        return;
    }

    private final void b(String p4, com.yunke.common.net.request.WxCustomerBody p5)
    {
        com.yunke.common.net.d.with().I(new com.yunke.common.net.request.QueryGenjinBody().customerAlie(p5.getCustomerWechatAlias()).saleAlie(p5.getWechatAlias()).customerId(p4)).enqueue(new com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel$getFlowInfo$1(this));
        return;
    }

    public final void c()
    {
        com.yunke.common.net.request.WxCustomerBody v0_1 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendInformationDao().wechatFriendInformationQueryByFriendWxId(this.d, this.e, this.j);
        if (v0_1 != null) {
            this.b.setValue(v0_1);
            com.yunke.common.net.request.WxCustomerBody v0_4 = new com.yunke.common.net.request.WxCustomerBody().wechatAlias(v0_1.getUserWxId()).customerWechatAlias(v0_1.getFriendWxId()).customerWechatPhone(v0_1.getFriendPhone()).customerWechatLabels(v0_1.getLabelNames()).customerWechatNickname(v0_1.getFriendNickName()).customerWechatRemark(v0_1.getFriendRemark()).customerWechatArea(v0_1.getFriendArea());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "WxCustomerBody().wechatA…yByFriendWxId.friendArea)");
            this.n(v0_4);
        }
        return;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.g;
    }

    public final int e()
    {
        return this.i;
    }

    public final String f()
    {
        return this.j;
    }

    public final String g()
    {
        return this.d;
    }

    public final String h()
    {
        return this.e;
    }

    public final androidx.lifecycle.MutableLiveData i()
    {
        return this.k;
    }

    public final String j()
    {
        return this.h;
    }

    public final androidx.lifecycle.MutableLiveData k()
    {
        return this.f;
    }

    public final androidx.lifecycle.MutableLiveData l()
    {
        return this.b;
    }

    public final androidx.lifecycle.LiveData m()
    {
        return this.c;
    }

    public final void n(com.yunke.common.net.request.WxCustomerBody p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "weChatbody");
        com.yunke.common.net.d.with().T(p3).enqueue(new com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel$loadInfo$1(this, p3));
        return;
    }

    public final void o(boolean p5)
    {
        Integer v2_2;
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel$updateStart$2 v1_0 = (p5 ^ 1);
        Integer v2_5 = new StringBuilder();
        v2_5.append("-----");
        v2_5.append(v1_0);
        com.yunke.util.LogUtils.a.c(v2_5.toString());
        retrofit2.Call v0_1 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel$updateStart$2 v1_2 = new com.yunke.repository.body.AddressBookFriendInfoBody();
        v1_2.setUserWxId(this.e);
        v1_2.setFriendWxId(this.j);
        if (p5) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        v1_2.setStar(Integer.valueOf(v2_2));
        v0_1.f2(v1_2).enqueue(new com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookCustomerDetailsViewModel$updateStart$2(this, p5));
        return;
    }
}
