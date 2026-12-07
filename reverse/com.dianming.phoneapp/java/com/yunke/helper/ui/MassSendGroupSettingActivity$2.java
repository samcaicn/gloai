package com.yunke.helper.ui;
 class MassSendGroupSettingActivity$2 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.MassSendGroupSettingActivity a;

    MassSendGroupSettingActivity$2(com.yunke.helper.ui.MassSendGroupSettingActivity p1)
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
        com.yunke.helper.ui.web.OperationVideoWebActivity.R(this.a, "发图文到群", String.valueOf(5));
        return;
    }
}
