package com.yunke.home.databinding;
public final class ItemShowInteractionListBinding implements androidx.viewbinding.ViewBinding {
    public final com.lihang.ShadowLayout clBase;
    public final android.widget.ImageView ivPlayType;
    public final android.widget.ImageView ivShowChange;
    public final android.widget.ImageView ivTimeImg;
    public final com.yunke.home.view.CustomProgressBar linearProgress;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvChildTime;
    public final android.widget.TextView tvName;

    private ItemShowInteractionListBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.lihang.ShadowLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.ImageView p5, com.yunke.home.view.CustomProgressBar p6, android.widget.TextView p7, android.widget.TextView p8)
    {
        this.rootView = p1;
        this.clBase = p2;
        this.ivPlayType = p3;
        this.ivShowChange = p4;
        this.ivTimeImg = p5;
        this.linearProgress = p6;
        this.tvChildTime = p7;
        this.tvName = p8;
        return;
    }

    public static com.yunke.home.databinding.ItemShowInteractionListBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.cl_base;
        com.lihang.ShadowLayout v4_1 = ((com.lihang.ShadowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_play_type;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_show_change;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.iv_time_img;
                    android.widget.ImageView v7_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.linear_progress;
                        com.yunke.home.view.CustomProgressBar v8_1 = ((com.yunke.home.view.CustomProgressBar) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_child_time;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.tv_name;
                                android.widget.TextView v10_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                                if (v10_1 != null) {
                                    return new com.yunke.home.databinding.ItemShowInteractionListBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10_1);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemShowInteractionListBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemShowInteractionListBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemShowInteractionListBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemShowInteractionListBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_show_interaction_list, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemShowInteractionListBinding.bind(v2_1);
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
