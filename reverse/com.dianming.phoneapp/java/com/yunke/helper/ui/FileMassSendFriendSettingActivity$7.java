package com.yunke.helper.ui;
 class FileMassSendFriendSettingActivity$7 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.FileMassSendFriendSettingActivity a;

    FileMassSendFriendSettingActivity$7(com.yunke.helper.ui.FileMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.FileMassSendFriendSettingActivity.Q(this.a).setSelected(("1".equals(p3) ^ 1));
        com.yunke.helper.ui.FileMassSendFriendSettingActivity.b0(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.FileMassSendFriendSettingActivity.Q(this.a).setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.FileMassSendFriendSettingActivity.O(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.FileMassSendFriendSettingActivity.O(this.a) <= 1) {
            com.yunke.helper.ui.FileMassSendFriendSettingActivity.Q(this.a).setSelected(0);
            com.yunke.helper.ui.FileMassSendFriendSettingActivity.b0(this.a, 1);
            com.yunke.helper.ui.FileMassSendFriendSettingActivity.Q(this.a).setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.FileMassSendFriendSettingActivity.O(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.FileMassSendFriendSettingActivity.Q(this.a).setSelected(1);
            return;
        }
    }
}
