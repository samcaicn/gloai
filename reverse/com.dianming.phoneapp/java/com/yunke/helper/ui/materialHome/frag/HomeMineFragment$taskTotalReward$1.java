package com.yunke.helper.ui.materialHome.frag;
public final class HomeMineFragment$taskTotalReward$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$taskTotalReward$1(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "body");
        if ((p8.getData() != null) && (((com.yunke.common.net.entity.TaskTotalRewardEntity) p8.getData()).getWithdrawable() != null)) {
            String v0_3 = ((com.yunke.common.net.entity.TaskTotalRewardEntity) p8.getData()).getCount();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "body.data.count");
            if (v0_3.intValue() > 0) {
                String v0_5 = this.a;
                String v2_0 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.u(v0_5);
                double v3_2 = ((com.yunke.common.net.entity.TaskTotalRewardEntity) p8.getData()).getWithdrawable();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "body.data.withdrawable");
                com.yunke.helper.ui.materialHome.frag.HomeMineFragment.x(v0_5, (v2_0 + v3_2.intValue()));
                String v0_7 = this.a;
                String v2_2 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.o(v0_7);
                com.yunke.view.YunkeNumberTextView v8_3 = ((com.yunke.common.net.entity.TaskTotalRewardEntity) p8.getData()).getCount();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "body.data.count");
                com.yunke.helper.ui.materialHome.frag.HomeMineFragment.w(v0_7, (v2_2 + v8_3.intValue()));
                com.yunke.view.YunkeNumberTextView v8_6 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                String v0_8 = 0;
                if (v8_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_6 = 0;
                }
                String v2_4 = this.a;
                v8_6.tvWithdrawalMoney.setText(v2_4.I((((double) com.yunke.helper.ui.materialHome.frag.HomeMineFragment.u(v2_4)) / 4636737291354636288)));
                com.yunke.view.YunkeNumberTextView v8_9 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
                if (v8_9 != null) {
                    v0_8 = v8_9;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                String v0_11 = this.a;
                v0_8.tvAccountMoney.setText(v0_11.I((((double) com.yunke.helper.ui.materialHome.frag.HomeMineFragment.o(v0_11)) / 4636737291354636288)));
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
