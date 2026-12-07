package com.yunke.helper.ui;
 class CollectionMassSendFriendSettingActivity$2 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.CollectionMassSendFriendSettingActivity a;

    CollectionMassSendFriendSettingActivity$2(com.yunke.helper.ui.CollectionMassSendFriendSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.CollectionMassSendFriendSettingActivity.c0(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
