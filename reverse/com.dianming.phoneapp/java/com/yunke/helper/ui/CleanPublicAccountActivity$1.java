package com.yunke.helper.ui;
 class CleanPublicAccountActivity$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.CleanPublicAccountActivity a;

    CleanPublicAccountActivity$1(com.yunke.helper.ui.CleanPublicAccountActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "清理公众号", String.valueOf(20));
        return;
    }
}
