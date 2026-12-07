package com.yunke.helper.ui.contacts;
 class ContactsActivity$4 implements com.chad.library.adapter.base.listener.OnItemChildClickListener {
    final synthetic com.yunke.helper.ui.contacts.ContactsActivity a;

    ContactsActivity$4(com.yunke.helper.ui.contacts.ContactsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onItemChildClick(com.chad.library.adapter.base.BaseQuickAdapter p10, android.view.View p11, int p12)
    {
        if (p11.getId() == 2131365984) {
            com.google.gson.Gson v10_2 = ((com.yunke.helper.entity.ContactsMultiEntity) com.yunke.helper.ui.contacts.ContactsActivity.O(this.a).getData().get(p12));
            if ((v10_2 != null) && ((v10_2.getData() != null) && (!android.text.TextUtils.isEmpty(v10_2.getData().getCellPhone())))) {
                com.yunke.common.net.entity.AddFriendItemEntity v11_7 = new com.yunke.common.net.entity.AddFriendItemEntity();
                v11_7.setFriendKey(v10_2.getData().getCellPhone());
                java.util.ArrayList v1_1 = new java.util.ArrayList();
                v1_1.add(v11_7);
                new com.google.gson.Gson().toJson(v1_1);
                com.yunke.helper.task.m4.l2(this.a, v1_1, "1", "", com.yunke.helper.utils.k.c(), 0, 0, 1, 1);
            }
        }
        return;
    }
}
