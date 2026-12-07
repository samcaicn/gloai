package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarKeywordAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public ShopCarKeywordAdapter(j4.l p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onModifyClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onAddKeywordClick");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter.z(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter.y(p0, p1, p2);
        return;
    }

    public static final synthetic j4.l w(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter p0)
    {
        return p0.c;
    }

    public static final void y(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.b.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        return;
    }

    public static final void z(com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.removeAt(p1.getBindingAdapterPosition());
        return;
    }

    public com.yunke.home.databinding.ItemShopCarKeywordBinding A(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemShopCarKeywordBinding v0_3 = com.yunke.home.databinding.ItemShopCarKeywordBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.x(p1, ((com.yunke.api.studio.model.ShopCarKeywordVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.A(p1, p2);
    }

    public void x(com.android.lib.base.adapter.recycler.BindingViewHolder p6, com.yunke.api.studio.model.ShopCarKeywordVO p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "item");
        com.yunke.home.ui.liveStream.shopcar.i v0_5 = ((com.yunke.home.databinding.ItemShopCarKeywordBinding) p6.a());
        com.yunke.home.ui.liveStream.shopcar.h v1_0 = p7.getShowProductIndex();
        if (v1_0.length() == 0) {
            v1_0 = "x";
        }
        java.util.List v2_1 = v0_5.tvShowRule;
        com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter$bindItem$1$1 v3_1 = new StringBuilder();
        v3_1.append("触发关键词时弹出第<font color=\'#0375FF\'>");
        v3_1.append(v1_0);
        v3_1.append("</font>个商品");
        v2_1.setText(android.text.Html.fromHtml(v3_1.toString(), 0));
        ((com.yunke.home.databinding.ItemShopCarKeywordBinding) p6.a()).tvCommentWords.setAdapter(new com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordAdapter$bindItem$1$1(p6, this, p7, p7.getKeywords()));
        v0_5.slRule.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.h(this, p6));
        v0_5.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.i(this, p6));
        return;
    }
}
