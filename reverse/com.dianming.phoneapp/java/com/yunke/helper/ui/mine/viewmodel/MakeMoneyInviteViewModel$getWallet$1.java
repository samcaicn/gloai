package com.yunke.helper.ui.mine.viewmodel;
public final class MakeMoneyInviteViewModel$getWallet$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel a;

    MakeMoneyInviteViewModel$getWallet$1(com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        if (p2 != null) {
            this.a.h().setValue(p2.getData());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
