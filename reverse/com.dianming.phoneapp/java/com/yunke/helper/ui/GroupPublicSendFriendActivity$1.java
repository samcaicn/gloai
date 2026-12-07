package com.yunke.helper.ui;
 class GroupPublicSendFriendActivity$1 implements com.yunke.helper.ui.SelectAddCountDialog$onSelectBtnClickListener {
    final synthetic com.yunke.helper.ui.GroupPublicSendFriendActivity a;

    GroupPublicSendFriendActivity$1(com.yunke.helper.ui.GroupPublicSendFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p3)
    {
        com.yunke.helper.ui.GroupPublicSendFriendActivity.P(this.a).setSelected(("1".equals(p3) ^ 1));
        com.yunke.helper.ui.GroupPublicSendFriendActivity.Y(this.a, Integer.valueOf(p3).intValue());
        com.yunke.helper.ui.GroupPublicSendFriendActivity.P(this.a).setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.GroupPublicSendFriendActivity.N(this.a))})));
        return;
    }

    public void onSelectCancel()
    {
        if (com.yunke.helper.ui.GroupPublicSendFriendActivity.N(this.a) <= 1) {
            com.yunke.helper.ui.GroupPublicSendFriendActivity.P(this.a).setSelected(0);
            com.yunke.helper.ui.GroupPublicSendFriendActivity.Y(this.a, 1);
            com.yunke.helper.ui.GroupPublicSendFriendActivity.P(this.a).setText(String.format("从第%s个微信好友开始群发", new Object[] {Integer.valueOf(com.yunke.helper.ui.GroupPublicSendFriendActivity.N(this.a))})));
            return;
        } else {
            com.yunke.helper.ui.GroupPublicSendFriendActivity.P(this.a).setSelected(1);
            return;
        }
    }
}
