package com.yunke.helper.ui.followersWork.viewmodel;
public final class TiktokFollowersVM$getFollowersStats$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM a;

    TiktokFollowersVM$getFollowersStats$1(com.yunke.helper.ui.followersWork.viewmodel.TiktokFollowersVM p1)
    {
        this.a = p1;
        return;
    }

    public void onFailure(retrofit2.Call p2, Throwable p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "call");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "t");
        super.onFailure(p2, p3);
        return;
    }

    public void onSuccess(com.yunke.entity.DataEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        if (p2.getData() != null) {
            this.a.b().setValue(p2.getData());
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.DataEntity) p1));
        return;
    }
}
