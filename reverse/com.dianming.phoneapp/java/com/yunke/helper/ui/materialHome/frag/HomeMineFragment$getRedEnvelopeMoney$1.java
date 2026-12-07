package com.yunke.helper.ui.materialHome.frag;
public final class HomeMineFragment$getRedEnvelopeMoney$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$getRedEnvelopeMoney$1(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.redenvelopes.RedEnvelopesEntityBalance p6)
    {
        if (p6 != null) {
            String v0_0 = this.a;
            com.yunke.helper.ui.materialHome.frag.HomeMineFragment.x(v0_0, (com.yunke.helper.ui.materialHome.frag.HomeMineFragment.u(v0_0) + ((int) p6.getData())));
            com.yunke.view.YunkeNumberTextView v6_1 = com.yunke.helper.ui.materialHome.frag.HomeMineFragment.p(this.a);
            if (v6_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v6_1 = 0;
            }
            String v0_1 = this.a;
            v6_1.tvWithdrawalMoney.setText(v0_1.I((((double) com.yunke.helper.ui.materialHome.frag.HomeMineFragment.u(v0_1)) / 4636737291354636288)));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.redenvelopes.RedEnvelopesEntityBalance) p1));
        return;
    }
}
