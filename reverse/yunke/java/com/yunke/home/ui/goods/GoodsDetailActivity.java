package com.yunke.home.ui.goods;
public final class GoodsDetailActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.goods.GoodsDetailActivity$Companion Companion;
    public com.yunke.home.databinding.ActivityGoodsDetailBinding a;

    static GoodsDetailActivity()
    {
        com.yunke.home.ui.goods.GoodsDetailActivity.Companion = new com.yunke.home.ui.goods.GoodsDetailActivity$Companion(0);
        return;
    }

    public GoodsDetailActivity()
    {
        return;
    }

    public static final synthetic com.yunke.home.databinding.ActivityGoodsDetailBinding n(com.yunke.home.ui.goods.GoodsDetailActivity p0)
    {
        return p0.a;
    }

    public Integer layout()
    {
        return Integer.valueOf(com.yunke.home.R$layout.activity_goods_detail);
    }

    public bridge synthetic Object layout()
    {
        return this.layout();
    }

    public final void o(java.util.List p10)
    {
        int v0_0 = this.a;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_0 = 0;
        }
        v0_0.llDetailPics.removeAllViews();
        if (!p10.isEmpty()) {
            int v0_4 = ((int) (((float) 200) * this.getResources().getDisplayMetrics().density));
            int v3_6 = ((int) (((float) 8) * this.getResources().getDisplayMetrics().density));
            java.util.Iterator v10_1 = p10.iterator();
            while (v10_1.hasNext()) {
                android.widget.LinearLayout v4_5 = ((String) v10_1.next());
                android.widget.ImageView v5_1 = new android.widget.ImageView(this);
                com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions v6_1 = new android.widget.LinearLayout$LayoutParams(-1, -2);
                v6_1.topMargin = v3_6;
                v5_1.setMinimumHeight(v0_4);
                v5_1.setLayoutParams(v6_1);
                v5_1.setScaleType(android.widget.ImageView$ScaleType.FIT_CENTER);
                v5_1.setAdjustViewBounds(1);
                ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this).load(v4_5).fitCenter()).placeholder(com.yunke.home.R$drawable.bg_ff_5)).error(com.yunke.home.R$drawable.bg_ff_5)).transition(com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions.withCrossFade()).into(v5_1);
                android.widget.LinearLayout v4_14 = this.a;
                if (v4_14 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                    v4_14 = 0;
                }
                v4_14.llDetailPics.addView(v5_1);
            }
        }
        return;
    }

    public final void p(com.yunke.home.model.response.Goods p15)
    {
        java.util.ArrayList v0_0 = this.a;
        Object v2_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_0 = 0;
        }
        v0_0.tvGoodsTitle.setText(p15.getName());
        java.util.ArrayList v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_1 = 0;
        }
        java.util.ArrayList v0_2 = v0_1.tvGoodsPrice;
        int v3_7 = p15.getPriceDisplay();
        boolean v4_8 = new StringBuilder();
        v4_8.append("¥");
        v4_8.append(v3_7);
        v0_2.setText(v4_8.toString());
        java.util.ArrayList v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_5 = 0;
        }
        java.util.ArrayList v0_6 = v0_5.tvLandUrl;
        int v3_12 = p15.getGoods_url();
        if (kotlin.text.StringsKt__StringsKt.W(v3_12)) {
            v3_12 = 0;
        }
        boolean v4_10 = "暂无";
        if (v3_12 == 0) {
            v3_12 = "暂无";
        }
        int v3_13;
        v0_6.setText(v3_12);
        java.util.ArrayList v0_7 = p15.getExt();
        if (v0_7 == null) {
            v3_13 = 0;
        } else {
            v3_13 = v0_7.getFirst_category();
        }
        int v5_4;
        if (v0_7 == null) {
            v5_4 = 0;
        } else {
            v5_4 = v0_7.getBig_category();
        }
        int v6_8 = this.a;
        if (v6_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v6_8 = 0;
        }
        int v6_9 = v6_8.tvCategory;
        if ((v3_13 == 0) || (v5_4 == 0)) {
            if (v3_13 != 0) {
                v4_10 = v3_13;
            }
        } else {
            boolean v4_12 = new StringBuilder();
            v4_12.append(v3_13);
            v4_12.append(" / ");
            v4_12.append(v5_4);
            v4_10 = v4_12.toString();
        }
        v6_9.setText(v4_10);
        int v3_15 = this.a;
        if (v3_15 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v3_15 = 0;
        }
        int v3_16 = v3_15.tvSaleTipsLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_16, "tvSaleTipsLabel");
        boolean v4_14 = this.a;
        if (!v4_14) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v4_14 = 0;
        }
        int v5_6;
        boolean v4_15 = v4_14.tvSaleTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_15, "tvSaleTips");
        if (v0_7 == null) {
            v5_6 = 0;
        } else {
            v5_6 = v0_7.getSale_tips();
        }
        this.q(v3_16, v4_15, v5_6);
        int v3_18 = this.a;
        if (v3_18 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v3_18 = 0;
        }
        int v3_19 = v3_18.tvDiscountsLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_19, "tvDiscountsLabel");
        boolean v4_17 = this.a;
        if (!v4_17) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v4_17 = 0;
        }
        int v5_0;
        boolean v4_18 = v4_17.tvDiscounts;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_18, "tvDiscounts");
        if (v0_7 == null) {
            v5_0 = 0;
        } else {
            v5_0 = v0_7.getDiscounts();
        }
        this.q(v3_19, v4_18, v5_0);
        int v3_0 = this.a;
        if (v3_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v3_0 = 0;
        }
        int v3_1 = v3_0.tvSalesGuaranteeLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "tvSalesGuaranteeLabel");
        boolean v4_1 = this.a;
        if (!v4_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v4_1 = 0;
        }
        boolean v4_3;
        int v1_1 = v4_1.tvSalesGuarantee;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "tvSalesGuarantee");
        if (v0_7 == null) {
            v4_3 = 0;
        } else {
            v4_3 = v0_7.getSales_guarantee();
        }
        this.q(v3_1, v1_1, v4_3);
        int v3_2 = kotlin.text.StringsKt__StringsKt.z0(p15.getPreview(), new String[] {"、"}), 0, 0, 6, 0);
        boolean v4_5 = new java.util.ArrayList(kotlin.collections.p.t(v3_2, 10));
        int v3_3 = v3_2.iterator();
        while (v3_3.hasNext()) {
            v4_5.add(kotlin.text.StringsKt__StringsKt.T0(((String) v3_3.next())).toString());
        }
        int v3_5 = new java.util.ArrayList();
        int v6_3 = v4_5.size();
        int v7_1 = 0;
        String v8_1 = 0;
        while (v8_1 < v6_3) {
            String[] v9_2 = v4_5.get(v8_1);
            v8_1++;
            if (((String) v9_2).length() > 0) {
                v3_5.add(v9_2);
            }
        }
        if (v3_5.isEmpty()) {
            java.util.ArrayList v15_1 = p15.getGoods_pic_raw();
            if (!kotlin.text.StringsKt__StringsKt.W(v15_1)) {
                v2_0 = v15_1;
            }
            java.util.ArrayList v15_2;
            if (v2_0 == null) {
                v15_2 = kotlin.collections.o.j();
            } else {
                v15_2 = kotlin.collections.n.e(v2_0);
                if (v15_2 == null) {
                }
            }
            v3_5 = v15_2;
        }
        java.util.ArrayList v15_4;
        this.r(v3_5);
        if (v0_7 == null) {
            v15_4 = kotlin.collections.o.j();
        } else {
            String v8_2 = v0_7.getDetails();
            if (v8_2 == null) {
            } else {
                java.util.ArrayList v15_3 = kotlin.text.StringsKt__StringsKt.z0(v8_2, new String[] {"、"}), 0, 0, 6, 0);
                if (v15_3 == null) {
                } else {
                    java.util.ArrayList v0_4 = new java.util.ArrayList(kotlin.collections.p.t(v15_3, 10));
                    java.util.ArrayList v15_5 = v15_3.iterator();
                    while (v15_5.hasNext()) {
                        v0_4.add(kotlin.text.StringsKt__StringsKt.T0(((String) v15_5.next())).toString());
                    }
                    v15_4 = new java.util.ArrayList();
                    int v1_5 = v0_4.size();
                    while (v7_1 < v1_5) {
                        Object v2_1 = v0_4.get(v7_1);
                        v7_1++;
                        if (((String) v2_1).length() > 0) {
                            v15_4.add(v2_1);
                        }
                    }
                }
            }
        }
        this.o(v15_4);
        return;
    }

    public final void q(android.widget.TextView p1, android.widget.TextView p2, String p3)
    {
        if ((p3 != null) && (!kotlin.text.StringsKt__StringsKt.W(p3))) {
            p1.setVisibility(0);
            p2.setVisibility(0);
            p2.setText(p3);
            return;
        } else {
            p1.setVisibility(8);
            p2.setVisibility(8);
            return;
        }
    }

    public final void r(java.util.List p7)
    {
        if (p7.isEmpty()) {
            p7 = kotlin.collections.n.e("");
        }
        androidx.viewpager2.widget.ViewPager2 v0_1 = this.a;
        com.yunke.home.ui.goods.GoodsDetailActivity$setupMainPager$2 v1_0 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_1 = 0;
        }
        v0_1.vpMainPics.setAdapter(new com.yunke.home.ui.goods.GoodsDetailActivity$MainPicAdapter(p7, new com.yunke.home.ui.goods.GoodsDetailActivity$setupMainPager$1(this)));
        androidx.viewpager2.widget.ViewPager2 v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_3 = 0;
        }
        androidx.viewpager2.widget.ViewPager2 v0_4 = v0_3.tvPageIndicator;
        int v3_2 = p7.size();
        int v4_3 = new StringBuilder();
        v4_3.append("1/");
        v4_3.append(v3_2);
        v0_4.setText(v4_3.toString());
        androidx.viewpager2.widget.ViewPager2 v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_5 = 0;
        }
        int v3_5;
        if (p7.size() > 1) {
            v3_5 = 0;
        } else {
            v3_5 = 8;
        }
        v0_5.tvPageIndicator.setVisibility(v3_5);
        androidx.viewpager2.widget.ViewPager2 v0_7 = this.a;
        if (v0_7 != null) {
            v1_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
        }
        v1_0.vpMainPics.registerOnPageChangeCallback(new com.yunke.home.ui.goods.GoodsDetailActivity$setupMainPager$2(this, p7));
        return;
    }

    public void setupViews(android.os.Bundle p3)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        com.yunke.home.model.response.Goods v3_1 = com.yunke.home.databinding.ActivityGoodsDetailBinding.bind(this.findViewById(com.yunke.home.R$id.goods_detail_root));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "bind(...)");
        this.a = v3_1;
        com.yunke.home.model.response.Goods v3_4 = ((com.yunke.home.model.response.Goods) this.getIntent().getParcelableExtra("key_goods"));
        if (v3_4 != null) {
            com.hjq.bar.TitleBar v0_3 = this.a;
            if (v0_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                v0_3 = 0;
            }
            v0_3.titleBar.t(new com.yunke.home.ui.goods.GoodsDetailActivity$a(this));
            this.p(v3_4);
            return;
        } else {
            this.finish();
            return;
        }
    }
}
