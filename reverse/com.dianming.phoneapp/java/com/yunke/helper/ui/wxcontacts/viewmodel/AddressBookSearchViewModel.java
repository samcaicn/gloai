package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookSearchViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int j = 8;
    private final androidx.lifecycle.MutableLiveData b;
    private androidx.lifecycle.MutableLiveData c;
    private com.yunke.repository.db.dao.WechatFriendInformationDao d;
    private int e;
    private final int f;
    private int g;
    private String h;
    private final int i;

    static AddressBookSearchViewModel()
    {
        return;
    }

    public AddressBookSearchViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        super.b = new androidx.lifecycle.MutableLiveData();
        super.c = new androidx.lifecycle.MutableLiveData();
        super.d = com.yunke.repository.db.AppDB.Companion.get(p2).getWechatFriendInformationDao();
        super.f = 10;
        super.i = com.yunke.common.utils.b0.e("key_hide_phone_setting", 0);
        return;
    }

    public static synthetic void e(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel p0, String p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 1;
        }
        p0.d(p1, p2);
        return;
    }

    public static synthetic void h(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel p7, String p8, String p9, String p10, String p11, String p12, Integer p13, int p14, Object p15)
    {
        if ((p14 & 32) != 0) {
            p13 = Integer.valueOf(0);
        }
        p7.g(p8, p9, p10, p11, p12, p13);
        return;
    }

    public final androidx.lifecycle.MutableLiveData a()
    {
        return this.b;
    }

    public final int b()
    {
        return this.i;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.c;
    }

    public final void d(String p9, boolean p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "keyWord");
        if (p10 == null) {
            this.e = (this.e + 1);
        } else {
            this.e = 0;
        }
        androidx.lifecycle.MutableLiveData v10_14 = this.g;
        if (v10_14 == null) {
            java.util.List v9_1 = this.b;
            androidx.lifecycle.MutableLiveData v10_1 = this.d;
            com.yunke.common.net.entity.APPUser v0_1 = this.f;
            com.yunke.repository.db.dao.WechatFriendInformationDao v2_1 = (this.e * 10);
            String v4_1 = com.yunke.login.m1.a().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getNotNullAPPUser().userId");
            v9_1.setValue(v10_1.wechatFriendInformationQuerySearch(p9, v0_1, v2_1, v4_1));
            return;
        } else {
            if (v10_14 == 1) {
                java.util.List v9_2 = this.b;
                com.yunke.common.net.entity.APPUser v0_3 = this.d;
                com.yunke.repository.db.dao.WechatFriendInformationDao v2_2 = this.f;
                androidx.lifecycle.MutableLiveData v10_4 = (this.e * 10);
                String v4_3 = com.yunke.login.m1.a().userId;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "getNotNullAPPUser().userId");
                v9_2.setValue(v0_3.wechatFriendInformationQuerySearchSevenDaysCommunicated(p9, v2_2, v10_4, v4_3, System.currentTimeMillis()));
                return;
            } else {
                if (v10_14 == 2) {
                    java.util.List v9_3 = this.b;
                    androidx.lifecycle.MutableLiveData v10_7 = this.d;
                    com.yunke.common.net.entity.APPUser v0_5 = this.f;
                    com.yunke.repository.db.dao.WechatFriendInformationDao v2_4 = (this.e * 10);
                    String v4_5 = com.yunke.login.m1.a().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "getNotNullAPPUser().userId");
                    v9_3.setValue(v10_7.wechatFriendInformationQuerySearchNotCommunicated(p9, v0_5, v2_4, v4_5));
                    return;
                } else {
                    if ((v10_14 == 3) && (!android.text.TextUtils.isEmpty(this.h))) {
                        androidx.lifecycle.MutableLiveData v10_12 = this.b;
                        com.yunke.repository.db.dao.WechatFriendInformationDao v2_5 = this.d;
                        String v4_6 = this.h;
                        int v5_1 = this.f;
                        int v6 = (this.e * 10);
                        String v7 = com.yunke.login.m1.a().userId;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "getNotNullAPPUser().userId");
                        v10_12.setValue(v2_5.wechatFriendInformationQuerySearchByLabel(p9, v4_6, v5_1, v6, v7));
                    }
                    return;
                }
            }
        }
    }

    public void extras(android.os.Bundle p3)
    {
        super.extras(p3);
        if (p3 != null) {
            this.g = p3.getInt("type", 0);
            this.h = p3.getString("labelName");
        }
        return;
    }

    public final void f(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final void g(String p7, String p8, String p9, String p10, String p11, Integer p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "salesProgressId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "salesProgressStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "friendWxId");
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel$updateFriendsalesProgress$2 v0_1 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel v1_1 = new com.yunke.repository.body.AddressBookFriendInfoBody();
        v1_1.setUserWxId(p10);
        v1_1.setFriendWxId(p11);
        v1_1.setSalesProgressId(p7);
        v1_1.setCommunicationTime(com.yunke.common.utils.e.d(new java.util.Date()));
        v1_1.setStar(p12);
        v0_1.f2(v1_1).enqueue(new com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookSearchViewModel$updateFriendsalesProgress$2(this, p8, p9, p10, p11));
        return;
    }

    public final int getPageNum()
    {
        return this.e;
    }

    public final int getPageSize()
    {
        return this.f;
    }

    public final void setPageNum(int p1)
    {
        this.e = p1;
        return;
    }
}
