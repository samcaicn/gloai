package com.yunke.home.databinding;
public final class ActivityAddGoodsBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout addGoodsRoot;
    public final android.widget.TextView btnSubmit;
    public final android.widget.EditText etDiscounts;
    public final android.widget.EditText etGoodsTitle;
    public final android.widget.EditText etLandUrl;
    public final android.widget.EditText etPrice;
    public final android.widget.EditText etSaleTips;
    public final android.widget.EditText etSalesGuarantee;
    public final android.widget.FrameLayout flAddDetailPic;
    public final android.widget.FrameLayout flAddMainPic;
    public final android.widget.LinearLayout llDetailPics;
    public final android.widget.LinearLayout llMainPics;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvCategory1;
    public final android.widget.TextView tvCategory2;
    public final android.widget.TextView tvCategoryLabel;
    public final android.widget.TextView tvDiscountsCount;
    public final android.widget.TextView tvDiscountsLabel;
    public final android.widget.TextView tvLandUrlLabel;
    public final android.widget.TextView tvMainPicsHint;
    public final android.widget.TextView tvMainPicsLabel;
    public final android.widget.TextView tvPicDetailHint;
    public final android.widget.TextView tvPicDetailLabel;
    public final android.widget.TextView tvPriceLabel;
    public final android.widget.TextView tvSaleTipsCount;
    public final android.widget.TextView tvSaleTipsLabel;
    public final android.widget.TextView tvSalesGuaranteeCount;
    public final android.widget.TextView tvSalesGuaranteeLabel;
    public final android.widget.TextView tvTitleCount;
    public final android.widget.TextView tvTitleLabel;

    private ActivityAddGoodsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.TextView p3, android.widget.EditText p4, android.widget.EditText p5, android.widget.EditText p6, android.widget.EditText p7, android.widget.EditText p8, android.widget.EditText p9, android.widget.FrameLayout p10, android.widget.FrameLayout p11, android.widget.LinearLayout p12, android.widget.LinearLayout p13, com.hjq.bar.TitleBar p14, android.widget.TextView p15, android.widget.TextView p16, android.widget.TextView p17, android.widget.TextView p18, android.widget.TextView p19, android.widget.TextView p20, android.widget.TextView p21, android.widget.TextView p22, android.widget.TextView p23, android.widget.TextView p24, android.widget.TextView p25, android.widget.TextView p26, android.widget.TextView p27, android.widget.TextView p28, android.widget.TextView p29, android.widget.TextView p30, android.widget.TextView p31)
    {
        this.rootView = p1;
        this.addGoodsRoot = p2;
        this.btnSubmit = p3;
        this.etDiscounts = p4;
        this.etGoodsTitle = p5;
        this.etLandUrl = p6;
        this.etPrice = p7;
        this.etSaleTips = p8;
        this.etSalesGuarantee = p9;
        this.flAddDetailPic = p10;
        this.flAddMainPic = p11;
        this.llDetailPics = p12;
        this.llMainPics = p13;
        this.titleBar = p14;
        this.tvCategory1 = p15;
        this.tvCategory2 = p16;
        this.tvCategoryLabel = p17;
        this.tvDiscountsCount = p18;
        this.tvDiscountsLabel = p19;
        this.tvLandUrlLabel = p20;
        this.tvMainPicsHint = p21;
        this.tvMainPicsLabel = p22;
        this.tvPicDetailHint = p23;
        this.tvPicDetailLabel = p24;
        this.tvPriceLabel = p25;
        this.tvSaleTipsCount = p26;
        this.tvSaleTipsLabel = p27;
        this.tvSalesGuaranteeCount = p28;
        this.tvSalesGuaranteeLabel = p29;
        this.tvTitleCount = p30;
        this.tvTitleLabel = p31;
        return;
    }

    public static com.yunke.home.databinding.ActivityAddGoodsBinding bind(android.view.View p32)
    {
        NullPointerException v2_0 = com.yunke.home.R$id.btn_submit;
        android.widget.TextView v3_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
        if (v3_1 != null) {
            v2_0 = com.yunke.home.R$id.et_discounts;
            android.widget.EditText v4_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
            if (v4_1 != null) {
                v2_0 = com.yunke.home.R$id.et_goods_title;
                android.widget.EditText v5_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                if (v5_1 != null) {
                    v2_0 = com.yunke.home.R$id.et_land_url;
                    android.widget.EditText v6_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                    if (v6_1 != null) {
                        v2_0 = com.yunke.home.R$id.et_price;
                        android.widget.EditText v7_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                        if (v7_1 != null) {
                            v2_0 = com.yunke.home.R$id.et_sale_tips;
                            android.widget.EditText v8_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                            if (v8_1 != null) {
                                v2_0 = com.yunke.home.R$id.et_sales_guarantee;
                                android.widget.EditText v9_1 = ((android.widget.EditText) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                if (v9_1 != null) {
                                    v2_0 = com.yunke.home.R$id.fl_add_detail_pic;
                                    android.widget.FrameLayout v10_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                    if (v10_1 != null) {
                                        v2_0 = com.yunke.home.R$id.fl_add_main_pic;
                                        android.widget.FrameLayout v11_1 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                        if (v11_1 != null) {
                                            v2_0 = com.yunke.home.R$id.ll_detail_pics;
                                            android.widget.LinearLayout v12_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                            if (v12_1 != null) {
                                                v2_0 = com.yunke.home.R$id.ll_main_pics;
                                                android.widget.LinearLayout v13_1 = ((android.widget.LinearLayout) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                if (v13_1 != null) {
                                                    v2_0 = com.yunke.home.R$id.title_bar;
                                                    com.hjq.bar.TitleBar v14_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                    if (v14_1 != null) {
                                                        v2_0 = com.yunke.home.R$id.tv_category1;
                                                        android.widget.TextView v15_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                        if (v15_1 != null) {
                                                            v2_0 = com.yunke.home.R$id.tv_category2;
                                                            android.widget.TextView v16_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                            if (v16_1 != null) {
                                                                v2_0 = com.yunke.home.R$id.tv_category_label;
                                                                android.widget.TextView v17_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                if (v17_1 != null) {
                                                                    v2_0 = com.yunke.home.R$id.tv_discounts_count;
                                                                    android.widget.TextView v18_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                    if (v18_1 != null) {
                                                                        v2_0 = com.yunke.home.R$id.tv_discounts_label;
                                                                        android.widget.TextView v19_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                        if (v19_1 != null) {
                                                                            v2_0 = com.yunke.home.R$id.tv_land_url_label;
                                                                            android.widget.TextView v20_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                            if (v20_1 != null) {
                                                                                v2_0 = com.yunke.home.R$id.tv_main_pics_hint;
                                                                                android.widget.TextView v21_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                if (v21_1 != null) {
                                                                                    v2_0 = com.yunke.home.R$id.tv_main_pics_label;
                                                                                    android.widget.TextView v22_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                    if (v22_1 != null) {
                                                                                        v2_0 = com.yunke.home.R$id.tv_pic_detail_hint;
                                                                                        android.widget.TextView v23_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                        if (v23_1 != null) {
                                                                                            v2_0 = com.yunke.home.R$id.tv_pic_detail_label;
                                                                                            android.widget.TextView v24_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                            if (v24_1 != null) {
                                                                                                v2_0 = com.yunke.home.R$id.tv_price_label;
                                                                                                android.widget.TextView v25_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                                if (v25_1 != null) {
                                                                                                    v2_0 = com.yunke.home.R$id.tv_sale_tips_count;
                                                                                                    android.widget.TextView v26_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                                    if (v26_1 != null) {
                                                                                                        v2_0 = com.yunke.home.R$id.tv_sale_tips_label;
                                                                                                        android.widget.TextView v27_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                                        if (v27_1 != null) {
                                                                                                            v2_0 = com.yunke.home.R$id.tv_sales_guarantee_count;
                                                                                                            android.widget.TextView v28_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                                            if (v28_1 != null) {
                                                                                                                v2_0 = com.yunke.home.R$id.tv_sales_guarantee_label;
                                                                                                                android.widget.TextView v29_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                                                if (v29_1 != null) {
                                                                                                                    v2_0 = com.yunke.home.R$id.tv_title_count;
                                                                                                                    android.widget.TextView v30_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                                                    if (v30_1 != null) {
                                                                                                                        v2_0 = com.yunke.home.R$id.tv_title_label;
                                                                                                                        android.widget.TextView v31_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p32, v2_0));
                                                                                                                        if (v31_1 != null) {
                                                                                                                            return new com.yunke.home.databinding.ActivityAddGoodsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p32), ((androidx.constraintlayout.widget.ConstraintLayout) p32), v3_1, v4_1, v5_1, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1, v14_1, v15_1, v16_1, v17_1, v18_1, v19_1, v20_1, v21_1, v22_1, v23_1, v24_1, v25_1, v26_1, v27_1, v28_1, v29_1, v30_1, v31_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p32.getResources().getResourceName(v2_0)));
    }

    public static com.yunke.home.databinding.ActivityAddGoodsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ActivityAddGoodsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ActivityAddGoodsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ActivityAddGoodsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.activity_add_goods, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ActivityAddGoodsBinding.bind(v2_1);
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
