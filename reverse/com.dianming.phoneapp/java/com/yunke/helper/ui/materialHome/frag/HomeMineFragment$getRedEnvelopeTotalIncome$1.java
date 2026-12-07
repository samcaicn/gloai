package com.yunke.helper.ui.materialHome.frag;
public final class HomeMineFragment$getRedEnvelopeTotalIncome$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$getRedEnvelopeTotalIncome$1(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p6)
    {
        if ((p6 != null) && (p6.getData() != null)) {
            String v0_3 = this.a;
            com.yunke.helper.ui.materialHome.frag.HomeMineFragment.w(v0_3, (com.yunke.helper.ui.materialHome.frag.HomeMineFragment.o(v0_3) + ((int) ((com.yunke.common.net.entity.redenvelopes.RedEnvelopesTotalIncomeEntity) p6.getData()).getTotalIncome())));
            com.yunke.view.YunkeNumberTextView v6_3 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
            if (v6_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_3 = 0;
            }
            String v0_1 = this.a;
            v6_3.tvAccountMoney.setText(v0_1.I((((double) com.yunke.helper.ui.materialHome.frag.HomeMineFragment.o(v0_1)) / 4636737291354636288)));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
