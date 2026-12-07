package com.yunke.helper.ui;
 class CollectionMassSendGroupSettingActivity$8 implements com.yunke.helper.ui.SelectLabel2Dialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.CollectionMassSendGroupSettingActivity a;

    CollectionMassSendGroupSettingActivity$8(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        android.widget.TextView v0_7 = com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.R(this.a);
        if (!"1".equals(v0_7)) {
            if ("2".equals(v0_7)) {
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView31.setText(p3);
            }
        } else {
            com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView32.setText(p3);
        }
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView33.setVisibility(8);
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).settingLabel.setVisibility(0);
        return;
    }

    public void b()
    {
        if (com.yunke.helper.task.m4.x3(this.a, "CollectionMassSendGroupSettingActivity")) {
            this.a.finish();
        }
        return;
    }

    public void c()
    {
        android.widget.RelativeLayout v0_6 = com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.R(this.a);
        if (!"1".equals(v0_6)) {
            if ("2".equals(v0_6)) {
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView31.setText("");
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView33.setVisibility(0);
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).settingLabel.setVisibility(8);
            }
        } else {
            com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView32.setText("");
            com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView33.setVisibility(0);
            com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).settingLabel.setVisibility(8);
        }
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).tvFriendAll.setSelected(1);
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).tvFriendLabel.setSelected(0);
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).tvNoFriendLabel.setSelected(0);
        return;
    }

    public void onSelectCancel()
    {
        android.widget.LinearLayout v0_5 = com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.R(this.a);
        if (!"1".equals(v0_5)) {
            if (("2".equals(v0_5)) && (android.text.TextUtils.isEmpty(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView31.getText().toString()))) {
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView31.setText("");
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView33.setVisibility(0);
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).settingLabel.setVisibility(8);
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).tvFriendAll.setSelected(1);
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).tvFriendLabel.setSelected(0);
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).tvNoFriendLabel.setSelected(0);
            }
        } else {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView32.getText().toString())) {
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView32.setText("");
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).textView33.setVisibility(0);
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).settingLabel.setVisibility(8);
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).tvFriendAll.setSelected(1);
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).tvFriendLabel.setSelected(0);
                com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.M(this.a).tvNoFriendLabel.setSelected(0);
                return;
            }
        }
        return;
    }
}
