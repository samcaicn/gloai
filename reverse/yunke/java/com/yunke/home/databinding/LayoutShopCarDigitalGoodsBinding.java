package com.yunke.home.databinding;
public final class LayoutShopCarDigitalGoodsBinding implements androidx.viewbinding.ViewBinding {
    public final com.kyleduo.switchbutton.SwitchButton btnSwitch;
    public final android.widget.FrameLayout clAdd;
    public final androidx.constraintlayout.widget.ConstraintLayout constraint1;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvAdd;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvTitle;

    private LayoutShopCarDigitalGoodsBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.kyleduo.switchbutton.SwitchButton p2, android.widget.FrameLayout p3, androidx.constraintlayout.widget.ConstraintLayout p4, androidx.recyclerview.widget.RecyclerView p5, android.widget.TextView p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.btnSwitch = p2;
        this.clAdd = p3;
        this.constraint1 = p4;
        this.rv = p5;
        this.tvAdd = p6;
        this.tvDesc = p7;
        this.tvTitle = p8;
        return;
    }

    public static com.yunke.home.databinding.LayoutShopCarDigitalGoodsBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.btn_switch;
        com.kyleduo.switchbutton.SwitchButton v4_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_add;
            android.widget.FrameLayout v5_0 = ((android.widget.FrameLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.rv;
                androidx.recyclerview.widget.RecyclerView v7_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v7_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_add;
                    android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_desc;
                        android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v9_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_title;
                            android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v10_1 != null) {
                                return new com.yunke.home.databinding.LayoutShopCarDigitalGoodsBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, ((androidx.constraintlayout.widget.ConstraintLayout) p11), v7_1, v8_1, v9_1, v10_1);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutShopCarDigitalGoodsBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutShopCarDigitalGoodsBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutShopCarDigitalGoodsBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutShopCarDigitalGoodsBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_shop_car_digital_goods, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutShopCarDigitalGoodsBinding.bind(v2_1);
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
