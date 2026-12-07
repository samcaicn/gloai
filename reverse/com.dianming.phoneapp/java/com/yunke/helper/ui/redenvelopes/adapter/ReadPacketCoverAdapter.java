package com.yunke.helper.ui.redenvelopes.adapter;
public final class ReadPacketCoverAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable = 8;
    private String coverId;

    static ReadPacketCoverAdapter()
    {
        return;
    }

    public ReadPacketCoverAdapter()
    {
        super(2131559696, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        int v0_8 = p4.itemView.findViewById(2131362335);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "holder.itemView.findViewById(R.id.cl_cover)");
        int v0_1 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_8);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.getId(), this.coverId)) {
            v0_1.setBackground(0);
            p4.setVisible(2131366257, 0);
        } else {
            p4.setVisible(2131366257, 1);
            v0_1.setBackground(this.getContext().getDrawable(2131230954));
        }
        com.bumptech.glide.b.F(this.getContext()).O(com.yunke.common.utils.o.e(p5.getThumbnailUrl())).p1(((android.widget.ImageView) p4.itemView.findViewById(2131363521)));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.redenvelopes.RedEnvelopesCoverEntity) p2));
        return;
    }

    public final void updateSelected(String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "coverId");
        this.coverId = p2;
        return;
    }
}
