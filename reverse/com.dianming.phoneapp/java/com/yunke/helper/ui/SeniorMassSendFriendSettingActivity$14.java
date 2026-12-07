package com.yunke.helper.ui;
 class SeniorMassSendFriendSettingActivity$14 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.SeniorMassSendFriendSettingActivity a;

    SeniorMassSendFriendSettingActivity$14(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        android.widget.TextView v0_7 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.c0(this.a);
        if (!"1".equals(v0_7)) {
            if ("2".equals(v0_7)) {
                com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView31.setText(p3);
            }
        } else {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView32.setText(p3);
        }
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView33.setVisibility(8);
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).settingLabel.setVisibility(0);
        return;
    }

    public void b()
    {
        String v1_0;
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity v0_0 = this.a;
        if (!"发图文到好友".equals(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(v0_0).titlebar.getTitleText())) {
            v1_0 = "";
        } else {
            v1_0 = "SeniorMassSendFriendSettingActivity";
        }
        if (com.yunke.helper.task.m4.A3(v0_0, v1_0)) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.RelativeLayout v0_6 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.c0(this.a);
        if (!"1".equals(v0_6)) {
            if ("2".equals(v0_6)) {
                com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView31.setText("");
                com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView33.setVisibility(0);
                com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).settingLabel.setVisibility(8);
            }
        } else {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView32.setText("");
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView33.setVisibility(0);
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).settingLabel.setVisibility(8);
        }
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvFriendAll.setSelected(1);
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvFriendLabel.setSelected(0);
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvNoFriendLabel.setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.LinearLayout v0_1 = com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.c0(this.a);
        if (!"1".equals(v0_1)) {
            if (("2".equals(v0_1)) && (android.text.TextUtils.isEmpty(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView31.getText().toString()))) {
                com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView31.setText("");
            }
        } else {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView32.getText().toString())) {
                com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView32.setText("");
            }
        }
        if (!"0".equals(v0_1)) {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView33.setVisibility(0);
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).settingLabel.setVisibility(8);
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvFriendAll.setSelected(1);
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvFriendLabel.setSelected(0);
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvNoFriendLabel.setSelected(0);
        }
        return;
    }
}
