package com.yunke.helper.ui.contacts;
 class GroupSettingNoteActivity$1 implements android.view.View$OnClickListener {
    final synthetic com.yunke.helper.ui.contacts.GroupSettingNoteActivity a;

    GroupSettingNoteActivity$1(com.yunke.helper.ui.contacts.GroupSettingNoteActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onClick(android.view.View p3)
    {
        if (com.yunke.helper.ui.contacts.GroupSettingNoteActivity.K(this.a).isSelected()) {
            com.yunke.helper.ui.contacts.GroupSettingNoteActivity v3_5 = new android.content.Intent();
            v3_5.putExtra("group_note", com.yunke.helper.ui.contacts.GroupSettingNoteActivity.J(this.a).getText().toString());
            this.a.setResult(201, v3_5);
            this.a.finish();
        }
        return;
    }
}
