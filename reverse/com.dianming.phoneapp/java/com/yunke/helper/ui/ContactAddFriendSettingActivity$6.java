package com.yunke.helper.ui;
 class ContactAddFriendSettingActivity$6 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.ContactAddFriendSettingActivity a;

    ContactAddFriendSettingActivity$6(com.yunke.helper.ui.ContactAddFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.ContactAddFriendSettingActivity.N(this.a).setSelected(("1".equals(p3) ^ 1));
        com.yunke.helper.ui.ContactAddFriendSettingActivity.Q(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.ContactAddFriendSettingActivity.N(this.a).setText(String.format("从第%s个微信好友开始添加", new Object[] {Integer.valueOf(com.yunke.helper.ui.ContactAddFriendSettingActivity.M(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.ContactAddFriendSettingActivity.M(this.a) <= 1) {
            com.yunke.helper.ui.ContactAddFriendSettingActivity.N(this.a).setSelected(0);
            com.yunke.helper.ui.ContactAddFriendSettingActivity.Q(this.a, 1);
            com.yunke.helper.ui.ContactAddFriendSettingActivity.N(this.a).setText(String.format("从第%s个微信好友开始添加", new Object[] {Integer.valueOf(com.yunke.helper.ui.ContactAddFriendSettingActivity.M(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.ContactAddFriendSettingActivity.N(this.a).setSelected(1);
            return;
        }
    }
}
