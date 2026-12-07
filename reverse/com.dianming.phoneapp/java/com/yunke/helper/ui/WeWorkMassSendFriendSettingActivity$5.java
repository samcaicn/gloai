package com.yunke.helper.ui;
 class WeWorkMassSendFriendSettingActivity$5 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity a;

    WeWorkMassSendFriendSettingActivity$5(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.d0(this.a, p3);
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.O(this.a).setSelected(1);
        android.widget.TextView v0_4 = com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.O(this.a);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p3);
        v1_1.append("秒");
        v0_4.setText(v1_1.toString());
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.d0(this.a, "");
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.O(this.a).setSelected(0);
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.O(this.a).setText("无");
        return;
    }
}
