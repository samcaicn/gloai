package com.yunke.home.databinding;
public final class ActivityGoodsDetailBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout goodsDetailRoot;
    public final android.widget.LinearLayout llDetailPics;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvCategory;
    public final android.widget.TextView tvCategoryLabel;
    public final android.widget.TextView tvDiscounts;
    public final android.widget.TextView tvDiscountsLabel;
    public final android.widget.TextView tvGoodsPrice;
    public final android.widget.TextView tvGoodsTitle;
    public final android.widget.TextView tvLandUrl;
    public final android.widget.TextView tvLandUrlLabel;
    public final android.widget.TextView tvPageIndicator;
    public final android.widget.TextView tvSaleTips;
    public final android.widget.TextView tvSaleTipsLabel;
    public final android.widget.TextView tvSalesGuarantee;
    public final android.widget.TextView tvSalesGuaranteeLabel;
    public final androidx.viewpager2.widget.ViewPager2 vpMainPics;

    private ActivityGoodsDetailBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.LinearLayout p3, com.hjq.bar.TitleBar p4, android.widget.TextView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11, android.widget.TextView p12, android.widget.TextView p13, android.widget.TextView p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, androidx.viewpager2.widget.ViewPager2 p18)
    {
        this.rootView = p1;
        this.goodsDetailRoot = p2;
        this.llDetailPics = p3;
        this.titleBar = p4;
        this.tvCategory = p5;
        this.tvCategoryLabel = p6;
        this.tvDiscounts = p7;
        this.tvDiscountsLabel = p8;
        this.tvGoodsPrice = p9;
        this.tvGoodsTitle = p10;
        this.tvLandUrl = p11;
        this.tvLandUrlLabel = p12;
        this.tvPageIndicator = p13;
        this.tvSaleTips = p14;
        this.tvSaleTipsLabel = p15;
        this.tvSalesGuarantee = p16;
        this.tvSalesGuaranteeLabel = p17;
        this.vpMainPics = p18;
        return;
    }

    public static com.yunke.home.databinding.ActivityGoodsDetailBinding bind(android.view.View p19)
    {
        NullPointerException v2_0 = com.yunke.home.R$id.ll_detail_pics;
        android.widget.LinearLayout v3_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
        if (v3_1 != null) {
            v2_0 = com.yunke.home.R$id.title_bar;
            com.hjq.bar.TitleBar v4_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
            if (v4_1 != null) {
                v2_0 = com.yunke.home.R$id.tv_category;
                android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                if (v5_1 != null) {
                    v2_0 = com.yunke.home.R$id.tv_category_label;
                    android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                    if (v6_1 != null) {
                        v2_0 = com.yunke.home.R$id.tv_discounts;
                        android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                        if (v7_1 != null) {
                            v2_0 = com.yunke.home.R$id.tv_discounts_label;
                            android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                            if (v8_1 != null) {
                                v2_0 = com.yunke.home.R$id.tv_goods_price;
                                android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                                if (v9_1 != null) {
                                    v2_0 = com.yunke.home.R$id.tv_goods_title;
                                    android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                                    if (v10_1 != null) {
                                        v2_0 = com.yunke.home.R$id.tv_land_url;
                                        android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                                        if (v11_1 != null) {
                                            v2_0 = com.yunke.home.R$id.tv_land_url_label;
                                            android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                                            if (v12_1 != null) {
                                                v2_0 = com.yunke.home.R$id.tv_page_indicator;
                                                android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                                                if (v13_1 != null) {
                                                    v2_0 = com.yunke.home.R$id.tv_sale_tips;
                                                    android.widget.TextView v14_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                                                    if (v14_1 != null) {
                                                        v2_0 = com.yunke.home.R$id.tv_sale_tips_label;
                                                        android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                                                        if (v15_1 != null) {
                                                            v2_0 = com.yunke.home.R$id.tv_sales_guarantee;
                                                            android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                                                            if (v16_1 != null) {
                                                                v2_0 = com.yunke.home.R$id.tv_sales_guarantee_label;
                                                                android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                                                                if (v17_1 != null) {
                                                                    v2_0 = com.yunke.home.R$id.vp_main_pics;
                                                                    androidx.viewpager2.widget.ViewPager2 v18_1 = ((androidx.viewpager2.widget.ViewPager2) androidx.viewbinding.ViewBindings.findChildViewById(p19, v2_0));
                                                                    if (v18_1 != null) {
                                                                        return new com.yunke.home.databinding.ActivityGoodsDetailBinding(((androidx.constraintlayout.widget.ConstraintLayout) p19), ((androidx.constraintlayout.widget.ConstraintLayout) p19), v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p19.getResources().getResourceName(v2_0)));
    }

    public static com.yunke.home.databinding.ActivityGoodsDetailBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityGoodsDetailBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityGoodsDetailBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityGoodsDetailBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_goods_detail, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityGoodsDetailBinding.bind(v2_1);
    }

    public bridge synthetic android.view.View getRoot()
    {
        return this.getRoot();
    }

    public androidx.constraintlayout.widget.ConstraintLayout getRoot()
    {
        return this.rootView;
    }
}
