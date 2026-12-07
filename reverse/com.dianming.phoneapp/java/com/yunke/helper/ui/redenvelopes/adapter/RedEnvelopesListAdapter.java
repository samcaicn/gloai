package com.yunke.helper.ui.redenvelopes.adapter;
public final class RedEnvelopesListAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static RedEnvelopesListAdapter()
    {
        return;
    }

    public RedEnvelopesListAdapter()
    {
        super(2131559697, 0, 2, 0);
        return;
    }

    private final String getNoMoreThanTwoDigits(double p3)
    {
        java.text.DecimalFormat v0_1 = new java.text.DecimalFormat("0.00");
        v0_1.setRoundingMode(java.math.RoundingMode.FLOOR);
        return v0_1.format(p3);
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p5, com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity p6)
    {
        int v0_12;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        p5.setText(2131365267, com.yunke.common.utils.e.N(p6.getCreateTime(), "yyyy.MM.dd HH:mm"));
        p5.setText(2131365549, this.getNoMoreThanTwoDigits((((double) p6.getAmount()) / 4636737291354636288)));
        ((com.bumptech.glide.l) com.bumptech.glide.b.F(this.getContext()).O(p6.getCoverUrl()).i()).p1(((android.widget.ImageView) p5.itemView.findViewById(2131363521)));
        if (p6.getType() != 1) {
            v0_12 = "普通红包";
        } else {
            v0_12 = "拼手气红包";
        }
        p5.setText(2131365757, v0_12);
        String v6_1 = p6.getPaidPeopleNum();
        int v0_14 = new StringBuilder();
        v0_14.append(v6_1);
        v0_14.append("人已抢");
        p5.setText(2131365675, v0_14.toString());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.redenvelopes.SendRedEnvelopeResultEntity) p2));
        return;
    }
}
