package com.yunke.helper.ui;
 class GroupPublicSendGroupActivity$3 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.GroupPublicSendGroupActivity a;

    GroupPublicSendGroupActivity$3(com.yunke.helper.ui.GroupPublicSendGroupActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p2)
    {
        com.yunke.helper.ui.GroupPublicSendGroupActivity.Q(this.a, Integer.valueOf(p2.getData()).intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
