package com.yunke.helper.ui;
 class MassSendGroupSettingActivity$11 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.MassSendGroupSettingActivity a;

    MassSendGroupSettingActivity$11(com.yunke.helper.ui.MassSendGroupSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        android.widget.TextView v0_7 = com.yunke.helper.ui.MassSendGroupSettingActivity.Y(this.a);
        if (!"1".equals(v0_7)) {
            if ("2".equals(v0_7)) {
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView31.setText(p3);
            }
        } else {
            com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView32.setText(p3);
        }
        com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView33.setVisibility(8);
        com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).settingLabel.setVisibility(0);
        return;
    }

    public void b()
    {
        String v1_0;
        com.yunke.helper.ui.MassSendGroupSettingActivity v0_0 = this.a;
        if (!"发图文到群".equals(com.yunke.helper.ui.MassSendGroupSettingActivity.M(v0_0).titlebar.getTitleText())) {
            v1_0 = "";
        } else {
            v1_0 = "MassSendGroupSettingActivity";
        }
        if (com.yunke.helper.task.m4.x3(v0_0, v1_0)) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.RelativeLayout v0_6 = com.yunke.helper.ui.MassSendGroupSettingActivity.Y(this.a);
        if (!"1".equals(v0_6)) {
            if ("2".equals(v0_6)) {
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView31.setText("");
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView33.setVisibility(0);
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).settingLabel.setVisibility(8);
            }
        } else {
            com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView32.setText("");
            com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView33.setVisibility(0);
            com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).settingLabel.setVisibility(8);
        }
        com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).tvFriendAll.setSelected(1);
        com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).tvFriendLabel.setSelected(0);
        com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).tvNoFriendLabel.setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.LinearLayout v0_5 = com.yunke.helper.ui.MassSendGroupSettingActivity.Y(this.a);
        if (!"1".equals(v0_5)) {
            if (("2".equals(v0_5)) && (android.text.TextUtils.isEmpty(com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView31.getText().toString()))) {
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView31.setText("");
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView33.setVisibility(0);
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).settingLabel.setVisibility(8);
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).tvFriendAll.setSelected(1);
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).tvFriendLabel.setSelected(0);
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).tvNoFriendLabel.setSelected(0);
            }
        } else {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView32.getText().toString())) {
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView32.setText("");
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).textView33.setVisibility(0);
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).settingLabel.setVisibility(8);
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).tvFriendAll.setSelected(1);
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).tvFriendLabel.setSelected(0);
                com.yunke.helper.ui.MassSendGroupSettingActivity.M(this.a).tvNoFriendLabel.setSelected(0);
                return;
            }
        }
        return;
    }
}
