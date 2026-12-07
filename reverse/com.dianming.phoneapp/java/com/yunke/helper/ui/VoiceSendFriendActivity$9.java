package com.yunke.helper.ui;
 class VoiceSendFriendActivity$9 implements com.yunke.service.DownloadResourcesCallBack {
    final synthetic int a;
    final synthetic com.yunke.helper.ui.VoiceSendFriendActivity b;

    VoiceSendFriendActivity$9(com.yunke.helper.ui.VoiceSendFriendActivity p1, int p2)
    {
        this.b = p1;
        this.a = p2;
        return;
    }

    public void a(String p1)
    {
        return;
    }

    public void b(java.util.ArrayList p3)
    {
        com.yunke.helper.ui.VoiceSendFriendActivity.Z(this.b, ((com.yunke.common.net.entity.DownloadModel) p3.get(0)).getFilePath(), this.a);
        return;
    }
}
