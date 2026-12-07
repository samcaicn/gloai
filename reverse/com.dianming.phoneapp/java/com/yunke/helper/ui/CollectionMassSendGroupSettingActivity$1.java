package com.yunke.helper.ui;
 class CollectionMassSendGroupSettingActivity$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.CollectionMassSendGroupSettingActivity a;

    CollectionMassSendGroupSettingActivity$1(com.yunke.helper.ui.CollectionMassSendGroupSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.CollectionMassSendGroupSettingActivity.Q(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
