package com.yunke.helper.ui.mine.viewmodel;
public final class MakeMoneyInviteViewModel$getShareUrl$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel a;

    MakeMoneyInviteViewModel$getShareUrl$1(com.yunke.helper.ui.mine.viewmodel.MakeMoneyInviteViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        if (p4 != null) {
            androidx.lifecycle.MutableLiveData v0_0 = this.a;
            String v1_2 = ((com.yunke.common.net.entity.InvitationInformationEntity) p4.getData()).getInviteUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "body.data.inviteUrl");
            v0_0.m(v1_2);
            this.a.a().setValue(((com.yunke.common.net.entity.InvitationInformationEntity) p4.getData()).getInviteNewUrl());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
