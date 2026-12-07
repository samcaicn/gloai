package com.yunke.helper.ui.mine;
public final class WithdrawalActivity$getAmountOfMoney$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.WithdrawalActivity a;

    WithdrawalActivity$getAmountOfMoney$1(com.yunke.helper.ui.mine.WithdrawalActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p7)
    {
        if ((p7 != null) && (p7.getData() != null)) {
            int v0_2;
            com.yunke.helper.ui.mine.WithdrawalActivity.M(this.a, ((int) ((com.yunke.common.net.entity.WalletEntity) p7.getData()).getBalance()));
            int v0_1 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
            if (v0_1 == 0) {
                v0_2 = 0;
            } else {
                v0_2 = v0_1.tvHintMessage;
            }
            if (v0_2 != 0) {
                String v7_3 = com.yunke.helper.ui.mine.WithdrawalActivity.L(this.a, (((double) ((com.yunke.common.net.entity.WalletEntity) p7.getData()).getBalance()) / 4636737291354636288));
                StringBuilder v1_3 = new StringBuilder();
                v1_3.append("当前可提现余额¥");
                v1_3.append(v7_3);
                v0_2.setText(v1_3.toString());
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
