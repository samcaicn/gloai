package com.yunke.helper.ui.wxcontacts.adapter;
public final synthetic class b implements android.view.View$OnClickListener {
    public final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter a;
    public final synthetic com.yunke.repository.db.table.WechatFriendLabelCountModel b;
    public final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder c;

    public synthetic b(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p1, com.yunke.repository.db.table.WechatFriendLabelCountModel p2, com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$StarLabelViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p4)
    {
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.a(this.a, this.b, this.c, p4);
        return;
    }
}
