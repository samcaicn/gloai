package com.yunke.home.databinding;
public final class ItemInteractionReplyModeOptionBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clOption;
    public final android.widget.ImageView ivCheck;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final android.widget.TextView tvDesc;
    public final android.widget.TextView tvTitle;

    private ItemInteractionReplyModeOptionBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.TextView p4, android.widget.TextView p5)
    {
        this.rootView = p1;
        this.clOption = p2;
        this.ivCheck = p3;
        this.tvDesc = p4;
        this.tvTitle = p5;
        return;
    }

    public static com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding bind(android.view.View p6)
    {
        com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding v0_0 = com.yunke.home.R$id.iv_check;
        android.widget.ImageView v3_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p6, v0_0));
        if (v3_1 != null) {
            v0_0 = com.yunke.home.R$id.tv_desc;
            android.widget.TextView v4_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p6, v0_0));
            if (v4_1 != null) {
                v0_0 = com.yunke.home.R$id.tv_title;
                android.widget.TextView v5_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p6, v0_0));
                if (v5_1 != null) {
                    return new com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding(((androidx.constraintlayout.widget.ConstraintLayout) p6), ((androidx.constraintlayout.widget.ConstraintLayout) p6), v3_1, v4_1, v5_1);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p6.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_interaction_reply_mode_option, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemInteractionReplyModeOptionBinding.bind(v2_1);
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
