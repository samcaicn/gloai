package com.yunke.helper.ui;
 class AutoInviteFriendsSettingActivity$3 implements com.yunke.helper.ui.SelectSpreadMessageDialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.AutoInviteFriendsSettingActivity a;

    AutoInviteFriendsSettingActivity$3(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.P(this.a).setText(p2);
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.P(this.a).setVisibility(0);
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.V(this.a).setVisibility(4);
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.R(this.a).setChecked(0);
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.P(this.a).setVisibility(4);
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.V(this.a).setVisibility(0);
        return;
    }
}
