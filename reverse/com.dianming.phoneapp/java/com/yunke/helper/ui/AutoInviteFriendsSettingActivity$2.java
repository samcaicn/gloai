package com.yunke.helper.ui;
 class AutoInviteFriendsSettingActivity$2 implements com.yunke.helper.ui.SelectLabelDialog$OnSelectLabelBtnClickListener {
    final synthetic com.yunke.helper.ui.AutoInviteFriendsSettingActivity a;

    AutoInviteFriendsSettingActivity$2(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p2)
    {
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.O(this.a).setText(p2);
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.O(this.a).setVisibility(0);
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.U(this.a).setVisibility(4);
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.Q(this.a).setChecked((android.text.TextUtils.isEmpty(com.yunke.helper.ui.AutoInviteFriendsSettingActivity.O(this.a).getText()) ^ 1));
        com.yunke.helper.task.m4.z3(this.a);
        return;
    }

    public void onSelectCancel()
    {
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.Q(this.a).setChecked(0);
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.O(this.a).setVisibility(4);
        com.yunke.helper.ui.AutoInviteFriendsSettingActivity.U(this.a).setVisibility(0);
        return;
    }
}
