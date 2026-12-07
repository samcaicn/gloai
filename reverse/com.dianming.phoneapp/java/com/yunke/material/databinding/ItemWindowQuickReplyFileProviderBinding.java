package com.yunke.material.databinding;
public final class ItemWindowQuickReplyFileProviderBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView ivLink;
    public final android.widget.ImageView ivSend;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLinkTitle;

    private ItemWindowQuickReplyFileProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.ivLink = p3;
        this.ivSend = p4;
        this.tvLinkTitle = p5;
        return;
    }

    public static com.yunke.material.databinding.ItemWindowQuickReplyFileProviderBinding bind(android.view.View p8)
    {
        int v0_0 = com.yunke.material.R$id.cl_title;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.iv_link;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.iv_send;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.tv_link_title;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p8, v0_0));
                    if (v7_1 != null) {
                        return new com.yunke.material.databinding.ItemWindowQuickReplyFileProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p8), v4_1, v5_0, v6_1, v7_1);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p8.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ItemWindowQuickReplyFileProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemWindowQuickReplyFileProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemWindowQuickReplyFileProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemWindowQuickReplyFileProviderBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_window_quick_reply_file_provider, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemWindowQuickReplyFileProviderBinding.bind(v2_1);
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
