package com.yunke.helper.ui.mine.invite;
final class MakeMoneyInviteActivity$initLiveData$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity a;

    MakeMoneyInviteActivity$initLiveData$3(com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.WalletEntity p6)
    {
        com.yunke.view.YunkeNumberTextView v0_0 = 0;
        if (p6 == null) {
            String v6_5 = com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity.J(this.a);
            if (v6_5 != null) {
                v0_0 = v6_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.tvBonus.setText("0");
            return;
        } else {
            com.yunke.helper.ui.databinding.ActivityMakeMoneyInviteBinding v2_1 = com.yunke.common.utils.b0.h("key_vip_info", "");
            if ((!android.text.TextUtils.isEmpty(v2_1)) && (kotlin.jvm.internal.Intrinsics.areEqual("1", ((com.yunke.common.net.entity.VipInfoEntity) new com.google.gson.Gson().fromJson(v2_1, com.yunke.common.net.entity.VipInfoEntity)).getIsVip()))) {
                com.yunke.helper.ui.databinding.ActivityMakeMoneyInviteBinding v2_7 = com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity.J(this.a);
                if (v2_7 != null) {
                    v0_0 = v2_7;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.tvBonus.setText(String.valueOf((((float) p6.getBalance()) / 1120403456)));
            }
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.WalletEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
