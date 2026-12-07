package com.yunke.helper.ui;
 class FileMassSendFriendSettingActivity$4 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.FileMassSendFriendSettingActivity a;

    FileMassSendFriendSettingActivity$4(com.yunke.helper.ui.FileMassSendFriendSettingActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "文件分享", String.valueOf(10));
        return;
    }
}
