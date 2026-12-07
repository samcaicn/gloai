package com.yunke.home.ui.goods;
public final class GoodsAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public GoodsAdapter()
    {
        this(0, 0, 3, 0);
        return;
    }

    public GoodsAdapter(j4.l p3, j4.l p4)
    {
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public synthetic GoodsAdapter(j4.l p2, j4.l p3, int p4, kotlin.jvm.internal.DefaultConstructorMarker p5)
    {
        if ((p4 & 1) != 0) {
            p2 = 0;
        }
        if ((p4 & 2) != 0) {
            p3 = 0;
        }
        this(p2, p3);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.goods.GoodsAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.goods.GoodsAdapter.x(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.goods.GoodsAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.goods.GoodsAdapter.y(p0, p1, p2);
        return;
    }

    public static final void x(com.yunke.home.ui.goods.GoodsAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.b;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public static final void y(com.yunke.home.ui.goods.GoodsAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        j4.l v0_1 = p0.c;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        }
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.model.response.Goods) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p8, com.yunke.home.model.response.Goods p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        com.yunke.home.ui.goods.d v0_5 = ((com.yunke.home.databinding.ItemGoodsBinding) p8.a());
        v0_5.tvGoodsName.setText(p9.getName());
        com.yunke.home.ui.goods.c v1_3 = v0_5.tvGoodsPrice;
        int v2_0 = p9.getPriceDisplay();
        StringBuilder v3_1 = new StringBuilder();
        v3_1.append("¥");
        v3_1.append(v2_0);
        v1_3.setText(v3_1.toString());
        com.yunke.home.ui.goods.c v1_10 = v0_5.tvBadgeId;
        int v2_3 = kotlin.text.v.d1(p9.getName(), 12);
        if (v2_3.length() < p9.getName().length()) {
            StringBuilder v3_5 = new StringBuilder();
            v3_5.append(v2_3);
            v3_5.append("…");
            v2_3 = v3_5.toString();
        }
        StringBuilder v3_7 = new StringBuilder();
        v3_7.append("ID: ");
        v3_7.append(v2_3);
        v1_10.setText(v3_7.toString());
        if ((p9.getOrigin_price() <= 0) || (p9.getOrigin_price() <= p9.getPrice())) {
            v0_5.tvGoodsOriginPrice.setVisibility(8);
        } else {
            v0_5.tvGoodsOriginPrice.setVisibility(0);
            com.yunke.home.ui.goods.c v1_15 = v0_5.tvGoodsOriginPrice;
            int v2_15 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {Double.valueOf((((double) p9.getOrigin_price()) / 4636737291354636288))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_15, "format(...)");
            StringBuilder v3_12 = new StringBuilder();
            v3_12.append("¥");
            v3_12.append(v2_15);
            v1_15.setText(v3_12.toString());
            com.yunke.home.ui.goods.c v1_17 = v0_5.tvGoodsOriginPrice;
            v1_17.setPaintFlags((v1_17.getPaintFlags() | 16));
        }
        android.widget.ImageView v9_10 = p9.getFirstPreviewUrl();
        if ((v9_10 != null) && (v9_10.length() != 0)) {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(v0_5.ivGoodsPic).load(v9_10).placeholder(com.yunke.home.R$drawable.bg_goods_image_placeholder)).error(com.yunke.home.R$drawable.bg_goods_image_placeholder)).transition(com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions.withCrossFade()).into(v0_5.ivGoodsPic);
        } else {
            v0_5.ivGoodsPic.setImageResource(com.yunke.home.R$drawable.bg_goods_image_placeholder);
        }
        v0_5.getRoot().setOnClickListener(new com.yunke.home.ui.goods.c(this, p8));
        v0_5.ivGoodsMore.setOnClickListener(new com.yunke.home.ui.goods.d(this, p8));
        return;
    }

    public com.yunke.home.databinding.ItemGoodsBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemGoodsBinding v0_1 = com.yunke.home.databinding.ItemGoodsBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
