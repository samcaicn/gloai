package com.yunke.helper.ui.mine.viewmodel;
public final class InviteFriendViewModel$getUrl$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel a;

    InviteFriendViewModel$getUrl$1(com.yunke.helper.ui.mine.viewmodel.InviteFriendViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p3)
    {
        if (p3 != null) {
            this.a.e().setValue(((com.yunke.common.net.entity.InvitationInformationEntity) p3.getData()).getInviteUrl());
            this.a.d().setValue(((com.yunke.common.net.entity.InvitationInformationEntity) p3.getData()).getInviteNewUrl());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
