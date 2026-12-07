package com.yunke.helper.ui;
 class WeWorkGroupAddFriendSettingActivity$8 implements android.view.View$OnClickListener {
    final synthetic android.widget.ImageView a;
    final synthetic android.widget.ImageView b;
    final synthetic android.app.Dialog c;
    final synthetic com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity d;

    WeWorkGroupAddFriendSettingActivity$8(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p1, android.widget.ImageView p2, android.widget.ImageView p3, android.app.Dialog p4)
    {
        this.d = p1;
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public void onClick(android.view.View p3)
    {
        this.a.setVisibility(0);
        this.b.setVisibility(8);
        this.c.dismiss();
        com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.M(this.d).setText("添加所有好友");
        com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.R(this.d).setVisibility(0);
        return;
    }
}
