package com.yunke.helper.ui;
 class AutomaticPraiseSettingActivity$2 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.AutomaticPraiseSettingActivity a;

    AutomaticPraiseSettingActivity$2(com.yunke.helper.ui.AutomaticPraiseSettingActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "点赞", String.valueOf(18));
        return;
    }
}
