package com.yunke.helper.ui.materialHome.frag;
public final class HomeMineFragment$getAmountOfMoney$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$getAmountOfMoney$1(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p11)
    {
        if (p11 != null) {
            java.util.Objects.toString(p11.getData());
            if (p11.getData() != null) {
                String v0_11 = this.a;
                com.yunke.helper.ui.materialHome.frag.HomeMineFragment.x(v0_11, (com.yunke.helper.ui.materialHome.frag.HomeMineFragment.u(v0_11) + ((int) ((com.yunke.common.net.entity.WalletEntity) p11.getData()).getBalance())));
                String v0_2 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                double v1_1 = 0;
                if (v0_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_2 = 0;
                }
                int v3_0 = this.a;
                v0_2.tvWithdrawalMoney.setText(v3_0.I((((double) com.yunke.helper.ui.materialHome.frag.HomeMineFragment.u(v3_0)) / 4636737291354636288)));
                if (((com.yunke.common.net.entity.WalletEntity) p11.getData()).getWithdrawal() > 0) {
                    String v0_7 = this.a;
                    com.yunke.helper.ui.materialHome.frag.HomeMineFragment.w(v0_7, (com.yunke.helper.ui.materialHome.frag.HomeMineFragment.o(v0_7) + ((int) ((com.yunke.common.net.entity.WalletEntity) p11.getData()).getWithdrawal())));
                }
                com.yunke.view.YunkeNumberTextView v11_5 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                if (v11_5 != null) {
                    v1_1 = v11_5;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                String v0_9 = this.a;
                v1_1.tvAccountMoney.setText(v0_9.I((((double) com.yunke.helper.ui.materialHome.frag.HomeMineFragment.o(v0_9)) / 4636737291354636288)));
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
