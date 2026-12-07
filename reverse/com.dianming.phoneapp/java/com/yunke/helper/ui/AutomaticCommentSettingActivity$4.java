package com.yunke.helper.ui;
 class AutomaticCommentSettingActivity$4 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.AutomaticCommentSettingActivity a;

    AutomaticCommentSettingActivity$4(com.yunke.helper.ui.AutomaticCommentSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.AutomaticCommentSettingActivity.M(this.a, p3);
        com.yunke.helper.ui.AutomaticCommentSettingActivity.L(this.a).setSelected(1);
        com.yunke.helper.ui.AutomaticCommentSettingActivity.L(this.a).setText(p3);
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.helper.ui.AutomaticCommentSettingActivity.L(this.a).setText("不限制");
        com.yunke.helper.ui.AutomaticCommentSettingActivity.L(this.a).setSelected(0);
        return;
    }
}
