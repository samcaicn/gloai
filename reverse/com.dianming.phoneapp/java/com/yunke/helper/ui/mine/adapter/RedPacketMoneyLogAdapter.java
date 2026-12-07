package com.yunke.helper.ui.mine.adapter;
public final class RedPacketMoneyLogAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static RedPacketMoneyLogAdapter()
    {
        return;
    }

    public RedPacketMoneyLogAdapter()
    {
        super(2131559681, 0, 2, 0);
        return;
    }

    private final String getNoMoreThanTwoDigits(double p3)
    {
        java.text.DecimalFormat v0_1 = new java.text.DecimalFormat("0.00");
        v0_1.setRoundingMode(java.math.RoundingMode.FLOOR);
        return v0_1.format(p3);
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p9, com.yunke.common.net.entity.redenvelopes.RedEnvelopeMoneyEntity p10)
    {
        int v0_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "item");
        if (p10.getFlowingType() != 2) {
            v0_4 = "+";
        } else {
            v0_4 = "-";
        }
        StringBuilder v1_0;
        long v2_0 = p10.getFlowingType();
        int v3 = 1;
        if (v2_0 == 1) {
            v1_0 = "抢到红包";
        } else {
            if (v2_0 == 2) {
                v1_0 = "余额提现";
            } else {
                if (v2_0 == 3) {
                } else {
                    if (v2_0 == 4) {
                        v1_0 = "红包退款";
                    } else {
                        v1_0 = "";
                    }
                }
            }
        }
        p9.setText(2131365267, com.yunke.common.utils.e.N(p10.getCreateTime(), "yyyy.MM.dd HH:mm"));
        p9.setText(2131366177, v1_0);
        if (p10.getFlowingType() != 3) {
            v3 = 0;
        }
        p9.setVisible(2131365756, v3);
        if (p10.getFlowingType() != 3) {
            StringBuilder v1_5 = this.getNoMoreThanTwoDigits((((double) p10.getBalance()) / 4636737291354636288));
            double v4_5 = new StringBuilder();
            v4_5.append("余额 ");
            v4_5.append(v1_5);
            p9.setText(2131365491, v4_5.toString());
        } else {
            p9.setText(2131365491, "");
        }
        String v10_1 = this.getNoMoreThanTwoDigits((((double) p10.getAmount()) / 4636737291354636288));
        StringBuilder v1_9 = new StringBuilder();
        v1_9.append(v0_4);
        v1_9.append(v10_1);
        p9.setText(2131365549, v1_9.toString());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.redenvelopes.RedEnvelopeMoneyEntity) p2));
        return;
    }
}
