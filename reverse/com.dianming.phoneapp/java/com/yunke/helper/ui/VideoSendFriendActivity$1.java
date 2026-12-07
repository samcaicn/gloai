package com.yunke.helper.ui;
 class VideoSendFriendActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.VideoSendFriendActivity a;

    VideoSendFriendActivity$1(com.yunke.helper.ui.VideoSendFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.VideoSendFriendActivity.N(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
