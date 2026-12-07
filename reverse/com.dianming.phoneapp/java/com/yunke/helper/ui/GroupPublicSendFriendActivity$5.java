package com.yunke.helper.ui;
 class GroupPublicSendFriendActivity$5 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.GroupPublicSendFriendActivity a;

    GroupPublicSendFriendActivity$5(com.yunke.helper.ui.GroupPublicSendFriendActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "公众号到好友", String.valueOf(55));
        return;
    }
}
