package com.yunke.helper.ui;
 class CardMassSendFriendSettingActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.CardMassSendFriendSettingActivity a;

    CardMassSendFriendSettingActivity$1(com.yunke.helper.ui.CardMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.CardMassSendFriendSettingActivity.c0(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
