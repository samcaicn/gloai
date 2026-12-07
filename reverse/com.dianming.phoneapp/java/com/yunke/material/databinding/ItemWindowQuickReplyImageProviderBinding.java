package com.yunke.material.databinding;
public final class ItemWindowQuickReplyImageProviderBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clTitle;
    public final android.widget.ImageView ivImage;
    public final android.widget.ImageView ivSend;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;

    private ItemWindowQuickReplyImageProviderBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4)
    {
        this.rootView = p1;
        this.clTitle = p2;
        this.ivImage = p3;
        this.ivSend = p4;
        return;
    }

    public static com.yunke.material.databinding.ItemWindowQuickReplyImageProviderBinding bind(android.view.View p4)
    {
        com.yunke.material.databinding.ItemWindowQuickReplyImageProviderBinding v0_0 = com.yunke.material.R$id.cl_title;
        String v1_2 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
        if (v1_2 != null) {
            v0_0 = com.yunke.material.R$id.iv_image;
            android.widget.ImageView v2_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
            if (v2_1 != null) {
                v0_0 = com.yunke.material.R$id.iv_send;
                android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p4, v0_0));
                if (v3_1 != null) {
                    return new com.yunke.material.databinding.ItemWindowQuickReplyImageProviderBinding(((androidx.constraintlayout.widget.ConstraintLayout) p4), v1_2, v2_1, v3_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p4.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.material.databinding.ItemWindowQuickReplyImageProviderBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.material.databinding.ItemWindowQuickReplyImageProviderBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.material.databinding.ItemWindowQuickReplyImageProviderBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.material.databinding.ItemWindowQuickReplyImageProviderBinding v2_1 = p2.inflate(com.yunke.material.R$layout.item_window_quick_reply_image_provider, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.material.databinding.ItemWindowQuickReplyImageProviderBinding.bind(v2_1);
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
