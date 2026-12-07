package com.yunke.helper.ui;
 class RestoreFriendsActivity$4 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.RestoreFriendsActivity a;

    RestoreFriendsActivity$4(com.yunke.helper.ui.RestoreFriendsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        int v3_3 = ((com.yunke.common.net.entity.StatsInfoEntity) p3.getData());
        if ((v3_3 != 0) && (v3_3.getUserType() == 3)) {
            com.yunke.helper.ui.RestoreFriendsActivity.P(this.a, v3_3.getRemainingTimes());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
