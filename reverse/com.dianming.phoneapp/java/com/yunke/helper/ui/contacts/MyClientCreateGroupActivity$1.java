package com.yunke.helper.ui.contacts;
 class MyClientCreateGroupActivity$1 extends com.yunke.helper.ui.contacts.adapter.GridBaseAdapter {
    final synthetic com.yunke.helper.ui.contacts.MyClientCreateGroupActivity c;

    MyClientCreateGroupActivity$1(com.yunke.helper.ui.contacts.MyClientCreateGroupActivity p1, java.util.ArrayList p2, int p3)
    {
        this.c = p1;
        super(p2, p3);
        return;
    }

    public bridge synthetic void b(com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder p1, Object p2)
    {
        this.g(p1, ((com.yunke.common.net.entity.ContactsEntity) p2));
        return;
    }

    public void g(com.yunke.helper.ui.contacts.adapter.GridBaseAdapter$ViewHolder p2, com.yunke.common.net.entity.ContactsEntity p3)
    {
        p2.i(2131365595, p3.getCustomerName());
        return;
    }
}
