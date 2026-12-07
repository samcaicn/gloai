package com.yunke.helper.ui.mine;
public final class WithdrawalActivity$taskTotalReward$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.WithdrawalActivity a;

    WithdrawalActivity$taskTotalReward$1(com.yunke.helper.ui.mine.WithdrawalActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "body");
        if ((p7.getData() != null) && (((com.yunke.common.net.entity.TaskTotalRewardEntity) p7.getData()).getWithdrawable() != null)) {
            int v0_3 = ((com.yunke.common.net.entity.TaskTotalRewardEntity) p7.getData()).getWithdrawable();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "body.data.withdrawable");
            if (v0_3.intValue() > 0) {
                int v0_9;
                int v0_5 = this.a;
                String v2_2 = ((com.yunke.common.net.entity.TaskTotalRewardEntity) p7.getData()).getWithdrawable();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "body.data.withdrawable");
                com.yunke.helper.ui.mine.WithdrawalActivity.M(v0_5, v2_2.intValue());
                int v0_8 = com.yunke.helper.ui.mine.WithdrawalActivity.K(this.a);
                if (v0_8 == 0) {
                    v0_9 = 0;
                } else {
                    v0_9 = v0_8.tvHintMessage;
                }
                if (v0_9 != 0) {
                    String v7_5 = com.yunke.helper.ui.mine.WithdrawalActivity.L(this.a, (((double) ((com.yunke.common.net.entity.TaskTotalRewardEntity) p7.getData()).getWithdrawable().intValue()) / 4636737291354636288));
                    StringBuilder v1_4 = new StringBuilder();
                    v1_4.append("当前可提现余额¥");
                    v1_4.append(v7_5);
                    v0_9.setText(v1_4.toString());
                }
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
