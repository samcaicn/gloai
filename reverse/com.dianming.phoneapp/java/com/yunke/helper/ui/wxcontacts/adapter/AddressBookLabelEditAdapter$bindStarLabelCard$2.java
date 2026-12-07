package com.yunke.helper.ui.wxcontacts.adapter;
public final class AddressBookLabelEditAdapter$bindStarLabelCard$2 implements android.view.View$OnLongClickListener {
    final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter a;
    final synthetic com.yunke.repository.db.table.WechatFriendLabelCountModel b;
    final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder c;

    AddressBookLabelEditAdapter$bindStarLabelCard$2(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p1, com.yunke.repository.db.table.WechatFriendLabelCountModel p2, com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public boolean onLongClick(android.view.View p5)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.e(this.a), Boolean.TRUE)) {
            int v5_3 = new com.yunke.helper.ui.wxcontacts.dialog.AddressBookSetColorDialogFragment().o(this.b.getBackgroundColor()).q(new com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$bindStarLabelCard$2$onLongClick$1(this.a, this.b, this.c));
            androidx.fragment.app.FragmentManager v0_4 = com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.d(this.a);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_4);
            v5_3.show(v0_4.getSupportFragmentManager(), "");
            return 1;
        } else {
            return 0;
        }
    }
}
