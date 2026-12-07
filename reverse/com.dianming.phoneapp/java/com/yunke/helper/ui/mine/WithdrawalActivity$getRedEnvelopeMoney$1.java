package com.yunke.helper.ui.mine;
public final class WithdrawalActivity$getRedEnvelopeMoney$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.WithdrawalActivity a;

    WithdrawalActivity$getRedEnvelopeMoney$1(com.yunke.helper.ui.mine.WithdrawalActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.redenvelopes.RedEnvelopesEntityBalance p7)
    {
        if ((p7 != null) && (p7.getData() > 0)) {
            int v0_2;
            com.yunke.helper.ui.mine.WithdrawalActivity.M(this.a, ((int) p7.getData()));
            int v0_1 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
            if (v0_1 == 0) {
                v0_2 = 0;
            } else {
                v0_2 = v0_1.tvHintMessage;
            }
            if (v0_2 != 0) {
                String v7_1 = com.yunke.helper.ui.mine.WithdrawalActivity.L(this.a, (((double) p7.getData()) / 4636737291354636288));
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("当前可提现余额¥");
                v1_2.append(v7_1);
                v0_2.setText(v1_2.toString());
            }
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.redenvelopes.RedEnvelopesEntityBalance) p1));
        return;
    }
}
