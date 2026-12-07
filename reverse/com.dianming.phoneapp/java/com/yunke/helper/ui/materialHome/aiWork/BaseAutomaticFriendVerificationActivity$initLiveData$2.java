package com.yunke.helper.ui.materialHome.aiWork;
final class BaseAutomaticFriendVerificationActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity a;

    BaseAutomaticFriendVerificationActivity$initLiveData$2(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.AutoMaticFriendVerificationModel p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity v0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "model");
        v0.handleUpdateSuccess(p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.AutoMaticFriendVerificationModel) p1));
        return kotlin.Unit.INSTANCE;
    }
}
