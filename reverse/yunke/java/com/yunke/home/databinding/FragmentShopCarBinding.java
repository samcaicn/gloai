package com.yunke.home.databinding;
public final class FragmentShopCarBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBottom;
    public final com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView keywordView;
    public final com.yunke.home.ui.liveStream.shopcar.ShopCarProductView productView;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView timeView;
    public final com.hjq.bar.TitleBar titleBar;
    public final android.widget.TextView tvAdd;

    private FragmentShopCarBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView p3, com.yunke.home.ui.liveStream.shopcar.ShopCarProductView p4, com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView p5, com.hjq.bar.TitleBar p6, android.widget.TextView p7)
    {
        this.rootView = p1;
        this.clBottom = p2;
        this.keywordView = p3;
        this.productView = p4;
        this.timeView = p5;
        this.titleBar = p6;
        this.tvAdd = p7;
        return;
    }

    public static com.yunke.home.databinding.FragmentShopCarBinding bind(android.view.View p10)
    {
        int v0_0 = com.yunke.home.R$id.cl_bottom;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.keywordView;
            com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView v5_0 = ((com.yunke.home.ui.liveStream.shopcar.ShopCarKeywordView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.productView;
                com.yunke.home.ui.liveStream.shopcar.ShopCarProductView v6_1 = ((com.yunke.home.ui.liveStream.shopcar.ShopCarProductView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.timeView;
                    com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView v7_1 = ((com.yunke.home.ui.liveStream.shopcar.ShopCarTimeView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.title_bar;
                        com.hjq.bar.TitleBar v8_1 = ((com.hjq.bar.TitleBar) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_add;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p10, v0_0));
                            if (v9_1 != null) {
                                return new com.yunke.home.databinding.FragmentShopCarBinding(((androidx.constraintlayout.widget.ConstraintLayout) p10), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p10.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.FragmentShopCarBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.FragmentShopCarBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.FragmentShopCarBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.FragmentShopCarBinding v2_1 = p2.inflate(com.yunke.home.R$layout.fragment_shop_car, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.FragmentShopCarBinding.bind(v2_1);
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
