package com.yunke.helper.ui.contacts;
 class ContactsActivity$2 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.contacts.ContactsActivity a;

    ContactsActivity$2(com.yunke.helper.ui.contacts.ContactsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.common.net.entity.ContactsEntity v0_0;
        com.yunke.helper.ui.contacts.ContactsActivity.Q((com.yunke.helper.ui.contacts.ContactsActivity.P() ^ 1));
        com.yunke.helper.ui.contacts.adapter.ContactsAdapter v3_8 = com.yunke.helper.ui.contacts.ContactsActivity.N(this.a);
        if (!com.yunke.helper.ui.contacts.ContactsActivity.P()) {
            v0_0 = 8;
        } else {
            v0_0 = 0;
        }
        v3_8.setVisibility(v0_0);
        com.yunke.helper.ui.contacts.adapter.ContactsAdapter v3_3 = com.yunke.helper.ui.contacts.ContactsActivity.M(this.a).iterator();
        while (v3_3.hasNext()) {
            ((com.yunke.common.net.entity.ContactsEntity) v3_3.next()).setmFlag(com.yunke.helper.ui.contacts.ContactsActivity.P());
        }
        com.yunke.helper.ui.contacts.ContactsActivity.O(this.a).notifyDataSetChanged();
        return;
    }
}
