package com.yunke.helper.ui.followersWork.tiktok;
final class TiktokFollowersHistoryActivity$bindLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity a;

    TiktokFollowersHistoryActivity$bindLiveData$3(com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.TiktokFollowersTaskModel p3)
    {
        int v0_0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.R(v0_0, p3);
        com.yunke.helper.ui.followersWork.tiktok.TiktokFollowersHistoryActivity.S(this.a, 1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.TiktokFollowersTaskModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
