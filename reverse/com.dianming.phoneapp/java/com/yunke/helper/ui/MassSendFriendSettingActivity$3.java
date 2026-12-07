package com.yunke.helper.ui;
 class MassSendFriendSettingActivity$3 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.MassSendFriendSettingActivity a;

    MassSendFriendSettingActivity$3(com.yunke.helper.ui.MassSendFriendSettingActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "分组发消息", String.valueOf(4));
        return;
    }
}
