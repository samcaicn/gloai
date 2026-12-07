package com.yunke.helper.ui;
 class WeWorkMassSendFriendSettingActivity$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity a;

    WeWorkMassSendFriendSettingActivity$2(com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.WeWorkMassSendFriendSettingActivity.c0(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
