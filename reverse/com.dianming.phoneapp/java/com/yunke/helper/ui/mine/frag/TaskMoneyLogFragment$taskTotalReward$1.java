package com.yunke.helper.ui.mine.frag;
public final class TaskMoneyLogFragment$taskTotalReward$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment a;

    TaskMoneyLogFragment$taskTotalReward$1(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "body");
        if ((p7.getData() != null) && (((com.yunke.common.net.entity.TaskTotalRewardEntity) p7.getData()).getWithdrawable() != null)) {
            int v0_3 = ((com.yunke.common.net.entity.TaskTotalRewardEntity) p7.getData()).getCount();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "body.data.count");
            if (v0_3.intValue() > 0) {
                int v0_7;
                int v0_6 = com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.s(this.a);
                if (v0_6 == 0) {
                    v0_7 = 0;
                } else {
                    v0_7 = v0_6.tvMoney;
                }
                if (v0_7 != 0) {
                    v0_7.setText(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.u(this.a, (((double) ((com.yunke.common.net.entity.TaskTotalRewardEntity) p7.getData()).getWithdrawable().intValue()) / 4636737291354636288)));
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
