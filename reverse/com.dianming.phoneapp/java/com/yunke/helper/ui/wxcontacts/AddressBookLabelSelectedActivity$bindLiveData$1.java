package com.yunke.helper.ui.wxcontacts;
final class AddressBookLabelSelectedActivity$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity a;

    AddressBookLabelSelectedActivity$bindLiveData$1(com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.ArrayList p6)
    {
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter v0_0 = this.a;
        String v2_1 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p6, "null cannot be cast to non-null type java.util.ArrayList<com.yunke.repository.db.table.WechatFriendLabelCountModel>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yunke.repository.db.table.WechatFriendLabelCountModel> }");
        com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity.L(v0_0, new com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter(v2_1, p6));
        androidx.recyclerview.widget.RecyclerView v6_1 = new androidx.recyclerview.widget.GridLayoutManager(this.a, 3);
        v6_1.setSpanSizeLookup(new com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity$bindLiveData$1$1(this.a));
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter v0_4 = com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity.J(this.a);
        com.yunke.helper.ui.databinding.ActivityAddressBookLabelSelectedBinding v1_2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(v6_1);
        androidx.recyclerview.widget.RecyclerView v6_3 = com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity.J(this.a);
        if (v6_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_3 = 0;
        }
        v6_3.rv.addItemDecoration(new com.yunke.helper.utils.SpaceItemDecoration(15, 0));
        androidx.recyclerview.widget.RecyclerView v6_6 = com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity.J(this.a);
        if (v6_6 != null) {
            v1_2 = v6_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_2.rv.setAdapter(com.yunke.helper.ui.wxcontacts.AddressBookLabelSelectedActivity.K(this.a));
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
