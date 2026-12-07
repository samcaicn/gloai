package com.yunke.helper.ui;
 class ContactAddFriendSettingActivity$3 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.ContactAddFriendSettingActivity a;

    ContactAddFriendSettingActivity$3(com.yunke.helper.ui.ContactAddFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p1)
    {
        this.a.finish();
        return;
    }

    public void onTitleRightClick(android.view.View p3)
    {
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "通讯录好友", String.valueOf(16));
        return;
    }
}
