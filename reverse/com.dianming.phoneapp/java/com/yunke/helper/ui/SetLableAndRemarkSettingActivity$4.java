package com.yunke.helper.ui;
 class SetLableAndRemarkSettingActivity$4 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.SetLableAndRemarkSettingActivity a;

    SetLableAndRemarkSettingActivity$4(com.yunke.helper.ui.SetLableAndRemarkSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        android.widget.TextView v0_5 = com.yunke.helper.ui.SetLableAndRemarkSettingActivity.R(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.K(this.a).setText(p3);
            }
        } else {
            com.yunke.helper.ui.SetLableAndRemarkSettingActivity.L(this.a).setText(p3);
        }
        com.yunke.helper.ui.SetLableAndRemarkSettingActivity.M(this.a).setVisibility(8);
        com.yunke.helper.ui.SetLableAndRemarkSettingActivity.J(this.a).setVisibility(0);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.A3(this.a, "SetLableAndRemarkSettingActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.RelativeLayout v0_5 = com.yunke.helper.ui.SetLableAndRemarkSettingActivity.R(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.K(this.a).setText("");
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.M(this.a).setVisibility(0);
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.J(this.a).setVisibility(8);
            }
        } else {
            com.yunke.helper.ui.SetLableAndRemarkSettingActivity.L(this.a).setText("");
            com.yunke.helper.ui.SetLableAndRemarkSettingActivity.M(this.a).setVisibility(0);
            com.yunke.helper.ui.SetLableAndRemarkSettingActivity.J(this.a).setVisibility(8);
        }
        com.yunke.helper.ui.SetLableAndRemarkSettingActivity.N(this.a).setSelected(1);
        com.yunke.helper.ui.SetLableAndRemarkSettingActivity.O(this.a).setSelected(0);
        com.yunke.helper.ui.SetLableAndRemarkSettingActivity.P(this.a).setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.LinearLayout v0_5 = com.yunke.helper.ui.SetLableAndRemarkSettingActivity.R(this.a);
        if (!"1".equals(v0_5)) {
            if (("2".equals(v0_5)) && (android.text.TextUtils.isEmpty(com.yunke.helper.ui.SetLableAndRemarkSettingActivity.K(this.a).getText().toString()))) {
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.K(this.a).setText("");
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.M(this.a).setVisibility(0);
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.J(this.a).setVisibility(8);
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.N(this.a).setSelected(1);
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.O(this.a).setSelected(0);
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.P(this.a).setSelected(0);
            }
        } else {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.SetLableAndRemarkSettingActivity.L(this.a).getText().toString())) {
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.L(this.a).setText("");
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.M(this.a).setVisibility(0);
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.J(this.a).setVisibility(8);
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.N(this.a).setSelected(1);
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.O(this.a).setSelected(0);
                com.yunke.helper.ui.SetLableAndRemarkSettingActivity.P(this.a).setSelected(0);
                return;
            }
        }
        return;
    }
}
