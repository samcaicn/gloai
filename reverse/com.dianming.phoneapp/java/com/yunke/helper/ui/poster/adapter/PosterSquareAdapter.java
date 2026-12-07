package com.yunke.helper.ui.poster.adapter;
public final class PosterSquareAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable;

    static PosterSquareAdapter()
    {
        return;
    }

    public PosterSquareAdapter()
    {
        super(2131559687, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.helper.ui.poster.data.PosterSquareData p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "item");
        p3.setText(2131366050, p4.h());
        com.bumptech.glide.b.F(this.getContext()).M(Integer.valueOf(p4.g())).p1(((android.widget.ImageView) p3.itemView.findViewById(2131363693)));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.ui.poster.data.PosterSquareData) p2));
        return;
    }
}
