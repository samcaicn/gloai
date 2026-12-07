package com.yunke.home.databinding;
public final class FragmentShopCarStudioBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView digitalGoodsView;
    public final com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView keywordView;
    public final com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView productView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView timeView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAdd;

    private FragmentShopCarStudioBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView p3, com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView p4, com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView p5, com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p6, com.hjq.bar.TitleBar p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.digitalGoodsView = p3;
        this.keywordView = p4;
        this.productView = p5;
        this.timeView = p6;
        this.titleBar = p7;
        this.tvAdd = p8;
        return;
    }

    public static com.yunke.home.databinding.FragmentShopCarStudioBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.digitalGoodsView;
            com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView v5_0 = ((com.yunke.home.ui.liveStream.shopcar.ShopCarDigitalGoodsView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.keywordView;
                com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView v6_1 = ((com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.productView;
                    com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView v7_1 = ((com.yunke.home.ui.liveStream.shopcar.ShopCarProductForStudioView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.timeView;
                        com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView v8_1 = ((com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.title_bar;
                            com.hjq.bar.TitleBar v9_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_add;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.FragmentShopCarStudioBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentShopCarStudioBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentShopCarStudioBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentShopCarStudioBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentShopCarStudioBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_shop_car_studio, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentShopCarStudioBinding.bind(v2_1);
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
