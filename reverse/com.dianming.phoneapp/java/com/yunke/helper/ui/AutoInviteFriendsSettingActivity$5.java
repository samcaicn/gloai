package com.yunke.helper.ui;
 class AutoInviteFriendsSettingActivity$5 implements android.content.DialogInterface$OnClickListener {
    final synthetic android.widget.EditText a;
    final synthetic com.yunke.helper.ui.AutoInviteFriendsSettingActivity b;

    AutoInviteFriendsSettingActivity$5(com.yunke.helper.ui.AutoInviteFriendsSettingActivity p1, android.widget.EditText p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void onClick(android.content.DialogInterface p4, int p5)
    {
        if (android.text.TextUtils.isEmpty(this.a.getText())) {
            com.yunke.helper.ui.AutoInviteFriendsSettingActivity.S(this.b).setChecked(0);
            com.yunke.helper.ui.AutoInviteFriendsSettingActivity.N(this.b).setVisibility(4);
            com.yunke.helper.ui.AutoInviteFriendsSettingActivity.T(this.b).setVisibility(0);
            return;
        } else {
            try {
                com.yunke.helper.ui.AutoInviteFriendsSettingActivity.W(this.b, Integer.valueOf(this.a.getText().toString()).intValue());
            } catch (Exception) {
            }
            com.yunke.helper.ui.AutoInviteFriendsSettingActivity.N(this.b).setText(String.format("从第%s个微信好友开始邀请", new Object[] {this.a.getText()})));
            com.yunke.helper.ui.AutoInviteFriendsSettingActivity.N(this.b).setVisibility(0);
            com.yunke.helper.ui.AutoInviteFriendsSettingActivity.T(this.b).setVisibility(4);
            return;
        }
    }
}
