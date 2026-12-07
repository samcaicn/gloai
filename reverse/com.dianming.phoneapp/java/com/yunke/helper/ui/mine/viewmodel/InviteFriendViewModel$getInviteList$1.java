package com.yunke.helper.ui.mine.viewmodel;
public final class InviteFriendViewModel$getInviteList$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel a;

    InviteFriendViewModel$getInviteList$1(com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        if ((p2 != null) && (((com.yunke.entity.YunKeNewPageListEntity) p2.getData()).getPageList() != null)) {
            this.a.a().setValue(((com.yunke.entity.YunKeNewPageListEntity) p2.getData()).getPageList());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
