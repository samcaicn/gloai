package com.yunke.helper.ui;
 class PhotoSendFriendActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.PhotoSendFriendActivity a;

    PhotoSendFriendActivity$1(com.yunke.helper.ui.PhotoSendFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.PhotoSendFriendActivity.N(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
