package com.yunke.enterprise.databinding;
public final class ViewMaterialAllBinding implements androidx.viewbinding.ViewBinding {
    public final android.widget.ImageView image1;
    public final android.widget.ImageView image2;
    public final android.widget.ImageView image3;
    public final android.widget.ImageView image4;
    public final android.widget.ImageView image5;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tv1;
    public final android.widget.TextView tv2;
    public final android.widget.TextView tv3;
    public final android.widget.TextView tv4;
    public final android.widget.TextView tv5;

    private ViewMaterialAllBinding(androidx.constraintlayout.widget.ConstraintLayout p1, android.widget.ImageView p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.TextView p7, android.widget.TextView p8, android.widget.TextView p9, android.widget.TextView p10, android.widget.TextView p11)
    {
        this.rootView = p1;
        this.image1 = p2;
        this.image2 = p3;
        this.image3 = p4;
        this.image4 = p5;
        this.image5 = p6;
        this.tv1 = p7;
        this.tv2 = p8;
        this.tv3 = p9;
        this.tv4 = p10;
        this.tv5 = p11;
        return;
    }

    public static com.yunke.enterprise.databinding.ViewMaterialAllBinding bind(android.view.View p14)
    {
        int v0_0 = com.yunke.enterprise.R$id.image1;
        android.widget.ImageView v4_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.enterprise.R$id.image2;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.enterprise.R$id.image3;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.enterprise.R$id.image4;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.enterprise.R$id.image5;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.enterprise.R$id.tv1;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.enterprise.R$id.tv2;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.enterprise.R$id.tv3;
                                    android.widget.TextView v11_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                    if (v11_1 != null) {
                                        v0_0 = com.yunke.enterprise.R$id.tv4;
                                        android.widget.TextView v12_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                        if (v12_1 != null) {
                                            v0_0 = com.yunke.enterprise.R$id.tv5;
                                            android.widget.TextView v13_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p14, v0_0));
                                            if (v13_1 != null) {
                                                return new com.yunke.enterprise.databinding.ViewMaterialAllBinding(((androidx.constraintlayout.widget.ConstraintLayout) p14), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11_1, v12_1, v13_1);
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
        throw new NullPointerException("Missing required view with ID: ".concat(p14.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.enterprise.databinding.ViewMaterialAllBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.enterprise.databinding.ViewMaterialAllBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.enterprise.databinding.ViewMaterialAllBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.enterprise.databinding.ViewMaterialAllBinding v2_1 = p2.inflate(com.yunke.enterprise.R$layout.view_material_all, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.enterprise.databinding.ViewMaterialAllBinding.bind(v2_1);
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
