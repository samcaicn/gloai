package com.yunke.home.ui.goods;
public final class GoodsChooseAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public Long c;

    public GoodsChooseAdapter(j4.l p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onItemClick");
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.goods.GoodsChooseAdapter p0, com.yunke.home.model.response.GoodsBean p1, android.view.View p2)
    {
        com.yunke.home.ui.goods.GoodsChooseAdapter.w(p0, p1, p2);
        return;
    }

    public static final void w(com.yunke.home.ui.goods.GoodsChooseAdapter p0, com.yunke.home.model.response.GoodsBean p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.b.invoke(p1);
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.model.response.GoodsBean) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p8, com.yunke.home.model.response.GoodsBean p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "item");
        com.yunke.home.ui.goods.e v0_5 = com.yunke.home.model.db.goods.GoodsMapperKt.toGoods(p9);
        androidx.constraintlayout.widget.ConstraintLayout v8_3 = ((com.yunke.home.databinding.ItemGoodsBinding) p8.a());
        v8_3.tvGoodsName.setText(v0_5.getName());
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = v8_3.tvGoodsPrice;
        int v2_2 = v0_5.getPriceDisplay();
        android.widget.ImageView v3_1 = new StringBuilder();
        v3_1.append("¥");
        v3_1.append(v2_2);
        v1_2.setText(v3_1.toString());
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v8_3.tvBadgeId;
        int v2_5 = kotlin.text.v.d1(v0_5.getName(), 12);
        if (v2_5.length() < v0_5.getName().length()) {
            android.widget.ImageView v3_5 = new StringBuilder();
            v3_5.append(v2_5);
            v3_5.append("…");
            v2_5 = v3_5.toString();
        }
        android.widget.ImageView v3_7 = new StringBuilder();
        v3_7.append("ID: ");
        v3_7.append(v2_5);
        v1_3.setText(v3_7.toString());
        int v2_0 = 8;
        v8_3.tvGoodsOriginPrice.setVisibility(8);
        com.yunke.home.ui.goods.e v0_6 = v0_5.getFirstPreviewUrl();
        if ((v0_6 != null) && (v0_6.length() != 0)) {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(v8_3.ivGoodsPic).load(v0_6).placeholder(com.yunke.home.R$drawable.bg_goods_image_placeholder)).error(com.yunke.home.R$drawable.bg_goods_image_placeholder)).transition(com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions.withCrossFade()).into(v8_3.ivGoodsPic);
        } else {
            v8_3.ivGoodsPic.setImageResource(0);
            v8_3.ivGoodsPic.setBackgroundResource(com.yunke.home.R$drawable.bg_goods_image_placeholder);
        }
        com.yunke.home.ui.goods.e v0_18;
        v8_3.ivGoodsMore.setVisibility(8);
        android.widget.ImageView v3_16 = p9.getId();
        com.yunke.home.ui.goods.e v0_16 = this.c;
        if ((v0_16 == null) || (v3_16 != v0_16.longValue())) {
            v0_18 = 0;
        } else {
            v0_18 = 1;
        }
        if (v0_18 != null) {
            v2_0 = 0;
        }
        com.yunke.home.ui.goods.e v0_1;
        v8_3.ivCheck.setVisibility(v2_0);
        v8_3.getRoot().setSelected(v0_18);
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = v8_3.getRoot();
        if (v0_18 == null) {
            v0_1 = com.yunke.home.R$drawable.bg_ff_5;
        } else {
            v0_1 = com.yunke.home.R$drawable.bg_f7f8fa_5;
        }
        v1_1.setBackgroundResource(v0_1);
        v8_3.getRoot().setOnClickListener(new com.yunke.home.ui.goods.e(this, p9));
        return;
    }

    public com.yunke.home.databinding.ItemGoodsBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemGoodsBinding v0_1 = com.yunke.home.databinding.ItemGoodsBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }

    public final void y(Long p2)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, p2)) {
            this.c = p2;
            this.notifyDataSetChanged();
            return;
        } else {
            return;
        }
    }
}
