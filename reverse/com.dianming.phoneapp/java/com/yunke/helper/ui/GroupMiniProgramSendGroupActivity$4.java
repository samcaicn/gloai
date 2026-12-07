package com.yunke.helper.ui;
 class GroupMiniProgramSendGroupActivity$4 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.GroupMiniProgramSendGroupActivity a;

    GroupMiniProgramSendGroupActivity$4(com.yunke.helper.ui.GroupMiniProgramSendGroupActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "小程序到群组", String.valueOf(61));
        return;
    }
}
