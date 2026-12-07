package com.yunke.helper.ui.wxcontacts.adapter;
public final synthetic class a implements android.view.View$OnClickListener {
    public final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter a;
    public final synthetic com.yunke.repository.db.table.WechatFriendLabelCountModel b;
    public final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelViewHolder c;

    public synthetic a(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p1, com.yunke.repository.db.table.WechatFriendLabelCountModel p2, com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$LabelViewHolder p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void onClick(android.view.View p4)
    {
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter.b(this.a, this.b, this.c, p4);
        return;
    }
}
