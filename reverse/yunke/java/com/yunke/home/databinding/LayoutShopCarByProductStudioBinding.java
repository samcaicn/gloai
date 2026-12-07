package com.yunke.home.databinding;
public final class LayoutShopCarByProductStudioBinding implements androidx.viewbinding.ViewBinding {
    public final com.kyleduo.switchbutton.SwitchButton btnSwitch;
    public final androidx.constraintlayout.widget.ConstraintLayout constraint1;
    public final android.widget.RadioButton rbAudio;
    public final android.widget.RadioButton rbLayer1;
    public final android.widget.RadioButton rbLayer2;
    public final android.widget.RadioButton rbLayer3;
    public final android.widget.RadioGroup rgProductType;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.recyclerview.widget.RecyclerView rv;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvTitle;

    private LayoutShopCarByProductStudioBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.kyleduo.switchbutton.SwitchButton p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.RadioButton p4, android.widget.RadioButton p5, android.widget.RadioButton p6, android.widget.RadioButton p7, android.widget.RadioGroup p8, androidx.recyclerview.widget.RecyclerView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.btnSwitch = p2;
        this.constraint1 = p3;
        this.rbAudio = p4;
        this.rbLayer1 = p5;
        this.rbLayer2 = p6;
        this.rbLayer3 = p7;
        this.rgProductType = p8;
        this.rv = p9;
        this.tvDesc = p10;
        this.tvTitle = p11;
        return;
    }

    public static com.yunke.home.databinding.LayoutShopCarByProductStudioBinding bind(android.view.View p14)
    {
        int v0_0 = com.yunke.home.R$id.btn_switch;
        com.kyleduo.switchbutton.SwitchButton v4_1 = ((com.kyleduo.switchbutton.SwitchButton) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.rb_audio;
            android.widget.RadioButton v6_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
            if (v6_1 != null) {
                v0_0 = com.yunke.home.R$id.rb_layer1;
                android.widget.RadioButton v7_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                if (v7_1 != null) {
                    v0_0 = com.yunke.home.R$id.rb_layer2;
                    android.widget.RadioButton v8_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                    if (v8_1 != null) {
                        v0_0 = com.yunke.home.R$id.rb_layer3;
                        android.widget.RadioButton v9_1 = ((android.widget.RadioButton) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                        if (v9_1 != null) {
                            v0_0 = com.yunke.home.R$id.rgProductType;
                            android.widget.RadioGroup v10_1 = ((android.widget.RadioGroup) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                            if (v10_1 != null) {
                                v0_0 = com.yunke.home.R$id.rv;
                                androidx.recyclerview.widget.RecyclerView v11_1 = ((androidx.recyclerview.widget.RecyclerView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                if (v11_1 != null) {
                                    v0_0 = com.yunke.home.R$id.tv_desc;
                                    android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                    if (v12_1 != null) {
                                        v0_0 = com.yunke.home.R$id.tv_title;
                                        android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                        if (v13_1 != null) {
                                            return new com.yunke.home.databinding.LayoutShopCarByProductStudioBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, ((androidx.constraintlayout.widget.ConstraintLayout) p14), v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.LayoutShopCarByProductStudioBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.LayoutShopCarByProductStudioBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.LayoutShopCarByProductStudioBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.LayoutShopCarByProductStudioBinding v2_1 = p2.inflate(com.yunke.home.R$layout.layout_shop_car_by_product_studio, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.LayoutShopCarByProductStudioBinding.bind(v2_1);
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
