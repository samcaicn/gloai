package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookLabelViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int d = 8;
    private final String b;
    private final androidx.lifecycle.MutableLiveData c;

    static AddressBookLabelViewModel()
    {
        return;
    }

    public AddressBookLabelViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        androidx.lifecycle.MutableLiveData v2_3 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getNotNullAPPUser().userId");
        super.b = v2_3;
        super.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    public static synthetic void a(java.util.HashMap p0, com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel p1)
    {
        com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel.f(p0, p1);
        return;
    }

    private static final void f(java.util.HashMap p5, com.yunke.helper.ui.wxcontacts.viewmodel.AddressBookLabelViewModel p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$map");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        java.util.Iterator v5_2 = p5.entrySet().iterator();
        while (v5_2.hasNext()) {
            String v0_2 = ((java.util.Map$Entry) v5_2.next());
            v0_2.getKey();
            String v0_5 = ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v0_2.getValue());
            boolean v2_1 = com.yunke.util.GsonUtils.a.d(v0_5);
            java.util.Date v3_1 = new StringBuilder();
            v3_1.append("value:  ");
            v3_1.append(v2_1);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
            com.yunke.repository.db.AppDB.Companion.get(p6.getApplication()).getWechatFriendLabelDao().wechatFriendLabelUpdateStart(v0_5.getStartLabel(), new java.util.Date(), p6.b, v0_5.getLabelName());
        }
        return;
    }

    public final void b()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        androidx.lifecycle.MutableLiveData v1_11 = new com.yunke.repository.db.table.WechatFriendLabelCountModel("", 0, "", 0);
        v1_11.setItemType(Integer.valueOf(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.h.b()));
        v0_1.add(v1_11);
        androidx.lifecycle.MutableLiveData v1_4 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelQueryLabelFromStar(this.b, 1);
        Integer v4_3 = v1_4.iterator();
        while (v4_3.hasNext()) {
            ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v4_3.next()).setItemType(Integer.valueOf(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.h.d()));
        }
        v0_1.addAll(v1_4);
        androidx.lifecycle.MutableLiveData v1_6 = new com.yunke.repository.db.table.WechatFriendLabelCountModel("", 0, "", 0);
        v1_6.setItemType(Integer.valueOf(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.h.c()));
        v0_1.add(v1_6);
        androidx.lifecycle.MutableLiveData v1_10 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelQueryLabelFromStar(this.b, 0);
        java.util.Iterator v2_6 = v1_10.iterator();
        while (v2_6.hasNext()) {
            ((com.yunke.repository.db.table.WechatFriendLabelCountModel) v2_6.next()).setItemType(Integer.valueOf(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.h.a()));
        }
        v0_1.addAll(v1_10);
        this.c.setValue(v0_1);
        return;
    }

    public final androidx.lifecycle.MutableLiveData c()
    {
        return this.c;
    }

    public final String d()
    {
        return this.b;
    }

    public final void e(java.util.HashMap p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "map");
        com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).runInTransaction(new com.yunke.helper.ui.wxcontacts.viewmodel.a(p3, this));
        return;
    }
}
