package com.yunke.helper.ui.wxcontacts.viewmodel;
public final class AddressBookLabelModifyViewModel extends com.yunke.helper.ui.base.BaseAndroidViewModel {
    public static final int d = 8;
    private final String b;
    private androidx.lifecycle.MutableLiveData c;

    static AddressBookLabelModifyViewModel()
    {
        return;
    }

    public AddressBookLabelModifyViewModel(android.app.Application p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "application");
        super(p2);
        androidx.lifecycle.MutableLiveData v2_3 = com.yunke.login.m1.a().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getNotNullAPPUser().userId");
        super.b = v2_3;
        super.c = new androidx.lifecycle.MutableLiveData();
        return;
    }

    private final java.util.ArrayList c(String p5)
    {
        java.util.Iterator v5_2 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelQueryWechatIdLabel(this.b, p5);
        if (v5_2 == null) {
            v5_2 = new java.util.ArrayList();
        }
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        if (!v5_2.isEmpty()) {
            java.util.Iterator v5_3 = v5_2.iterator();
            while (v5_3.hasNext()) {
                String v1_4 = ((String) v5_3.next());
                com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity v2_1 = new com.yunke.helper.ui.wxcontacts.Entity.AddressBookLabelsEntity();
                if (!kotlin.jvm.internal.Intrinsics.areEqual("未分组", v1_4)) {
                    v2_1.c(v1_4);
                    v0_2.add(v2_1);
                }
            }
        }
        return v0_2;
    }

    public final void a()
    {
        androidx.lifecycle.MutableLiveData v0_5 = com.yunke.repository.db.AppDB.Companion.get(this.getApplication()).getWechatFriendLabelDao().wechatFriendLabelQueryWechatId(this.b);
        if (!v0_5.isEmpty()) {
            java.util.ArrayList v1_2 = new java.util.ArrayList();
            androidx.lifecycle.MutableLiveData v0_1 = v0_5.iterator();
            while (v0_1.hasNext()) {
                java.util.ArrayList v2_2 = ((String) v0_1.next());
                com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity v3_1 = new com.yunke.helper.ui.wxcontacts.Entity.WechatIdLabelEntity();
                v3_1.d(v2_2);
                v3_1.c(this.c(v2_2));
                v1_2.add(v3_1);
            }
            this.c.setValue(v1_2);
        }
        return;
    }

    public final String b()
    {
        return this.b;
    }

    public final androidx.lifecycle.MutableLiveData d()
    {
        return this.c;
    }

    public final void e(androidx.lifecycle.MutableLiveData p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.c = p2;
        return;
    }
}
