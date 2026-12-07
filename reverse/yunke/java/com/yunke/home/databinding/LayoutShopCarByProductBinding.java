package com.yunke.home.databinding;
public final class LayoutShopCarByProductBinding implements androidx.viewbinding.ViewBinding {
    public final com.kyleduo.switchbutton.SwitchButton btnSwitch;
    public final androidx.constraintlayout.widget.ConstraintLayout constraint1;
    public final android.widget.RadioButton rbAudio;
    public final android.widget.RadioButton rbBack;
    public final android.widget.RadioButton rbFront;
    public final android.widget.RadioGroup rgProductType;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvTitle;

    private LayoutShopCarByProductBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.kyleduo.switchbutton.SwitchButton p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.RadioButton p4, android.widget.RadioButton p5, android.widget.RadioButton p6, android.widget.RadioGroup p7, androidx.recyclerview.widget.RecyclerView p8, android.widget.TextView p9, android.widget.TextView p10)
    {
        this.rootView = p1;
        this.btnSwitch = p2;
        this.constraint1 = p3;
        this.rbAudio = p4;
        this.rbBack = p5;
        this.rbFront = p6;
        this.rgProductType = p7;
        this.rv = p8;
        this.tvDesc = p9;
        this.tvTitle = p10;
        return;
    }

    public static com.yunke.home.databinding.LayoutShopCarByProductBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.btn_switch;
        com.kyleduo.switchbutton.SwitchButton v4_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.rb_audio;
            android.widget.RadioButton v6_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v6_1 != null) {
                v0_0 = com.yunke.home.R$id.rb_back;
                android.widget.RadioButton v7_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v7_1 != null) {
                    v0_0 = com.yunke.home.R$id.rb_front;
                    android.widget.RadioButton v8_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.home.R$id.rgProductType;
                        android.widget.RadioGroup v9_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v9_1 != null) {
                            v0_0 = com.yunke.home.R$id.rv;
                            androidx.recyclerview.widget.RecyclerView v10_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v10_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_desc;
                                android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v11_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_title;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                    if (v12_1 != null) {
                                        return new com.yunke.home.databinding.LayoutShopCarByProductBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p13), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p13.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutShopCarByProductBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutShopCarByProductBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutShopCarByProductBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutShopCarByProductBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_shop_car_by_product, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutShopCarByProductBinding.bind(v2_1);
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
