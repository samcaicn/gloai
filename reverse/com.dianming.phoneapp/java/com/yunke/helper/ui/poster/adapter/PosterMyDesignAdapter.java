package com.yunke.helper.ui.poster.adapter;
public final class PosterMyDesignAdapter extends com.chad.library.adapter.base.BaseQuickAdapter implements com.chad.library.adapter.base.module.LoadMoreModule {
    public static final int $stable;

    static PosterMyDesignAdapter()
    {
        return;
    }

    public PosterMyDesignAdapter()
    {
        super(2131559686, 0, 2, 0);
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p4, com.yunke.common.net.entity.PosterEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        com.bumptech.glide.b.F(this.getContext()).X(((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) ((com.bumptech.glide.request.i) new com.bumptech.glide.request.i().w0(-2147483648, -2147483648)).x(2131231034)).x0(2131231034))).O(com.yunke.common.utils.o.e(p5.getAliossUrl())).V0(com.bumptech.glide.request.i.U0(new com.bumptech.glide.load.resource.bitmap.g0(20))).p1(((android.widget.ImageView) p4.itemView.findViewById(2131363693)));
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.common.net.entity.PosterEntity) p2));
        return;
    }
}
