package com.yunke.helper.ui;
 class GroupPublicSendFriendActivity$3 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.GroupPublicSendFriendActivity a;

    GroupPublicSendFriendActivity$3(com.yunke.helper.ui.GroupPublicSendFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.GroupPublicSendFriendActivity.Z(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
