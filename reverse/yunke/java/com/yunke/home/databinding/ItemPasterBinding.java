package com.yunke.home.databinding;
public final class ItemPasterBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.appcompat.widget.AppCompatImageView ivDown;
    public final androidx.appcompat.widget.AppCompatImageView ivRename;
    public final androidx.appcompat.widget.AppCompatImageView ivShowChange;
    public final androidx.appcompat.widget.AppCompatImageView ivUp;
    public final androidx.appcompat.widget.AppCompatImageView ivVideoCover;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final androidx.appcompat.widget.AppCompatTextView tvName;
    public final androidx.appcompat.widget.AppCompatTextView tvPasterInfo;
    public final android.view.View vLine;
    public final android.view.View vLine02;

    private ItemPasterBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.appcompat.widget.AppCompatImageView p2, androidx.appcompat.widget.AppCompatImageView p3, androidx.appcompat.widget.AppCompatImageView p4, androidx.appcompat.widget.AppCompatImageView p5, androidx.appcompat.widget.AppCompatImageView p6, androidx.appcompat.widget.AppCompatTextView p7, androidx.appcompat.widget.AppCompatTextView p8, android.view.View p9, android.view.View p10)
    {
        this.rootView = p1;
        this.ivDown = p2;
        this.ivRename = p3;
        this.ivShowChange = p4;
        this.ivUp = p5;
        this.ivVideoCover = p6;
        this.tvName = p7;
        this.tvPasterInfo = p8;
        this.vLine = p9;
        this.vLine02 = p10;
        return;
    }

    public static com.yunke.home.databinding.ItemPasterBinding bind(android.view.View p13)
    {
        int v0_0 = com.yunke.home.R$id.iv_down;
        androidx.appcompat.widget.AppCompatImageView v4_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.ivRename;
            androidx.appcompat.widget.AppCompatImageView v5_0 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_show_change;
                androidx.appcompat.widget.AppCompatImageView v6_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_up;
                    androidx.appcompat.widget.AppCompatImageView v7_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.ivVideoCover;
                        androidx.appcompat.widget.AppCompatImageView v8_1 = ((androidx.appcompat.widget.AppCompatImageView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tvName;
                            androidx.appcompat.widget.AppCompatTextView v9_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tvPasterInfo;
                                androidx.appcompat.widget.AppCompatTextView v10_1 = ((androidx.appcompat.widget.AppCompatTextView) androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0));
                                if (v10_1 != null) {
                                    v0_0 = com.yunke.home.R$id.v_line;
                                    android.view.View v11 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                                    if (v11 != null) {
                                        v0_0 = com.yunke.home.R$id.v_line_02;
                                        android.view.View v12 = androidx.viewbinding.ViewBindings.findChildViewById(p13, v0_0);
                                        if (v12 != null) {
                                            return new com.yunke.home.databinding.ItemPasterBinding(((androidx.constraintlayout.widget.ConstraintLayout) p13), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1, v11, v12);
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

    public static com.yunke.home.databinding.ItemPasterBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemPasterBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemPasterBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemPasterBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_paster, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemPasterBinding.bind(v2_1);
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
