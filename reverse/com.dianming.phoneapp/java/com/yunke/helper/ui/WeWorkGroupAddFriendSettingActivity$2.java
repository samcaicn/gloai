package com.yunke.helper.ui;
 class WeWorkGroupAddFriendSettingActivity$2 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity a;

    WeWorkGroupAddFriendSettingActivity$2(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.Y(this.a, p3);
        android.widget.TextView v0_2 = com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.Q(this.a);
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append(p3);
        v1_1.append("秒");
        v0_2.setText(v1_1.toString());
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.Y(this.a, "");
        com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.Q(this.a).setText("无");
        return;
    }
}
