package com.yunke.helper.ui;
 class WeWorkGroupAddFriendSettingActivity$9 implements android.view.View$OnClickListener {
    final synthetic android.widget.ImageView a;
    final synthetic android.widget.ImageView b;
    final synthetic android.app.Dialog c;
    final synthetic com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity d;

    WeWorkGroupAddFriendSettingActivity$9(com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity p1, android.widget.ImageView p2, android.widget.ImageView p3, android.app.Dialog p4)
    {
        this.d = p1;
        this.a = p2;
        this.b = p3;
        this.c = p4;
        return;
    }

    public void onClick(android.view.View p3)
    {
        this.a.setVisibility(8);
        this.b.setVisibility(0);
        this.c.dismiss();
        com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.M(this.d).setText("只加免验证好友");
        com.yunke.helper.ui.WeWorkGroupAddFriendSettingActivity.R(this.d).setVisibility(8);
        return;
    }
}
