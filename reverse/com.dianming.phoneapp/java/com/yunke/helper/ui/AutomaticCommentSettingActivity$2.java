package com.yunke.helper.ui;
 class AutomaticCommentSettingActivity$2 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.AutomaticCommentSettingActivity a;

    AutomaticCommentSettingActivity$2(com.yunke.helper.ui.AutomaticCommentSettingActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "评论", String.valueOf(19));
        return;
    }
}
