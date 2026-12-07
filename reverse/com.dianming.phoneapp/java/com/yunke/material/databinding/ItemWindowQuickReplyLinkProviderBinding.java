package com.yunke.material.databinding;
public final class ItemWindowQuickReplyLinkProviderBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView ivLink;
    public final android.widget.ImageView ivSend;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvLinkDesc;
    public final android.widget.TextView tvLinkTitle;

    private ItemWindowQuickReplyLinkProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, android.widget.TextView p5, android.widget.TextView p6)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.ivLink = p3;
        this.ivSend = p4;
        this.tvLinkDesc = p5;
        this.tvLinkTitle = p6;
        return;
    }

    public static com.yunke.material.databinding.ItemWindowQuickReplyLinkProviderBinding bind(android.view.View p9)
    {
        int v0_0 = com.yunke.material.R$id.cl_title;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.material.R$id.iv_link;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.material.R$id.iv_send;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.material.R$id.tv_link_desc;
                    android.widget.TextView v7_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.material.R$id.tv_link_title;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p9, v0_0));
                        if (v8_1 != null) {
                            return new com.yunke.material.databinding.ItemWindowQuickReplyLinkProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p9), v4_1, v5_0, v6_1, v7_1, v8_1);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p9.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ItemWindowQuickReplyLinkProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemWindowQuickReplyLinkProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemWindowQuickReplyLinkProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemWindowQuickReplyLinkProviderBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_window_quick_reply_link_provider, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemWindowQuickReplyLinkProviderBinding.bind(v2_1);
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
