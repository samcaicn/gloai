package com.yunke.helper.ui.mine.frag;
public final class RedPacketMoneyLogFragment$taskTotalReward$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment a;

    RedPacketMoneyLogFragment$taskTotalReward$1(com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.redenvelopes.RedEnvelopesEntityBalance p7)
    {
        if (p7 != null) {
            android.widget.TextView v0_1 = com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.s(this.a);
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            v0_1.tvMoney.setText(com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment.u(this.a, (((double) p7.getData()) / 4636737291354636288)));
        }
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.redenvelopes.RedEnvelopesEntityBalance) p1));
        return;
    }
}
