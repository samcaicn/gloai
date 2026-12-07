package com.yunke.helper.ui.contacts;
 class GroupSettingNoteActivity$2 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.contacts.GroupSettingNoteActivity a;

    GroupSettingNoteActivity$2(com.yunke.helper.ui.contacts.GroupSettingNoteActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p1)
    {
        return;
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        if (p1.length() == 0) {
            com.yunke.helper.ui.contacts.GroupSettingNoteActivity.K(this.a).setSelected(0);
            return;
        } else {
            com.yunke.helper.ui.contacts.GroupSettingNoteActivity.K(this.a).setSelected(1);
            return;
        }
    }
}
