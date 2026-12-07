package com.yunke.helper.ui.databinding;
public final class ItemWechatHomeBinding implements androidx.viewbinding.ViewBinding {
    public final com.yunke.common.widget.CircleImageView civHeader;
    public final androidx.constraintlayout.widget.ConstraintLayout clItem;
    public final android.widget.ImageView ivNews;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvName;

    private ItemWechatHomeBinding(androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.common.widget.CircleImageView p2, androidx.constraintlayout.widget.ConstraintLayout p3, android.widget.ImageView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.civHeader = p2;
        this.clItem = p3;
        this.ivNews = p4;
        this.tvName = p5;
        return;
    }

    public static com.yunke.helper.ui.databinding.ItemWechatHomeBinding bind(android.view.View p8)
    {
        int v0_0 = 2131362181;
        com.yunke.common.widget.CircleImageView v4_1 = ((com.yunke.common.widget.CircleImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362181));
        if (v4_1 != null) {
            v0_0 = 2131362433;
            androidx.constraintlayout.widget.ConstraintLayout v5_0 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131362433));
            if (v5_0 != null) {
                v0_0 = 2131363651;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131363651));
                if (v6_1 != null) {
                    v0_0 = 2131365595;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, 2131365595));
                    if (v7_1 != null) {
                        return new com.yunke.helper.ui.databinding.ItemWechatHomeBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.helper.ui.databinding.ItemWechatHomeBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.helper.ui.databinding.ItemWechatHomeBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.helper.ui.databinding.ItemWechatHomeBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.helper.ui.databinding.ItemWechatHomeBinding v2_1 = p2.inflate(2131559739, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.helper.ui.databinding.ItemWechatHomeBinding.bind(v2_1);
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
