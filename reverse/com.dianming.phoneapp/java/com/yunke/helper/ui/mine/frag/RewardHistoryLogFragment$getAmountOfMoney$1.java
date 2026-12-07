package com.yunke.helper.ui.mine.frag;
public final class RewardHistoryLogFragment$getAmountOfMoney$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment a;

    RewardHistoryLogFragment$getAmountOfMoney$1(com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeDataEntity p3)
    {
        super.onError(p3);
        String v3_2 = com.yunke.util.GsonUtils.a.d(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("---getAmountOfMoney---onError--");
        v0_2.append(v3_2);
        com.yunke.util.j.d(v0_2.toString());
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p7)
    {
        int v0_5 = com.yunke.util.GsonUtils.a.d(p7);
        com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment v1_2 = new StringBuilder();
        v1_2.append("---getAmountOfMoney---onSuccess--");
        v1_2.append(v0_5);
        com.yunke.util.j.d(v1_2.toString());
        if ((p7 != null) && (p7.getData() != null)) {
            int v0_4;
            int v0_3 = com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment.r(this.a);
            if (v0_3 == 0) {
                v0_4 = 0;
            } else {
                v0_4 = v0_3.tvMoney;
            }
            if (v0_4 != 0) {
                v0_4.setText(com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment.s(this.a, (((double) ((com.yunke.common.net.entity.WalletEntity) p7.getData()).getBalance()) / 4636737291354636288)));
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
