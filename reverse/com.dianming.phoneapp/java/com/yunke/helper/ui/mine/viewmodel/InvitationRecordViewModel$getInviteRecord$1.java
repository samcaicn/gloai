package com.yunke.helper.ui.mine.viewmodel;
public final class InvitationRecordViewModel$getInviteRecord$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel a;

    InvitationRecordViewModel$getInviteRecord$1(com.yunke.helper.ui.mine.viewmodel.InvitationRecordViewModel p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p1)
    {
        super.onError(p1);
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p2)
    {
        if ((p2 != null) && (p2.getData() != null)) {
            this.a.c().setValue(((com.yunke.entity.YunKeNewPageListEntity) p2.getData()).getPageList());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
