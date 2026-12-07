package com.yunke.helper.ui.mine.invite;
final class InvitingFriendsMoneyRecordsActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity a;

    InvitingFriendsMoneyRecordsActivity$initLiveData$1(com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.ArrayList p3)
    {
        com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity v0_2 = com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity.L(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.srlRefresh.setRefreshing(0);
        com.yunke.helper.ui.mine.invite.InvitingFriendsMoneyRecordsActivity v0_1 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        v0_1.O(p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
