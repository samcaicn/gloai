package com.yunke.helper.ui;
 class GroupMiniProgramActivity$5 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.GroupMiniProgramActivity a;

    GroupMiniProgramActivity$5(com.yunke.helper.ui.GroupMiniProgramActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "小程序到好友", String.valueOf(53));
        return;
    }
}
