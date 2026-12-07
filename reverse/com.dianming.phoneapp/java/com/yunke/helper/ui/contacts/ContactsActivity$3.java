package com.yunke.helper.ui.contacts;
 class ContactsActivity$3 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.contacts.ContactsActivity a;

    ContactsActivity$3(com.yunke.helper.ui.contacts.ContactsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        com.yunke.helper.ui.contacts.adapter.ContactsAdapter v3_3 = com.yunke.helper.ui.contacts.ContactsActivity.M(this.a).iterator();
        while (v3_3.hasNext()) {
            ((com.yunke.common.net.entity.ContactsEntity) v3_3.next()).setCheck(com.yunke.helper.ui.contacts.ContactsActivity.L(this.a).isChecked());
        }
        com.yunke.helper.ui.contacts.ContactsActivity.O(this.a).notifyDataSetChanged();
        return;
    }
}
