package com.yunke.helper.ui;
 class WeWorkMassSendFriendSettingActivity$9 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity a;

    WeWorkMassSendFriendSettingActivity$9(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        android.widget.TextView v0_5 = com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.e0(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.T(this.a).setText(p3);
            }
        } else {
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.U(this.a).setText(p3);
        }
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.V(this.a).setVisibility(8);
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.S(this.a).setVisibility(0);
        return;
    }

    public void b()
    {
        return;
    }

    public void c()
    {
        android.widget.RelativeLayout v0_5 = com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.e0(this.a);
        if (!"1".equals(v0_5)) {
            if ("2".equals(v0_5)) {
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.T(this.a).setText("");
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.V(this.a).setVisibility(0);
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.S(this.a).setVisibility(8);
            }
        } else {
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.U(this.a).setText("");
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.V(this.a).setVisibility(0);
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.S(this.a).setVisibility(8);
        }
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.X(this.a).setSelected(1);
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.Y(this.a).setSelected(0);
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.Z(this.a).setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.LinearLayout v0_5 = com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.e0(this.a);
        if (!"1".equals(v0_5)) {
            if (("2".equals(v0_5)) && (android.text.TextUtils.isEmpty(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.T(this.a).getText().toString()))) {
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.T(this.a).setText("");
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.V(this.a).setVisibility(0);
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.S(this.a).setVisibility(8);
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.X(this.a).setSelected(1);
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.Y(this.a).setSelected(0);
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.Z(this.a).setSelected(0);
            }
        } else {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.U(this.a).getText().toString())) {
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.U(this.a).setText("");
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.V(this.a).setVisibility(0);
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.S(this.a).setVisibility(8);
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.X(this.a).setSelected(1);
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.Y(this.a).setSelected(0);
                com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.Z(this.a).setSelected(0);
                return;
            }
        }
        return;
    }
}
