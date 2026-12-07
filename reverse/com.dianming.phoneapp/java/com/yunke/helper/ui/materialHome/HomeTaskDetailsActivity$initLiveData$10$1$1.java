package com.yunke.helper.ui.materialHome;
final class HomeTaskDetailsActivity$initLiveData$10$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$10$1$1 a;

    static HomeTaskDetailsActivity$initLiveData$10$1$1()
    {
        com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$10$1$1.a = new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initLiveData$10$1$1();
        return;
    }

    HomeTaskDetailsActivity$initLiveData$10$1$1()
    {
        super(1);
        return;
    }

    public final CharSequence a(com.yunke.common.net.entity.WakeupInfoEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        String v2_1 = p2.getUserWxNickName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "item.userWxNickName");
        return v2_1;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.common.net.entity.WakeupInfoEntity) p1));
    }
}
