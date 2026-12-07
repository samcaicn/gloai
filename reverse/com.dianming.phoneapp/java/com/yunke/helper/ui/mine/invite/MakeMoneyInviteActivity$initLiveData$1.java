package com.yunke.helper.ui.mine.invite;
final class MakeMoneyInviteActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity a;

    MakeMoneyInviteActivity$initLiveData$1(com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p8, "it");
        com.yunke.helper.ui.mine.adapter.InvitationRecordAdapter v2 = 0;
        if (p8.isEmpty()) {
            java.util.List v8_1 = com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity.K(this.a);
            if (v8_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
                v8_1 = 0;
            }
            v8_1.setNewInstance(0);
            return;
        } else {
            com.yunke.helper.ui.mine.adapter.InvitationRecordAdapter v0_1 = p8.size();
            int v4_0 = 0;
            while (v4_0 < v0_1) {
                int v6_1;
                int v5 = (v4_0 + 1);
                int v4_1 = p8.get(v4_0);
                if ((v5 % 2) != 0) {
                    v6_1 = 0;
                } else {
                    v6_1 = 1;
                }
                ((com.yunke.common.net.entity.InvitationInfoEntity) v4_1).setEvenNumber(v6_1);
                v4_0 = v5;
            }
            com.yunke.helper.ui.mine.adapter.InvitationRecordAdapter v0_3 = com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity.K(this.a);
            if (v0_3 != null) {
                v2 = v0_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mInvitationAdapter");
            }
            v2.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(p8));
            return;
        }
    }
}
