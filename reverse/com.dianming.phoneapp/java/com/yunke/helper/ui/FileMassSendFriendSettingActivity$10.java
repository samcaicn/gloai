package com.yunke.helper.ui;
 class FileMassSendFriendSettingActivity$10 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.FileMassSendFriendSettingActivity a;

    FileMassSendFriendSettingActivity$10(com.yunke.helper.ui.FileMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        android.widget.TextView v0_5 = com.yunke.helper.ui.FileMassSendFriendSettingActivity.d0(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.R(this.a).setText(p3);
            }
        } else {
            com.yunke.helper.ui.FileMassSendFriendSettingActivity.S(this.a).setText(p3);
        }
        com.yunke.helper.ui.FileMassSendFriendSettingActivity.T(this.a).setVisibility(8);
        com.yunke.helper.ui.FileMassSendFriendSettingActivity.P(this.a).setVisibility(0);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.A3(this.a, "FileMassSendFriendSettingActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.RelativeLayout v0_5 = com.yunke.helper.ui.FileMassSendFriendSettingActivity.d0(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.R(this.a).setText("");
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.T(this.a).setVisibility(0);
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.P(this.a).setVisibility(8);
            }
        } else {
            com.yunke.helper.ui.FileMassSendFriendSettingActivity.S(this.a).setText("");
            com.yunke.helper.ui.FileMassSendFriendSettingActivity.T(this.a).setVisibility(0);
            com.yunke.helper.ui.FileMassSendFriendSettingActivity.P(this.a).setVisibility(8);
        }
        com.yunke.helper.ui.FileMassSendFriendSettingActivity.X(this.a).setSelected(1);
        com.yunke.helper.ui.FileMassSendFriendSettingActivity.Y(this.a).setSelected(0);
        com.yunke.helper.ui.FileMassSendFriendSettingActivity.Z(this.a).setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.LinearLayout v0_5 = com.yunke.helper.ui.FileMassSendFriendSettingActivity.d0(this.a);
        if (!"1".equals(v0_5)) {
            if (("2".equals(v0_5)) && (android.text.TextUtils.isEmpty(com.yunke.helper.ui.FileMassSendFriendSettingActivity.R(this.a).getText().toString()))) {
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.R(this.a).setText("");
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.T(this.a).setVisibility(0);
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.P(this.a).setVisibility(8);
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.X(this.a).setSelected(1);
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.Y(this.a).setSelected(0);
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.Z(this.a).setSelected(0);
            }
        } else {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.FileMassSendFriendSettingActivity.S(this.a).getText().toString())) {
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.S(this.a).setText("");
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.T(this.a).setVisibility(0);
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.P(this.a).setVisibility(8);
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.X(this.a).setSelected(1);
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.Y(this.a).setSelected(0);
                com.yunke.helper.ui.FileMassSendFriendSettingActivity.Z(this.a).setSelected(0);
                return;
            }
        }
        return;
    }
}
