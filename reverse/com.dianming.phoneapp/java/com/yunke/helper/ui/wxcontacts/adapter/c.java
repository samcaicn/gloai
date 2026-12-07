package com.yunke.helper.ui.wxcontacts.adapter;
public final synthetic class c implements java.lang.Runnable {
    public final synthetic com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter a;
    public final synthetic String b;
    public final synthetic com.yunke.repository.db.table.WechatFriendLabelCountModel c;

    public synthetic c(com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter p1, String p2, com.yunke.repository.db.table.WechatFriendLabelCountModel p3)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        return;
    }

    public final void run()
    {
        com.yunke.helper.ui.wxcontacts.adapter.AddressBookLabelEditAdapter$bindStarLabelCard$2$onLongClick$1.c(this.a, this.b, this.c);
        return;
    }
}
