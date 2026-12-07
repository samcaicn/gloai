package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarDigitalGoodsAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public ShopCarDigitalGoodsAdapter(j4.l p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onModifyClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onDeleteClick");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsAdapter p0, com.yunke.api.rpa.model.DigitalGoodsBinding p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsAdapter.y(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsAdapter p0, com.yunke.api.rpa.model.DigitalGoodsBinding p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsAdapter.x(p0, p1, p2);
        return;
    }

    public static final void x(com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsAdapter p0, com.yunke.api.rpa.model.DigitalGoodsBinding p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.b.invoke(p1);
        return;
    }

    public static final void y(com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsAdapter p0, com.yunke.api.rpa.model.DigitalGoodsBinding p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        p0.c.invoke(p1);
        return;
    }

    public bridge synthetic void o(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2, int p3)
    {
        this.w(p1, ((com.yunke.api.rpa.model.DigitalGoodsBinding) p2), p3);
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p4, com.yunke.api.rpa.model.DigitalGoodsBinding p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        android.widget.ImageView v4_2 = ((com.yunke.home.databinding.ItemShopCarDigitalGoodsBinding) p4.a());
        v4_2.tvName.setText(p5.getGoodsName());
        com.yunke.home.ui.liveStream.shopcar.e v6_1 = v4_2.tvGoodsId;
        com.yunke.home.ui.liveStream.shopcar.d v0_0 = p5.getGoodsId();
        int v1_1 = new StringBuilder();
        v1_1.append("ID: ");
        v1_1.append(v0_0);
        v6_1.setText(v1_1.toString());
        com.yunke.home.ui.liveStream.shopcar.e v6_3 = p5.getCover();
        if ((v6_3 != null) && (v6_3.length() != 0)) {
            ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(v4_2.ivCover).load(p5.getCover()).placeholder(com.yunke.home.R$drawable.icon_video_url)).error(com.yunke.home.R$drawable.icon_video_url)).into(v4_2.ivCover);
        } else {
            v4_2.ivCover.setImageResource(com.yunke.home.R$drawable.icon_video_url);
        }
        com.yunke.home.ui.liveStream.shopcar.e v6_13 = p5.getProductIndex();
        if (v6_13.length() == 0) {
            v6_13 = "x";
        }
        com.yunke.home.ui.liveStream.shopcar.d v0_8 = v4_2.tvShowRule;
        int v1_3 = new StringBuilder();
        v1_3.append("弹出第<font color=\'#0375FF\'>");
        v1_3.append(v6_13);
        v1_3.append("</font>个商品");
        v0_8.setText(android.text.Html.fromHtml(v1_3.toString(), 0));
        v4_2.slRule.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.d(this, p5));
        v4_2.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.e(this, p5));
        return;
    }

    public com.yunke.home.databinding.ItemShopCarDigitalGoodsBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemShopCarDigitalGoodsBinding v0_3 = com.yunke.home.databinding.ItemShopCarDigitalGoodsBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
