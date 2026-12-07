package com.yunke.helper.ui;
 class MassSendFriendSettingActivity$7 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.MassSendFriendSettingActivity a;

    MassSendFriendSettingActivity$7(com.yunke.helper.ui.MassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        if (!"1".equals(p3)) {
            com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).textView26.setSelected(1);
        } else {
            com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).textView26.setSelected(0);
        }
        com.yunke.helper.ui.MassSendFriendSettingActivity.Q(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).textView26.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.MassSendFriendSettingActivity.O(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.MassSendFriendSettingActivity.O(this.a) <= 1) {
            com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).textView26.setSelected(0);
            com.yunke.helper.ui.MassSendFriendSettingActivity.Q(this.a, 1);
            com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).textView26.setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.MassSendFriendSettingActivity.O(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.MassSendFriendSettingActivity.M(this.a).textView26.setSelected(1);
            return;
        }
    }
}
