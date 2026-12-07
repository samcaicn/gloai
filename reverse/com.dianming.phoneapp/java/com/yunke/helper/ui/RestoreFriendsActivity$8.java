package com.yunke.helper.ui;
 class RestoreFriendsActivity$8 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RestoreFriendsActivity a;

    RestoreFriendsActivity$8(com.yunke.helper.ui.RestoreFriendsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p1)
    {
        this.a.refresh();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
