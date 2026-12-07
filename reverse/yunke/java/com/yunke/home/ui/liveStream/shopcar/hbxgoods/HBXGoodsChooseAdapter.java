package com.yunke.home.ui.liveStream.shopcar.hbxgoods;
public final class HBXGoodsChooseAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final java.util.Set b;
    public final j4.l c;

    public HBXGoodsChooseAdapter(java.util.Set p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "excludedIds");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onItemClick");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static synthetic void u(j4.l p0, android.view.View p1)
    {
        com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseAdapter.x(p0, p1);
        return;
    }

    public static final synthetic j4.l v(com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseAdapter p0)
    {
        return p0.c;
    }

    public static final void x(j4.l p0, android.view.View p1)
    {
        p0.invoke(p1);
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.model.response.HBOpenGoodsItem) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.y(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p6, com.yunke.home.model.response.HBOpenGoodsItem p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseAdapter$bindItem$1$1 v0_4 = kotlin.collections.CollectionsKt___CollectionsKt.T(this.b, p7.resolvedId());
        com.yunke.home.databinding.ItemHbxGoodsChooseBinding v6_2 = ((com.yunke.home.databinding.ItemHbxGoodsChooseBinding) p6.a());
        v6_2.tvGoodsName.setText(p7.displayName());
        androidx.constraintlayout.widget.ConstraintLayout v1_1 = v6_2.tvGoodsId;
        int v2_1 = p7.resolvedId();
        if (v2_1 == 0) {
            v2_1 = "";
        }
        com.yunke.home.ui.liveStream.shopcar.hbxgoods.a v3_3 = new StringBuilder();
        v3_3.append("ID: ");
        v3_3.append(v2_1);
        v1_1.setText(v3_3.toString());
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = p7.priceDisplay();
        if (v1_2 == null) {
            v6_2.tvGoodsPrice.setVisibility(8);
        } else {
            v6_2.tvGoodsPrice.setVisibility(0);
            v6_2.tvGoodsPrice.setText(v1_2);
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_4 = p7.originPriceDisplay();
        if (v1_4 == null) {
            v6_2.tvGoodsOriginPrice.setVisibility(8);
        } else {
            v6_2.tvGoodsOriginPrice.setVisibility(0);
            v6_2.tvGoodsOriginPrice.setText(v1_4);
            androidx.constraintlayout.widget.ConstraintLayout v1_6 = v6_2.tvGoodsOriginPrice;
            v1_6.setPaintFlags((v1_6.getPaintFlags() | 16));
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_7 = p7.coverUrl();
        if ((v1_7 != null) && (v1_7.length() != 0)) {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(v6_2.ivCover).load(v1_7).placeholder(com.yunke.home.R$drawable.bg_goods_image_placeholder)).error(com.yunke.home.R$drawable.bg_goods_image_placeholder)).transition(com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions.withCrossFade()).into(v6_2.ivCover);
        } else {
            v6_2.ivCover.setImageResource(0);
            v6_2.ivCover.setBackgroundResource(com.yunke.home.R$drawable.bg_goods_image_placeholder);
        }
        com.yunke.home.ui.liveStream.shopcar.hbxgoods.a v3_12;
        androidx.constraintlayout.widget.ConstraintLayout v1_17 = v6_2.getRoot();
        if (v0_4 == null) {
            v3_12 = 1065353216;
        } else {
            v3_12 = 1053609165;
        }
        com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseAdapter$bindItem$1$1 v0_1;
        v1_17.setAlpha(v3_12);
        v6_2.getRoot().setClickable((v0_4 ^ 1));
        androidx.constraintlayout.widget.ConstraintLayout v1_19 = v6_2.getRoot();
        com.yunke.home.ui.liveStream.shopcar.hbxgoods.a v3_1 = 0;
        if (v0_4 == null) {
            v0_1 = new com.yunke.home.ui.liveStream.shopcar.hbxgoods.HBXGoodsChooseAdapter$bindItem$1$1(this, p7);
        } else {
            v0_1 = 0;
        }
        if (v0_1 != null) {
            v3_1 = new com.yunke.home.ui.liveStream.shopcar.hbxgoods.a(v0_1);
        }
        v1_19.setOnClickListener(v3_1);
        v6_2.ivCheck.setVisibility(8);
        return;
    }

    public com.yunke.home.databinding.ItemHbxGoodsChooseBinding y(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemHbxGoodsChooseBinding v0_1 = com.yunke.home.databinding.ItemHbxGoodsChooseBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
