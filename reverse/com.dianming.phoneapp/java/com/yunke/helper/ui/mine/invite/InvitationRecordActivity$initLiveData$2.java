package com.yunke.helper.ui.mine.invite;
final class InvitationRecordActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.mine.invite.InvitationRecordActivity a;

    InvitationRecordActivity$initLiveData$2(com.yunke.helper.ui.mine.invite.InvitationRecordActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.InvitationInformationEntity p8)
    {
        String v0_3 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.L(this.a);
        String v2 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvWalletLeft.setText(String.valueOf((((double) p8.getWithdrawal()) / 4636737291354636288)));
        String v0_2 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.L(this.a);
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvWalletRight.setText(String.valueOf((((double) p8.getBalance()) / 4636737291354636288)));
        String v0_5 = p8.getMemberPercent();
        int v1_2 = v0_5.size();
        int v4 = 0;
        while (v4 < v1_2) {
            int v6_1;
            com.yunke.common.net.entity.InvitationInformationEntity$MemberPercent v5_1 = v0_5.get(v4);
            if ((v4 % 2) != 0) {
                v6_1 = 0;
            } else {
                v6_1 = 1;
            }
            ((com.yunke.common.net.entity.InvitationInformationEntity$MemberPercent) v5_1).setEvenNumber(v6_1);
            v4++;
        }
        String v0_7 = com.yunke.helper.ui.mine.invite.InvitationRecordActivity.N(this.a);
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mVipAdapter");
        }
        v2.setNewInstance(p8.getMemberPercent());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.InvitationInformationEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
