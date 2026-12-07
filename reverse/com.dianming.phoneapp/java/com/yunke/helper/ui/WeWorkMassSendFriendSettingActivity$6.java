package com.yunke.helper.ui;
 class WeWorkMassSendFriendSettingActivity$6 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity a;

    WeWorkMassSendFriendSettingActivity$6(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        if (!"1".equals(p3)) {
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.M(this.a).setSelected(1);
        } else {
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.M(this.a).setSelected(0);
        }
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.b0(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.M(this.a).setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.P(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.P(this.a) <= 1) {
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.M(this.a).setSelected(0);
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.b0(this.a, 1);
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.M(this.a).setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.P(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.M(this.a).setSelected(1);
            return;
        }
    }
}
