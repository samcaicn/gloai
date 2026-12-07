package com.yunke.helper.ui;
 class FileMassSendFriendSettingActivity$3 implements android.text.TextWatcher {
    final synthetic com.yunke.helper.ui.FileMassSendFriendSettingActivity a;

    FileMassSendFriendSettingActivity$3(com.yunke.helper.ui.FileMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void afterTextChanged(android.text.Editable p2)
    {
        boolean v2_8 = com.yunke.helper.ui.FileMassSendFriendSettingActivity.N(this.a).getText().toString();
        if ((!android.text.TextUtils.isEmpty(v2_8)) && ((v2_8.contains("{备注}")) || (v2_8.contains("{特殊备注}")))) {
            return;
        } else {
            com.yunke.helper.ui.FileMassSendFriendSettingActivity.W(this.a).setSelected(0);
            com.yunke.helper.ui.FileMassSendFriendSettingActivity.V(this.a).setSelected(0);
            return;
        }
    }

    public void beforeTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }

    public void onTextChanged(CharSequence p1, int p2, int p3, int p4)
    {
        return;
    }
}
