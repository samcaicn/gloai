package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int n = 8;
    private final String b;
    private com.yunke.helper.utils.MutableLiveDataStatus c;
    private androidx.lifecycle.MutableLiveData d;
    private com.yunke.repository.db.dao.WechatFriendInformationDao e;
    private final androidx.lifecycle.LiveData f;
    private androidx.lifecycle.LiveData g;
    private final int h;
    private String i;
    private String j;
    private int k;
    private int l;
    private int m;

    static AddressBookViewModel()
    {
        return;
    }

    public AddressBookViewModel(android.app.Application p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "application");
        super(p3);
        int v0_9 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "getNotNullAPPUser().userId");
        super.b = v0_9;
        super.c = new com.yunke.helper.utils.MutableLiveDataStatus();
        super.d = new androidx.lifecycle.MutableLiveData();
        int v0_4 = com.yunke.repository.db.AppDB.Companion;
        super.e = v0_4.get(p3).getWechatFriendInformationDao();
        int v3_5 = v0_4.get(super.getApplication()).getWechatFriendLabelDao();
        int v0_6 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "getNotNullAPPUser().userId");
        super.f = v3_5.wechatFriendLabelQueryLabelCount(v0_6);
        super.h = com.yunke.common.utils.b0.e("key_hide_phone_setting", 0);
        super.i = "";
        super.j = "";
        super.l = 10;
        return;
    }

    private final void l()
    {
        com.yunke.helper.utils.MutableLiveDataStatus v0_0 = this.k;
        if (v0_0 != null) {
            if (v0_0 == 1) {
                com.yunke.helper.utils.MutableLiveDataStatus v0_3 = this.c;
                java.util.List v1_2 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendInformationDao();
                String v3_1 = com.yunke.login.m1.a().userId;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getNotNullAPPUser().userId");
                v0_3.setValue(v1_2.wechatFriendInformationQuerySevenDaysCommunicated(v3_1, System.currentTimeMillis()));
                return;
            } else {
                if (v0_0 == 2) {
                    com.yunke.helper.utils.MutableLiveDataStatus v0_1 = this.c;
                    java.util.List v1_6 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendInformationDao();
                    String v3_5 = com.yunke.login.m1.a().userId;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_5, "getNotNullAPPUser().userId");
                    v0_1.setValue(v1_6.wechatFriendInformationQueryStartFriendInfo(v3_5));
                    return;
                } else {
                    if (v0_0 != 3) {
                        return;
                    }
                }
            }
        }
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel.n(this, 0, 1, 0);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        p0.m(p1);
        return;
    }

    public static synthetic void w(com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel p7, String p8, String p9, String p10, String p11, String p12, Integer p13, int p14, Object p15)
    {
        if ((p14 & 32) != 0) {
            p13 = Integer.valueOf(0);
        }
        p7.v(p8, p9, p10, p11, p12, p13);
        return;
    }

    public final void a(String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "friendWxId");
        com.yunke.repository.db.table.WechatFriendLabelModel v0_4 = new com.yunke.repository.db.table.WechatFriendLabelModel();
        String v1_0 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "getUser().userId");
        v0_4.setUserId(v1_0);
        v0_4.setUserWxId(p5);
        v0_4.setFriendWxId(p6);
        v0_4.setLabelName(p4);
        com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelInsert(v0_4);
        return;
    }

    public final void b(String p4, String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "oldLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "friendWxId");
        com.yunke.repository.db.dao.WechatFriendLabelDao v0_2 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao();
        String v1_1 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getUser().userId");
        v0_2.wechatFriendLabelDeleteFriendLabel(v1_1, p5, p6, p4);
        return;
    }

    public final androidx.lifecycle.LiveData c()
    {
        return this.g;
    }

    public final int d()
    {
        return this.h;
    }

    public final String e()
    {
        return this.i;
    }

    public void extras(android.os.Bundle p3)
    {
        super.extras(p3);
        if (p3 != null) {
            this.i = String.valueOf(p3.getString("labelName"));
            this.j = String.valueOf(p3.getString("userWxId"));
            this.k = p3.getInt("type", 0);
        }
        androidx.lifecycle.LiveData v3_7;
        this.l();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.i, "客户列表")) {
            v3_7 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendInformationDao().wechatLabelInformationStatistics(this.b, this.i);
        } else {
            v3_7 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendInformationDao().wechatFriendInformationStatistics(this.b);
        }
        this.g = v3_7;
        return;
    }

    public final androidx.lifecycle.LiveData f()
    {
        return this.f;
    }

    public final int g()
    {
        return this.k;
    }

    public final int getPageNum()
    {
        return this.m;
    }

    public final int getPageSize()
    {
        return this.l;
    }

    public final androidx.lifecycle.MutableLiveData h()
    {
        return this.d;
    }

    public final String i()
    {
        return this.b;
    }

    public final String j()
    {
        return this.j;
    }

    public final com.yunke.helper.utils.MutableLiveDataStatus k()
    {
        return this.c;
    }

    public final void m(boolean p6)
    {
        if (p6 == null) {
            this.m = (this.m + 1);
        } else {
            this.m = 0;
        }
        com.yunke.helper.utils.MutableLiveDataStatus v6_4;
        this.c.setStart();
        com.yunke.helper.utils.MutableLiveDataStatus v6_2 = com.yunke.common.i.d().getUserId();
        if (this.k != 0) {
            String v0_3 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao();
            int v2_1 = this.l;
            int v3_1 = (this.m * 10);
            String v4 = this.i;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "userId");
            v6_4 = v0_3.wechatFriendLabelQueryFriends2(v6_2, v4, v3_1, v2_1);
        } else {
            com.yunke.helper.utils.MutableLiveDataStatus v6_7 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendInformationDao();
            String v0_6 = com.yunke.login.m1.a().userId;
            int v2_2 = this.l;
            int v3_3 = (this.m * 10);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "userId");
            v6_4 = v6_7.wechatFriendInformationQueryAll(v0_6, v3_3, v2_2);
        }
        if (v6_4 == null) {
            this.c.setError("");
            return;
        } else {
            this.c.setValueState(v6_4);
            return;
        }
    }

    public final void o(String p4, java.util.List p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "oldLabel");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "labels");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "friendWxId");
        com.yunke.repository.db.table.WechatFriendLabelModel v0_2 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao();
        android.app.Application v1_2 = com.yunke.common.i.d().getUserId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getUser().userId");
        v0_2.wechatFriendLabelDeleteFriendLabel(v1_2, p6, p7, p4);
        java.util.Iterator v4_1 = p5.iterator();
        while (v4_1.hasNext()) {
            com.yunke.repository.db.dao.WechatFriendLabelDao v5_3 = ((String) v4_1.next());
            com.yunke.repository.db.table.WechatFriendLabelModel v0_5 = new com.yunke.repository.db.table.WechatFriendLabelModel();
            android.app.Application v1_4 = com.yunke.common.i.d().getUserId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "getUser().userId");
            v0_5.setUserId(v1_4);
            v0_5.setUserWxId(p6);
            v0_5.setFriendWxId(p7);
            v0_5.setLabelName(v5_3);
            com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelInsert(v0_5);
        }
        return;
    }

    public final void p(androidx.lifecycle.LiveData p1)
    {
        this.g = p1;
        return;
    }

    public final void q(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.i = p2;
        return;
    }

    public final void r(int p1)
    {
        this.k = p1;
        return;
    }

    public final void s(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }

    public final void setPageNum(int p1)
    {
        this.m = p1;
        return;
    }

    public final void setPageSize(int p1)
    {
        this.l = p1;
        return;
    }

    public final void t(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.j = p2;
        return;
    }

    public final void u(com.yunke.helper.utils.MutableLiveDataStatus p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }

    public final void v(String p7, String p8, String p9, String p10, String p11, Integer p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "salesProgressId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "salesProgressStr");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "userId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "userWxId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "friendWxId");
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel$updateFriendsalesProgress$2 v0_1 = com.yunke.common.net.d.witchNewWxz();
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel v1_1 = new com.yunke.repository.body.AddressBookFriendInfoBody();
        v1_1.setUserWxId(p10);
        v1_1.setFriendWxId(p11);
        v1_1.setSalesProgressId(p7);
        v1_1.setCommunicationTime(com.yunke.common.utils.e.d(new java.util.Date()));
        v1_1.setStar(p12);
        v0_1.f2(v1_1).enqueue(new com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookViewModel$updateFriendsalesProgress$2(this, p8, p9, p10, p11));
        return;
    }

    public final void x(java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "list");
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            this.e.wechatFriendInformationInsert(((com.yunke.repository.db.table.WechatFriendInformationModel) v3_1.next()));
        }
        this.l();
        return;
    }
}
