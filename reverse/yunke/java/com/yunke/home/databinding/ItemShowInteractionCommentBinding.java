package com.yunke.home.databinding;
public final class ItemShowInteractionCommentBinding implements androidx.viewbinding.ViewBinding {
    public final androidx.constraintlayout.widget.ConstraintLayout clBase;
    public final android.widget.ImageView ivNameImg;
    public final android.widget.ImageView ivShowChange;
    private final androidx.constraintlayout.widget.ConstraintLayout rootView;
    public final com.yunke.home.view.flow.TagFlowLayout tvCommentWords;
    public final android.widget.TextView tvDetails;
    public final android.widget.TextView tvName;
    public final android.view.View vLine;

    private ItemShowInteractionCommentBinding(androidx.constraintlayout.widget.ConstraintLayout p1, androidx.constraintlayout.widget.ConstraintLayout p2, android.widget.ImageView p3, android.widget.ImageView p4, com.yunke.home.view.flow.TagFlowLayout p5, android.widget.TextView p6, android.widget.TextView p7, android.view.View p8)
    {
        this.rootView = p1;
        this.clBase = p2;
        this.ivNameImg = p3;
        this.ivShowChange = p4;
        this.tvCommentWords = p5;
        this.tvDetails = p6;
        this.tvName = p7;
        this.vLine = p8;
        return;
    }

    public static com.yunke.home.databinding.ItemShowInteractionCommentBinding bind(android.view.View p11)
    {
        int v0_0 = com.yunke.home.R$id.cl_base;
        androidx.constraintlayout.widget.ConstraintLayout v4_1 = ((androidx.constraintlayout.widget.ConstraintLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
        if (v4_1 != null) {
            v0_0 = com.yunke.home.R$id.iv_name_img;
            android.widget.ImageView v5_0 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
            if (v5_0 != null) {
                v0_0 = com.yunke.home.R$id.iv_show_change;
                android.widget.ImageView v6_1 = ((android.widget.ImageView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                if (v6_1 != null) {
                    v0_0 = com.yunke.home.R$id.tv_comment_words;
                    com.yunke.home.view.flow.TagFlowLayout v7_1 = ((com.yunke.home.view.flow.TagFlowLayout) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                    if (v7_1 != null) {
                        v0_0 = com.yunke.home.R$id.tv_details;
                        android.widget.TextView v8_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                        if (v8_1 != null) {
                            v0_0 = com.yunke.home.R$id.tv_name;
                            android.widget.TextView v9_1 = ((android.widget.TextView) androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0));
                            if (v9_1 != null) {
                                v0_0 = com.yunke.home.R$id.v_line;
                                android.view.View v10 = androidx.viewbinding.ViewBindings.findChildViewById(p11, v0_0);
                                if (v10 != null) {
                                    return new com.yunke.home.databinding.ItemShowInteractionCommentBinding(((androidx.constraintlayout.widget.ConstraintLayout) p11), v4_1, v5_0, v6_1, v7_1, v8_1, v9_1, v10);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(p11.getResources().getResourceName(v0_0)));
    }

    public static com.yunke.home.databinding.ItemShowInteractionCommentBinding inflate(android.view.LayoutInflater p2)
    {
        return com.yunke.home.databinding.ItemShowInteractionCommentBinding.inflate(p2, 0, 0);
    }

    public static com.yunke.home.databinding.ItemShowInteractionCommentBinding inflate(android.view.LayoutInflater p2, android.view.ViewGroup p3, boolean p4)
    {
        com.yunke.home.databinding.ItemShowInteractionCommentBinding v2_1 = p2.inflate(com.yunke.home.R$layout.item_show_interaction_comment, p3, 0);
        if (p4) {
            p3.addView(v2_1);
        }
        return com.yunke.home.databinding.ItemShowInteractionCommentBinding.bind(v2_1);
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
