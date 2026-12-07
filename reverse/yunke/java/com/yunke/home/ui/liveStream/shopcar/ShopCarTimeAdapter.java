package com.yunke.home.ui.liveStream.shopcar;
public final class ShopCarTimeAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public ShopCarTimeAdapter(j4.l p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onModifyClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onSettingClick");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static final void A(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.c.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        return;
    }

    public static synthetic void u(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter.y(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter.z(p0, p1, p2);
        return;
    }

    public static synthetic void w(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter.A(p0, p1, p2);
        return;
    }

    public static final void y(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.b.invoke(Integer.valueOf(p1.getBindingAdapterPosition()));
        return;
    }

    public static final void z(com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.removeAt(p1.getBindingAdapterPosition());
        return;
    }

    public com.yunke.home.databinding.ItemShopCarTimerBinding B(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemShopCarTimerBinding v0_3 = com.yunke.home.databinding.ItemShopCarTimerBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }

    public final void C(android.widget.TextView p17, long p18, long p20)
    {
        android.content.res.Resources v2_18 = (p18 / ((long) 3600));
        String v4_1 = (p18 % ((long) 3600));
        int v8_0 = (v4_1 / ((long) 60));
        String v4_2 = (v4_1 % ((long) 60));
        long v10 = (p20 / ((long) 3600));
        android.text.SpannableStringBuilder v0_7 = (p20 % ((long) 3600));
        long v12 = (v0_7 / ((long) 60));
        android.text.SpannableStringBuilder v0_2 = (v0_7 % ((long) 60));
        int v6_4 = new com.android.lib.base.utils.SpanUtils();
        java.util.Locale v7 = java.util.Locale.ROOT;
        android.content.res.Resources v2_21 = String.format(v7, "%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v2_18)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_21, "format(...)");
        long v18_1 = v0_2;
        android.widget.TextView v1_25 = v6_4.a(v2_21).h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.home.R$color.color_0276ff, 0)).e().a("时").h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.base.R$color.text_black3, 0));
        int v3_10 = String.format(v7, "%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v8_0)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "format(...)");
        android.widget.TextView v1_30 = v1_25.a(v3_10).h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.home.R$color.color_0276ff, 0)).e().a("分").h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.base.R$color.text_black3, 0));
        String v4_6 = String.format(v7, "%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v4_2)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_6, "format(...)");
        android.widget.TextView v1_5 = v1_30.a(v4_6).h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.home.R$color.color_0276ff, 0)).e().a("秒").h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.base.R$color.text_black3, 0)).a(" 至 ").h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.base.R$color.text_black3, 0));
        int v5_8 = String.format(v7, "%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v10)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_8, "format(...)");
        android.widget.TextView v1_10 = v1_5.a(v5_8).h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.home.R$color.color_0276ff, 0)).e().a("时").h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.base.R$color.text_black3, 0));
        android.content.res.Resources v2_5 = String.format(v7, "%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v12)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "format(...)");
        android.widget.TextView v1_15 = v1_10.a(v2_5).h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.home.R$color.color_0276ff, 0)).e().a("分").h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.base.R$color.text_black3, 0));
        android.content.res.Resources v2_15 = String.format(v7, "%02d", java.util.Arrays.copyOf(new Object[] {Long.valueOf(v18_1)}), 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_15, "format(...)");
        p17.setText(v1_15.a(v2_15).h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.home.R$color.color_0276ff, 0)).e().a("秒").h(androidx.core.content.res.ResourcesCompat.getColor(p17.getResources(), com.yunke.base.R$color.text_black3, 0)).d());
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.x(p1, ((com.yunke.api.studio.model.ShopCarTimeVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.B(p1, p2);
    }

    public void x(com.android.lib.base.adapter.recycler.BindingViewHolder p10, com.yunke.api.studio.model.ShopCarTimeVO p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        com.yunke.home.databinding.ItemShopCarTimerBinding v0_3 = ((com.yunke.home.databinding.ItemShopCarTimerBinding) p10.a());
        android.text.Spanned v1_0 = p11.getShowIndex();
        android.text.Spanned v2_0 = "*";
        if (v1_0 != null) {
            if (v1_0.length() == 0) {
                v1_0 = "*";
            }
            v2_0 = v1_0;
        }
        android.text.Spanned v1_1 = v0_3.tvShowRule;
        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeAdapter v3_2 = new StringBuilder();
        v3_2.append("该时间段弹出第<font color=\'#0375FF\'>");
        v3_2.append(v2_0);
        v3_2.append("</font>个商品");
        v1_1.setText(android.text.Html.fromHtml(v3_2.toString(), 0));
        androidx.appcompat.widget.AppCompatTextView v4_1 = v0_3.tvTime;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "tvTime");
        this.C(v4_1, p11.getStartTime(), p11.getEndTime());
        v0_3.slRule.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.s(this, p10));
        v0_3.ivClose.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.t(this, p10));
        v0_3.tvSetting.setOnClickListener(new com.yunke.home.ui.liveStream.shopcar.u(this, p10));
        return;
    }
}
