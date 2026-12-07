package com.yunke.helper.ui;
 class AutomaticPraiseSettingActivity$4 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.AutomaticPraiseSettingActivity a;

    AutomaticPraiseSettingActivity$4(com.yunke.helper.ui.AutomaticPraiseSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.AutomaticPraiseSettingActivity.M(this.a, p3);
        com.yunke.helper.ui.AutomaticPraiseSettingActivity.L(this.a).setSelected(1);
        com.yunke.helper.ui.AutomaticPraiseSettingActivity.L(this.a).setText(p3);
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.helper.ui.AutomaticPraiseSettingActivity.L(this.a).setSelected(0);
        com.yunke.helper.ui.AutomaticPraiseSettingActivity.L(this.a).setText("不限制");
        return;
    }
}
