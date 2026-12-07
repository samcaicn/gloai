package com.yunke.helper.ui;
 class SeniorMassSendFriendSettingActivity$11 implements com.yunke.helper.ui.SelectStringEditDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.SeniorMassSendFriendSettingActivity a;

    SeniorMassSendFriendSettingActivity$11(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.V(this.a, p2);
        if (!android.text.TextUtils.isEmpty(p2.trim())) {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvNote.setText(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.N(this.a));
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvNote.setSelected(1);
            return;
        } else {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvNote.setText("无");
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvNote.setSelected(0);
            return;
        }
    }

    public void onSelectCancel()
    {
        if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.N(this.a).trim())) {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.V(this.a, "");
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvNote.setText("无");
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvNote.setSelected(0);
            return;
        } else {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).tvNote.setSelected(1);
            return;
        }
    }
}
