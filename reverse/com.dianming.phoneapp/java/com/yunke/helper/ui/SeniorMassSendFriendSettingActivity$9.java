package com.yunke.helper.ui;
 class SeniorMassSendFriendSettingActivity$9 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.SeniorMassSendFriendSettingActivity a;

    SeniorMassSendFriendSettingActivity$9(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView26.setSelected(("1".equals(p3) ^ 1));
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.W(this.a, Integer.parseInt(p3));
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView26.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.P(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.P(this.a) <= 1) {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView26.setSelected(0);
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.W(this.a, 1);
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView26.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.P(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.M(this.a).textView26.setSelected(1);
            return;
        }
    }
}
