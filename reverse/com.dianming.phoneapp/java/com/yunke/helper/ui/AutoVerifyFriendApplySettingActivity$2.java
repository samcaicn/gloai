package com.yunke.helper.ui;
 class AutoVerifyFriendApplySettingActivity$2 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity a;

    AutoVerifyFriendApplySettingActivity$2(com.yunke.helper.ui.AutoVerifyFriendApplySettingActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "验证消息", String.valueOf(30));
        return;
    }
}
