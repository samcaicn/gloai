package com.yunke.helper.ui.wxcontacts;
final class AddressBookGroupActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity a;

    AddressBookGroupActivity$initLiveData$1(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.db.table.ContactsStatisticsModel p5)
    {
        boolean v1_3 = com.yunke.util.GsonUtils.a.d(p5);
        String v2_2 = new StringBuilder();
        v2_2.append("------livedata 统计 ");
        v2_2.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        android.widget.TextView v0_2 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.Q(this.a);
        boolean v1_2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        if (v0_2.hasHeaderLayout()) {
            android.widget.TextView v0_6 = com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.N(this.a);
            if (v0_6 != null) {
                v1_2 = v0_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("headerView");
            }
            String v5_2;
            android.widget.TextView v0_10 = ((android.widget.TextView) v1_2.findViewById(2131365205));
            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.wxcontacts.AddressBookGroupActivity.P(this.a), "标星客户")) {
                v5_2 = String.valueOf(p5.getContactsCount());
            } else {
                v5_2 = String.valueOf(p5.getStartFriend());
            }
            v0_10.setText(v5_2);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.db.table.ContactsStatisticsModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
