package com.yunke.helper.ui;
 class WeWorkGroupAddFriendSettingActivity$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity a;

    WeWorkGroupAddFriendSettingActivity$1(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        try {
            com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.U(this.a, p2);
            com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.L(this.a).setText(p2);
            com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.L(this.a).setSelected(1);
        } catch (Exception) {
        }
        return;
    }

    public void onSelectCancel()
    {
        try {
            if (android.text.TextUtils.isEmpty(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.P(this.a))) {
                com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.L(this.a).setSelected(0);
                com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.L(this.a).setText("100");
                return;
            } else {
                com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.L(this.a).setText(Math.min(Integer.parseInt(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.P(this.a)), 100));
                com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.L(this.a).setSelected(1);
                return;
            }
        } catch (Exception) {
            return;
        }
    }
}
