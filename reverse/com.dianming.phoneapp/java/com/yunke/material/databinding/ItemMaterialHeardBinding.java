package com.yunke.material.databinding;
public final class ItemMaterialHeardBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.material.ui.CircleImageView ivAvater;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.material.ui.CollapsibleTextView tvContent;
    public final android.widget.TextView tvCreateTime;
    public final android.widget.TextView tvName;

    private ItemMaterialHeardBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.ui.CircleImageView p2, com.yunke.material.ui.CollapsibleTextView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.ivAvater = p2;
        this.tvContent = p3;
        this.tvCreateTime = p4;
        this.tvName = p5;
        return;
    }

    public static com.yunke.material.databinding.ItemMaterialHeardBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.material.R$id.iv_avater;
        com.yunke.material.ui.CircleImageView v4_1 = ((com.yunke.material.ui.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.tv_content;
            com.yunke.material.ui.CollapsibleTextView v5_0 = ((com.yunke.material.ui.CollapsibleTextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.tv_create_time;
                android.widget.TextView v6_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.tv_name;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.material.databinding.ItemMaterialHeardBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ItemMaterialHeardBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemMaterialHeardBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemMaterialHeardBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemMaterialHeardBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_material_heard, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemMaterialHeardBinding.bind(v2_1);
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
