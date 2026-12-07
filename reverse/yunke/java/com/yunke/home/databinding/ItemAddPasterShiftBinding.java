package com.yunke.home.databinding;
public final class ItemAddPasterShiftBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout clBase;
    public final com.lihang.ShadowLayout clImg;
    public final android.widget.ImageView ivDown;
    public final android.widget.ImageView ivImg;
    public final android.widget.ImageView ivShowChange;
    public final android.widget.ImageView ivUp;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;
    public final android.view.View vLine;
    public final android.view.View vLine02;

    private ItemAddPasterShiftBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, com.lihang.ShadowLayout p3, android.widget.ImageView p4, android.widget.ImageView p5, android.widget.ImageView p6, android.widget.ImageView p7, android.widget.TextView p8, android.view.View p9, android.view.View p10)
    {
        this.rootView = p1;
        this.clBase = p2;
        this.clImg = p3;
        this.ivDown = p4;
        this.ivImg = p5;
        this.ivShowChange = p6;
        this.ivUp = p7;
        this.tvName = p8;
        this.vLine = p9;
        this.vLine02 = p10;
        return;
    }

    public static com.yunke.home.databinding.ItemAddPasterShiftBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.cl_base;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.cl_img;
            com.lihang.ShadowLayout v5_0 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_down;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_img;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.iv_show_change;
                        android.widget.ImageView v8_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.iv_up;
                            android.widget.ImageView v9_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_name;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.v_line;
                                    android.view.View v11 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                                    if (v11 != null) {
                                        v0_0 = com.yunke.home.R$id.v_line_02;
                                        android.view.View v12 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                                        if (v12 != null) {
                                            return new com.yunke.home.databinding.ItemAddPasterShiftBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11, v12);
                                        }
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

    public static com.yunke.home.databinding.ItemAddPasterShiftBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemAddPasterShiftBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemAddPasterShiftBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemAddPasterShiftBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_add_paster_shift, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemAddPasterShiftBinding.bind(v2_1);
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
