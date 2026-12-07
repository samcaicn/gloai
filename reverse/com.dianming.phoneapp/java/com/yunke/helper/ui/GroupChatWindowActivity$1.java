package com.yunke.helper.ui;
 class GroupChatWindowActivity$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.GroupChatWindowActivity a;

    GroupChatWindowActivity$1(com.yunke.helper.ui.GroupChatWindowActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "聊天窗口转发", String.valueOf(68));
        return;
    }
}
