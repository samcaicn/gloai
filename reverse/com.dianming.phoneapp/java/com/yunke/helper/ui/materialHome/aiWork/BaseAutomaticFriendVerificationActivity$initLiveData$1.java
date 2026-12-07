package com.yunke.helper.ui.materialHome.aiWork;
final class BaseAutomaticFriendVerificationActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity a;

    BaseAutomaticFriendVerificationActivity$initLiveData$1(com.yunke.helper.ui.materialHome.aiWork.BaseAutomaticFriendVerificationActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.VipInfoEntity p2)
    {
        if (p2 != null) {
            this.a.putVipType(p2);
        }
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.VipInfoEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
