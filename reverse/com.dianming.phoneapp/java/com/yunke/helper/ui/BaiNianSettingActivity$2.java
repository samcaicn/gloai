package com.yunke.helper.ui;
 class BaiNianSettingActivity$2 implements com.yunke.helper.ui.SelectLabelDialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.BaiNianSettingActivity a;

    BaiNianSettingActivity$2(com.yunke.helper.ui.BaiNianSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        com.yunke.helper.ui.BaiNianSettingActivity.N(this.a).setText(p2);
        com.yunke.helper.ui.BaiNianSettingActivity.N(this.a).setVisibility(0);
        com.yunke.helper.ui.BaiNianSettingActivity.P(this.a).setVisibility(4);
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.BaiNianSettingActivity.O(this.a).setChecked((android.text.TextUtils.isEmpty(com.yunke.helper.ui.BaiNianSettingActivity.N(this.a).getText()) ^ 1));
        com.yunke.helper.task.m4.z3(this.a);
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.helper.ui.BaiNianSettingActivity.O(this.a).setChecked(0);
        com.yunke.helper.ui.BaiNianSettingActivity.N(this.a).setVisibility(4);
        com.yunke.helper.ui.BaiNianSettingActivity.P(this.a).setVisibility(0);
        return;
    }
}
