package com.yunke.home.ui.interactionbank.add;
public final class InteractionCommentTextAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {

    public InteractionCommentTextAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.u(p1, ((com.yunke.api.live.model.InteractionReplyDetail) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.v(p1, p2);
    }

    public void u(com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.api.live.model.InteractionReplyDetail p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "item");
        android.widget.ImageView v1_4 = ((com.yunke.home.databinding.LayoutAddInteractionTextItemBinding) p2.a());
        String v2_4 = v1_4.tvReplyInputNum;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "tvReplyInputNum");
        x.c.e(v2_4);
        String v2_1 = v1_4.tvReplyMaxNum;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "tvReplyMaxNum");
        x.c.e(v2_1);
        v1_4.etReplayContent.setText(p3.getReply());
        android.widget.ImageView v1_1 = v1_4.ivDelete;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "ivDelete");
        x.c.e(v1_1);
        return;
    }

    public com.yunke.home.databinding.LayoutAddInteractionTextItemBinding v(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.LayoutAddInteractionTextItemBinding v0_3 = com.yunke.home.databinding.LayoutAddInteractionTextItemBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
