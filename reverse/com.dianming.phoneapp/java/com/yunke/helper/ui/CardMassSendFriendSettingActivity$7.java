package com.yunke.helper.ui;
 class CardMassSendFriendSettingActivity$7 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.CardMassSendFriendSettingActivity a;

    CardMassSendFriendSettingActivity$7(com.yunke.helper.ui.CardMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        if (!"1".equals(p3)) {
            com.yunke.helper.ui.CardMassSendFriendSettingActivity.Q(this.a).setSelected(1);
        } else {
            com.yunke.helper.ui.CardMassSendFriendSettingActivity.Q(this.a).setSelected(0);
        }
        com.yunke.helper.ui.CardMassSendFriendSettingActivity.b0(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.CardMassSendFriendSettingActivity.Q(this.a).setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.CardMassSendFriendSettingActivity.O(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.CardMassSendFriendSettingActivity.O(this.a) <= 1) {
            com.yunke.helper.ui.CardMassSendFriendSettingActivity.Q(this.a).setSelected(0);
            com.yunke.helper.ui.CardMassSendFriendSettingActivity.b0(this.a, 1);
            com.yunke.helper.ui.CardMassSendFriendSettingActivity.Q(this.a).setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.CardMassSendFriendSettingActivity.O(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.CardMassSendFriendSettingActivity.Q(this.a).setSelected(1);
            return;
        }
    }
}
