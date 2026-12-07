package com.yunke.helper.ui.contacts;
 class ContactsActivity$1 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.contacts.ContactsActivity a;

    ContactsActivity$1(com.yunke.helper.ui.contacts.ContactsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p4)
    {
        com.yunke.helper.ui.contacts.MyClientCreateDialog v4_5 = com.yunke.helper.ui.contacts.ContactsActivity.O(this.a).getData();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.contacts.MyClientCreateDialog v4_6 = v4_5.iterator();
        while (v4_6.hasNext()) {
            com.yunke.common.net.entity.ContactsEntity v1_3 = ((com.yunke.helper.entity.ContactsMultiEntity) v4_6.next());
            if ((v1_3.getData() != null) && (v1_3.getData().isCheck())) {
                v0_1.add(v1_3.getData());
            }
        }
        if (v0_1.size() > 0) {
            new com.yunke.helper.ui.contacts.MyClientCreateDialog(this.a, v0_1).show();
        }
        return;
    }
}
