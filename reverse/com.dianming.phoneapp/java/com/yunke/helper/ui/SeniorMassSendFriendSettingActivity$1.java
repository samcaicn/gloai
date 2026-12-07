package com.yunke.helper.ui;
 class SeniorMassSendFriendSettingActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.SeniorMassSendFriendSettingActivity a;

    SeniorMassSendFriendSettingActivity$1(com.yunke.helper.ui.SeniorMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.SeniorMassSendFriendSettingActivity.X(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
