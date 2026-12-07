package com.yunke.helper.ui;
 class VideoSendFriendActivity$2 implements android.widget.CompoundButton$OnCheckedChangeListener {
    final synthetic com.yunke.helper.ui.VideoSendFriendActivity a;

    VideoSendFriendActivity$2(com.yunke.helper.ui.VideoSendFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onCheckedChanged(android.widget.CompoundButton p1, boolean p2)
    {
        int v2_1;
        android.widget.RelativeLayout vtmp1 = com.yunke.helper.ui.VideoSendFriendActivity.L(this.a);
        if (p2 == 0) {
            v2_1 = 8;
        } else {
            v2_1 = 0;
        }
        vtmp1.setVisibility(v2_1);
        return;
    }
}
