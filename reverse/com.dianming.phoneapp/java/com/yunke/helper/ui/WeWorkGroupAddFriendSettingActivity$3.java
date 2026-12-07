package com.yunke.helper.ui;
 class WeWorkGroupAddFriendSettingActivity$3 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity a;

    WeWorkGroupAddFriendSettingActivity$3(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        if (!"1".equals(p3)) {
            com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.N(this.a).setSelected(1);
        } else {
            com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.N(this.a).setSelected(0);
        }
        com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.W(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.N(this.a).setText(String.format("从第%s个开始添加", new Object[] {Integer.valueOf(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.S(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.S(this.a) <= 1) {
            com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.W(this.a, 1);
            com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.N(this.a).setText(String.format("从第%s个开始添加", new Object[] {Integer.valueOf(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.S(this.a))})));
            com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.N(this.a).setSelected(0);
            return;
        } else {
            com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.N(this.a).setSelected(1);
            return;
        }
    }
}
