package com.yunke.helper.ui.home.frag;
final class HomeAddressFragment$bindLiveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.frag.HomeAddressFragment a;

    HomeAddressFragment$bindLiveData$4(com.yunke.helper.ui.home.frag.HomeAddressFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.db.table.ContactsStatisticsModel p5)
    {
        android.view.View v1_3 = com.yunke.util.GsonUtils.a.d(p5);
        String v2_2 = new StringBuilder();
        v2_2.append("------livedata 统计 ");
        v2_2.append(v1_3);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        android.widget.TextView v0_2 = com.yunke.helper.ui.home.frag.HomeAddressFragment.v(this.a);
        android.view.View v1_2 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        if (v0_2.hasHeaderLayout()) {
            android.widget.TextView v0_6 = com.yunke.helper.ui.home.frag.HomeAddressFragment.u(this.a);
            if (v0_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("headerView");
                v0_6 = 0;
            }
            ((android.widget.TextView) v0_6.findViewById(2131365205)).setText(String.valueOf(p5.getContactsCount()));
            android.widget.TextView v0_10 = com.yunke.helper.ui.home.frag.HomeAddressFragment.u(this.a);
            if (v0_10 != null) {
                v1_2 = v0_10;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("headerView");
            }
            ((android.widget.TextView) v1_2.findViewById(2131365928)).setText(String.valueOf(p5.getStartFriend()));
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.db.table.ContactsStatisticsModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
